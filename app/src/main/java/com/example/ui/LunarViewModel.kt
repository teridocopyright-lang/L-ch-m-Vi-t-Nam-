package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.lunar.AgeCalculator
import com.example.lunar.AgeResult
import com.example.lunar.DayDetail
import com.example.lunar.HolidayItem
import com.example.lunar.LunarCalendar
import com.example.lunar.SimpleDate
import com.example.lunar.VietnameseHolidays
import com.example.widget.AppThemeMode
import com.example.widget.AppVisualStyle
import com.example.widget.WidgetPreferences
import com.example.widget.WidgetSettings
import com.example.widget.WidgetThemeStyle
import com.example.widget.WidgetUpdater
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class AppTab(val route: String) {
  TODAY("today"),
  MONTH("month"),
  CONVERTER("converter"),
  AGE("age"),
  WIDGET("widget"),
}

data class ConverterState(
  val solarToLunar: Boolean = true,
  val day: Int = 1,
  val month: Int = 1,
  val year: Int = 2026,
  val isLeapMonth: Boolean = false,
) {
  val leapMonthOfYear: Int?
    get() = LunarCalendar.getLeapMonthOfYear(year)

  val maxDay: Int
    get() = if (solarToLunar) {
      LunarCalendar.daysInSolarMonth(year, month)
    } else {
      val validLeap = isLeapMonth && leapMonthOfYear == month
      val firstOfMonth = LunarCalendar.convertLunar2Solar(1, month, year, validLeap)
      if (firstOfMonth != null) LunarCalendar.getLunarMonthLength(firstOfMonth) else 30
    }

  val resultDetail: DayDetail?
    get() {
      val safeDay = day.coerceIn(1, maxDay)
      val solarDate = if (solarToLunar) {
        SimpleDate(year, month, safeDay)
      } else {
        val validLeap = isLeapMonth && leapMonthOfYear == month
        LunarCalendar.convertLunar2Solar(safeDay, month, year, validLeap)
      } ?: return null
      return LunarCalendar.getDayDetail(solarDate)
    }
}

data class AgeState(
  val inputIsSolar: Boolean = true,
  val day: Int = 1,
  val month: Int = 1,
  val year: Int = 2000,
  val isLeapMonth: Boolean = false,
) {
  val leapMonthOfYear: Int?
    get() = LunarCalendar.getLeapMonthOfYear(year)

  val maxDay: Int
    get() = if (inputIsSolar) {
      LunarCalendar.daysInSolarMonth(year, month)
    } else {
      val validLeap = isLeapMonth && leapMonthOfYear == month
      val firstOfMonth = LunarCalendar.convertLunar2Solar(1, month, year, validLeap)
      if (firstOfMonth != null) LunarCalendar.getLunarMonthLength(firstOfMonth) else 30
    }

  fun resolveBirthSolar(): SimpleDate? {
    val safeDay = day.coerceIn(1, maxDay)
    return if (inputIsSolar) {
      SimpleDate(year, month, safeDay)
    } else {
      val validLeap = isLeapMonth && leapMonthOfYear == month
      LunarCalendar.convertLunar2Solar(safeDay, month, year, validLeap)
    }
  }

  fun calculate(referenceDate: SimpleDate): AgeResult? {
    val birthSolar = resolveBirthSolar() ?: return null
    return AgeCalculator.calculate(birthSolar, referenceDate)
  }
}

data class LunarUiState(
  val currentTab: AppTab = AppTab.TODAY,
  val today: SimpleDate = SimpleDate.today(),
  val currentHour: Int = SimpleDate.currentHourInVietnam(),
  val selectedDate: SimpleDate = SimpleDate.today(),
  val selectedDetail: DayDetail = LunarCalendar.getDayDetail(SimpleDate.today()),
  val displayYear: Int = SimpleDate.today().year,
  val displayMonth: Int = SimpleDate.today().month,
  val monthDays: List<DayDetail> = LunarCalendar.getMonthDays(
    SimpleDate.today().year,
    SimpleDate.today().month,
  ),
  val monthHolidays: List<Pair<DayDetail, HolidayItem>> = emptyList(),
  val upcomingHolidays: List<Pair<HolidayItem, Int>> = VietnameseHolidays.getUpcomingHolidays(
    SimpleDate.today(),
    limit = 12,
  ),
  val converter: ConverterState = ConverterState(
    day = SimpleDate.today().day,
    month = SimpleDate.today().month,
    year = SimpleDate.today().year,
  ),
  val age: AgeState = AgeState(
    day = SimpleDate.today().day,
    month = SimpleDate.today().month,
    year = (SimpleDate.today().year - 26).coerceIn(1900, 2100),
  ),
  val widgetSettings: WidgetSettings = WidgetSettings(),
)

class LunarViewModel(application: Application) : AndroidViewModel(application) {
  private val appContext = application.applicationContext

