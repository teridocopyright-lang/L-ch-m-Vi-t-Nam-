package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.DisposableEffect
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Cake
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material.icons.outlined.Today
import androidx.compose.material.icons.outlined.Widgets
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.AppTab
import com.example.ui.LunarViewModel
import com.example.ui.screens.AgeScreen
import com.example.ui.screens.ConverterScreen
import com.example.ui.screens.MonthScreen
import com.example.ui.screens.TodayScreen
import com.example.ui.screens.WidgetStudioScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.widget.AppThemeMode
import com.example.widget.AppVisualStyle
import com.example.widget.WidgetThemeStyle
import com.example.widget.WidgetUpdater
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

  private val viewModel: LunarViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    WidgetUpdater.scheduleMidnightRefresh(this)

    setContent {
      val uiState by viewModel.uiState.collectAsStateWithLifecycle()
      val systemDark = isSystemInDarkTheme()
      val useDark = when (uiState.widgetSettings.appThemeMode) {
        AppThemeMode.SYSTEM -> systemDark
        AppThemeMode.LIGHT -> false
        AppThemeMode.DARK -> true
      }

      DisposableEffect(useDark) {
        enableEdgeToEdge(
          statusBarStyle = if (useDark) {
            SystemBarStyle.dark(AndroidColor.TRANSPARENT)
          } else {
            SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
          },
          navigationBarStyle = if (useDark) {
            SystemBarStyle.dark(AndroidColor.TRANSPARENT)
          } else {
            SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
          },
        )
        onDispose {}
      }

      MyApplicationTheme(
        darkTheme = useDark,
        visualStyle = uiState.widgetSettings.appVisualStyle,
      ) {
        LichAmApp(viewModel = viewModel)
      }
    }
  }

  override fun onResume() {
    super.onResume()
    viewModel.refreshClockIfNeeded()
    WidgetUpdater.updateAllWidgets(this)
  }
}

private data class NavDestination(
  val tab: AppTab,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

private val NAV_ITEMS = listOf(
  NavDestination(AppTab.TODAY, R.string.nav_today, Icons.Rounded.Today, Icons.Outlined.Today, "nav_today"),
  NavDestination(AppTab.MONTH, R.string.nav_month, Icons.Rounded.CalendarMonth, Icons.Outlined.CalendarMonth, "nav_month"),
  NavDestination(AppTab.CONVERTER, R.string.nav_converter, Icons.Rounded.SwapHoriz, Icons.Outlined.SwapHoriz, "nav_converter"),
  NavDestination(AppTab.AGE, R.string.nav_age, Icons.Rounded.Cake, Icons.Outlined.Cake, "nav_age"),
  NavDestination(AppTab.WIDGET, R.string.nav_widget, Icons.Rounded.Widgets, Icons.Outlined.Widgets, "nav_widget"),
)

@Composable
private fun LichAmApp(viewModel: LunarViewModel) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  val context = LocalContext.current
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  // Handle back press on secondary tabs by returning to Hôm nay
  BackHandler(enabled = state.currentTab != AppTab.TODAY) {
    viewModel.selectTab(AppTab.TODAY)
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useRail = maxWidth >= 600.dp

    Scaffold(
      modifier = Modifier.fillMaxSize(),
      containerColor = MaterialTheme.colorScheme.background,
      contentWindowInsets = WindowInsets.safeDrawing,
      snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
      bottomBar = {
        if (!useRail) {
          NavigationBar(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            tonalElevation = 2.dp,
          ) {
            NAV_ITEMS.forEach { dest ->
              val selected = state.currentTab == dest.tab
              NavigationBarItem(
                selected = selected,
                onClick = { viewModel.selectTab(dest.tab) },
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = stringResource(dest.labelRes),
                  )
                },
                label = {
                  Text(
                    text = stringResource(dest.labelRes),
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                  )
                },
                modifier = Modifier.testTag(dest.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding),
      ) {
        if (useRail) {
          NavigationRail(
            modifier = Modifier
              .fillMaxHeight()
              .windowInsetsPadding(WindowInsets(0, 0, 0, 0)),
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
          ) {
            Spacer(modifier = Modifier.weight(1f))
            NAV_ITEMS.forEach { dest ->
              val selected = state.currentTab == dest.tab
              NavigationRailItem(
                selected = selected,
                onClick = { viewModel.selectTab(dest.tab) },
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = stringResource(dest.labelRes),
                  )
                },
                label = { Text(stringResource(dest.labelRes), maxLines = 1) },
                modifier = Modifier.testTag(dest.testTag),
              )
            }
            Spacer(modifier = Modifier.weight(1f))
          }
        }

        when (state.currentTab) {
          AppTab.TODAY -> TodayScreen(
            detail = state.selectedDetail,
            today = state.today,
            currentHour = state.currentHour,
            upcomingHolidays = state.upcomingHolidays,
            appThemeMode = state.widgetSettings.appThemeMode,
            onPrevDay = { viewModel.shiftSelectedDay(-1) },
            onNextDay = { viewModel.shiftSelectedDay(1) },
            onJumpToday = { viewModel.jumpToToday() },
            onOpenHolidayDate = { viewModel.selectDate(it, navigateToToday = false) },
            onOpenAgeTab = { viewModel.selectTab(AppTab.AGE) },
            onOpenWidgetTab = { viewModel.selectTab(AppTab.WIDGET) },
            onSelectVisualStyle = { style ->
              viewModel.updateAppVisualStyle(style)
              viewModel.updateWidgetTheme(style.matchingWidgetTheme())
              scope.launch {
                snackbarHostState.showSnackbar("Đã chuyển sang phong cách ${style.label}")
              }
            },
            onSelectAppTheme = { mode ->
              viewModel.updateAppThemeMode(mode)
              scope.launch {
                snackbarHostState.showSnackbar("Chế độ hiển thị: ${mode.label}")
              }
            },
            modifier = Modifier.weight(1f),
          )

          AppTab.MONTH -> MonthScreen(
            displayYear = state.displayYear,
            displayMonth = state.displayMonth,
            monthDays = state.monthDays,
            monthHolidays = state.monthHolidays,
            selectedDate = state.selectedDate,
            selectedDetail = state.selectedDetail,
            today = state.today,
            onPrevMonth = { viewModel.shiftDisplayMonth(-1) },
            onNextMonth = { viewModel.shiftDisplayMonth(1) },
            onJumpMonthYear = { y, m -> viewModel.jumpToMonthYear(y, m) },
            onSelectDate = { viewModel.selectDate(it, navigateToToday = false) },
            onOpenDetail = { viewModel.selectDate(it, navigateToToday = true) },
            onJumpToday = { viewModel.jumpToToday() },
            modifier = Modifier.weight(1f),
          )

          AppTab.CONVERTER -> ConverterScreen(
            state = state.converter,
            upcomingHolidays = state.upcomingHolidays,
            onSetMode = { viewModel.setConverterMode(it) },
            onUpdateDate = { d, m, y, leap -> viewModel.updateConverterDate(d, m, y, leap) },
            onOpenOnToday = { viewModel.selectDate(it, navigateToToday = true) },
            modifier = Modifier.weight(1f),
          )

          AppTab.AGE -> AgeScreen(
            state = state.age,
            today = state.today,
            onSetInputMode = { viewModel.setAgeInputMode(it) },
            onUpdateBirthDate = { d, m, y, leap -> viewModel.updateAgeDate(d, m, y, leap) },
            onOpenOnToday = { viewModel.selectDate(it, navigateToToday = true) },
            modifier = Modifier.weight(1f),
          )

          AppTab.WIDGET -> WidgetStudioScreen(
            todayDetail = remember(state.today) {
              com.example.lunar.LunarCalendar.getDayDetail(state.today)
            },
            settings = state.widgetSettings,
            onSelectTheme = { style ->
              viewModel.updateWidgetTheme(style)
              // When picking Minecraft widget, offer instant harmony feedback
              scope.launch {
                snackbarHostState.showSnackbar("Đã áp dụng giao diện ${style.label} cho Widget")
              }
            },
            onToggleHours = { viewModel.toggleWidgetAuspiciousHours(it) },
            onToggleSolarTerm = { viewModel.toggleWidgetSolarTerm(it) },
            onPinWidget = { isWide ->
              val dispatched = WidgetUpdater.requestPinWidget(context, isWide)
              if (!dispatched) {
                scope.launch {
                  snackbarHostState.showSnackbar(
                    "Nhấn giữ màn hình chính → chọn Widget → kéo Lịch Âm ${if (isWide) "4×2" else "2×2"} ra."
                  )
                }
              }
            },
            onRefreshAllWidgets = {
              WidgetUpdater.updateAllWidgets(context)
              scope.launch {
                snackbarHostState.showSnackbar("Đã làm mới dữ liệu Widget hôm nay")
              }
            },
            onSelectAppTheme = { viewModel.updateAppThemeMode(it) },
            onSelectVisualStyle = { style ->
              viewModel.updateAppVisualStyle(style)
              viewModel.updateWidgetTheme(style.matchingWidgetTheme())
              scope.launch {
                snackbarHostState.showSnackbar("Đã chuyển sang phong cách ${style.label}")
              }
            },
            modifier = Modifier.weight(1f),
          )
        }
      }
    }
  }
}