  private val _uiState = MutableStateFlow(buildInitialState())
  val uiState: StateFlow<LunarUiState> = _uiState.asStateFlow()

  private fun buildInitialState(): LunarUiState {
    val today = SimpleDate.today()
    val monthDays = LunarCalendar.getMonthDays(today.year, today.month)
    return LunarUiState(
      today = today,
      currentHour = SimpleDate.currentHourInVietnam(),
      selectedDate = today,
      selectedDetail = LunarCalendar.getDayDetail(today),
      displayYear = today.year,
      displayMonth = today.month,
      monthDays = monthDays,
      monthHolidays = extractMonthHolidays(monthDays),
      upcomingHolidays = VietnameseHolidays.getUpcomingHolidays(today, limit = 12),
      converter = ConverterState(day = today.day, month = today.month, year = today.year),
      age = AgeState(
        day = today.day,
        month = today.month,
        year = (today.year - 26).coerceIn(1900, 2100),
      ),
      widgetSettings = WidgetPreferences.load(appContext),
    )
  }

  private fun extractMonthHolidays(days: List<DayDetail>): List<Pair<DayDetail, HolidayItem>> =
    days.flatMap { day -> day.holidays.map { h -> day to h } }

  fun refreshClockIfNeeded() {
    val now = SimpleDate.today()
    val hour = SimpleDate.currentHourInVietnam()
    _uiState.update { state ->
      if (state.today != now || state.currentHour != hour) {
        val monthDays = if (state.displayYear == now.year && state.displayMonth == now.month) {
          LunarCalendar.getMonthDays(now.year, now.month)
        } else state.monthDays
        state.copy(
          today = now,
          currentHour = hour,
          upcomingHolidays = VietnameseHolidays.getUpcomingHolidays(now, limit = 12),
          monthDays = monthDays,
          monthHolidays = extractMonthHolidays(monthDays),
        )
      } else {
        state
      }
    }
  }

  fun selectTab(tab: AppTab) {
    _uiState.update { it.copy(currentTab = tab) }
  }

  fun selectDate(date: SimpleDate, navigateToToday: Boolean = false) {
    val detail = LunarCalendar.getDayDetail(date)
    _uiState.update { state ->
      val needsMonthReload = date.year != state.displayYear || date.month != state.displayMonth
      val newMonthDays = if (needsMonthReload) {
        LunarCalendar.getMonthDays(date.year, date.month)
      } else {
        state.monthDays
      }
      state.copy(
        selectedDate = date,
        selectedDetail = detail,
        displayYear = if (needsMonthReload) date.year else state.displayYear,
        displayMonth = if (needsMonthReload) date.month else state.displayMonth,
        monthDays = newMonthDays,
        monthHolidays = if (needsMonthReload) extractMonthHolidays(newMonthDays) else state.monthHolidays,
        currentTab = if (navigateToToday) AppTab.TODAY else state.currentTab,
      )
    }
  }

  fun shiftSelectedDay(deltaDays: Int) {
    selectDate(_uiState.value.selectedDate.plusDays(deltaDays))
  }

  fun jumpToToday() {
    selectDate(SimpleDate.today())
  }

  fun shiftDisplayMonth(deltaMonths: Int) {
    _uiState.update { state ->
      val anchor = SimpleDate(state.displayYear, state.displayMonth, 1).plusMonths(deltaMonths)
      val safeYear = anchor.year.coerceIn(1900, 2100)
      val safeMonth = anchor.month.coerceIn(1, 12)
      val newDays = LunarCalendar.getMonthDays(safeYear, safeMonth)
      state.copy(
        displayYear = safeYear,
        displayMonth = safeMonth,
        monthDays = newDays,
        monthHolidays = extractMonthHolidays(newDays),
      )
    }
  }

  fun jumpToMonthYear(year: Int, month: Int) {
    val safeYear = year.coerceIn(1900, 2100)
    val safeMonth = month.coerceIn(1, 12)
    val newDays = LunarCalendar.getMonthDays(safeYear, safeMonth)
    _uiState.update { state ->
      state.copy(
        displayYear = safeYear,
        displayMonth = safeMonth,
        monthDays = newDays,
        monthHolidays = extractMonthHolidays(newDays),
      )
    }
  }

  fun setConverterMode(solarToLunar: Boolean) {
    _uiState.update { state ->
      val currentResult = state.converter.resultDetail ?: state.selectedDetail
      val next = if (solarToLunar) {
        ConverterState(
          solarToLunar = true,
          day = currentResult.solar.day,
          month = currentResult.solar.month,
          year = currentResult.solar.year,
          isLeapMonth = false,
        )
      } else {
        ConverterState(
          solarToLunar = false,
          day = currentResult.lunar.day,
          month = currentResult.lunar.month,
          year = currentResult.lunar.year,
          isLeapMonth = currentResult.lunar.isLeap,
        )
      }
      state.copy(converter = next)
    }
  }

  fun updateConverterDate(day: Int? = null, month: Int? = null, year: Int? = null, isLeap: Boolean? = null) {
    _uiState.update { state ->
      val c = state.converter
      val newYear = (year ?: c.year).coerceIn(1900, 2100)
      val newMonth = (month ?: c.month).coerceIn(1, 12)
      val leapOfYear = LunarCalendar.getLeapMonthOfYear(newYear)
      val newLeap = if (c.solarToLunar) {
        false
      } else {
        (isLeap ?: c.isLeapMonth) && leapOfYear == newMonth
      }
      val maxD = if (c.solarToLunar) {
        LunarCalendar.daysInSolarMonth(newYear, newMonth)
      } else {
        val first = LunarCalendar.convertLunar2Solar(1, newMonth, newYear, newLeap)
        if (first != null) LunarCalendar.getLunarMonthLength(first) else 30
      }
      val newDay = (day ?: c.day).coerceIn(1, maxD)
      state.copy(
        converter = c.copy(
          day = newDay,
          month = newMonth,
          year = newYear,
          isLeapMonth = newLeap,
        )
      )
    }
  }

  fun setAgeInputMode(inputIsSolar: Boolean) {
    _uiState.update { state ->
      val currentSolar = state.age.resolveBirthSolar() ?: SimpleDate(2000, 1, 1)
      val next = if (inputIsSolar) {
        AgeState(
          inputIsSolar = true,
          day = currentSolar.day,
          month = currentSolar.month,
          year = currentSolar.year,
          isLeapMonth = false,
        )
      } else {
        val lunar = LunarCalendar.convertSolar2Lunar(currentSolar)
        AgeState(
          inputIsSolar = false,
          day = lunar.day,
          month = lunar.month,
          year = lunar.year,
          isLeapMonth = lunar.isLeap,
        )
      }
      state.copy(age = next)
    }
  }

  fun updateAgeDate(day: Int? = null, month: Int? = null, year: Int? = null, isLeap: Boolean? = null) {
    _uiState.update { state ->
      val a = state.age
      val newYear = (year ?: a.year).coerceIn(1900, 2100)
      val newMonth = (month ?: a.month).coerceIn(1, 12)
      val leapOfYear = LunarCalendar.getLeapMonthOfYear(newYear)
      val newLeap = if (a.inputIsSolar) {
        false
      } else {
        (isLeap ?: a.isLeapMonth) && leapOfYear == newMonth
      }
      val maxD = if (a.inputIsSolar) {
        LunarCalendar.daysInSolarMonth(newYear, newMonth)
      } else {
        val first = LunarCalendar.convertLunar2Solar(1, newMonth, newYear, newLeap)
        if (first != null) LunarCalendar.getLunarMonthLength(first) else 30
      }
      val newDay = (day ?: a.day).coerceIn(1, maxD)
      state.copy(
        age = a.copy(
          day = newDay,
          month = newMonth,
          year = newYear,
          isLeapMonth = newLeap,
        )
      )
    }
  }

  fun updateWidgetTheme(style: WidgetThemeStyle) {
    WidgetPreferences.saveTheme(appContext, style)
    WidgetUpdater.updateAllWidgets(appContext)
    _uiState.update { it.copy(widgetSettings = it.widgetSettings.copy(themeStyle = style)) }
  }

  fun toggleWidgetAuspiciousHours(show: Boolean) {
    WidgetPreferences.saveShowHours(appContext, show)
    WidgetUpdater.updateAllWidgets(appContext)
    _uiState.update { it.copy(widgetSettings = it.widgetSettings.copy(showAuspiciousHours = show)) }
  }

  fun toggleWidgetSolarTerm(show: Boolean) {
    WidgetPreferences.saveShowSolarTerm(appContext, show)
    WidgetUpdater.updateAllWidgets(appContext)
    _uiState.update { it.copy(widgetSettings = it.widgetSettings.copy(showSolarTerm = show)) }
  }

  fun updateAppThemeMode(mode: AppThemeMode) {
    WidgetPreferences.saveAppThemeMode(appContext, mode)
    _uiState.update { it.copy(widgetSettings = it.widgetSettings.copy(appThemeMode = mode)) }
  }

  fun updateAppVisualStyle(style: AppVisualStyle) {
    WidgetPreferences.saveAppVisualStyle(appContext, style)
    _uiState.update { it.copy(widgetSettings = it.widgetSettings.copy(appVisualStyle = style)) }
  }

  fun toggleVisualStyle() {
    val next = if (_uiState.value.widgetSettings.appVisualStyle == AppVisualStyle.MINECRAFT) {
      AppVisualStyle.CLASSIC
    } else {
      AppVisualStyle.MINECRAFT
    }
    updateAppVisualStyle(next)
  }
}
