package com.example.widget

import android.app.AlarmManager
import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.view.View
import android.widget.RemoteViews
import com.example.MainActivity
import com.example.R
import com.example.lunar.LunarCalendar
import com.example.lunar.SimpleDate
import java.util.Calendar
import java.util.TimeZone

object WidgetUpdater {
  const val ACTION_REFRESH = "com.example.widget.ACTION_REFRESH"

  private data class WidgetPalette(
    val bgRes: Int,
    val pillRes: Int,
    val primaryText: Int,
    val secondaryText: Int,
    val accentText: Int,
    val goodText: Int,
    val dividerColor: Int,
    val dotGoodRes: Int,
    val dotBadRes: Int,
  )

  private fun paletteFor(style: WidgetThemeStyle): WidgetPalette = when (style) {
    WidgetThemeStyle.GIAY_DO -> WidgetPalette(
      bgRes = R.drawable.widget_bg_giay_do,
      pillRes = R.drawable.widget_pill_light,
      primaryText = Color.parseColor("#201A16"),
      secondaryText = Color.parseColor("#6B5E54"),
      accentText = Color.parseColor("#B52626"),
      goodText = Color.parseColor("#28664A"),
      dividerColor = Color.parseColor("#E0D4C4"),
      dotGoodRes = R.drawable.widget_dot_jade,
      dotBadRes = R.drawable.widget_dot_muted,
    )
    WidgetThemeStyle.SON_MAI -> WidgetPalette(
      bgRes = R.drawable.widget_bg_son_mai,
      pillRes = R.drawable.widget_pill_dark,
      primaryText = Color.parseColor("#F4EDE2"),
      secondaryText = Color.parseColor("#BFB1A3"),
      accentText = Color.parseColor("#E7C26E"),
      goodText = Color.parseColor("#72C29B"),
      dividerColor = Color.parseColor("#3B3129"),
      dotGoodRes = R.drawable.widget_dot_gold,
      dotBadRes = R.drawable.widget_dot_muted,
    )
    WidgetThemeStyle.CHU_SA -> WidgetPalette(
      bgRes = R.drawable.widget_bg_chu_sa,
      pillRes = R.drawable.widget_pill_red,
      primaryText = Color.parseColor("#FFFDF9"),
      secondaryText = Color.parseColor("#F2D9D2"),
      accentText = Color.parseColor("#F3D289"),
      goodText = Color.parseColor("#F3D289"),
      dividerColor = Color.parseColor("#55FFFFFF"),
      dotGoodRes = R.drawable.widget_dot_gold,
      dotBadRes = R.drawable.widget_dot_muted,
    )
    WidgetThemeStyle.MIEN_BAC -> WidgetPalette(
      bgRes = R.drawable.widget_bg_mien_bac,
      pillRes = R.drawable.widget_pill_mien_bac,
      primaryText = Color.parseColor("#1A2522"),
      secondaryText = Color.parseColor("#526661"),
      accentText = Color.parseColor("#C44965"),
      goodText = Color.parseColor("#1E6A5F"),
      dividerColor = Color.parseColor("#B6CEC7"),
      dotGoodRes = R.drawable.widget_dot_dao,
      dotBadRes = R.drawable.widget_dot_muted,
    )
    WidgetThemeStyle.MIEN_TRUNG -> WidgetPalette(
      bgRes = R.drawable.widget_bg_mien_trung,
      pillRes = R.drawable.widget_pill_mien_trung,
      primaryText = Color.parseColor("#FDF8FF"),
      secondaryText = Color.parseColor("#DECFEA"),
      accentText = Color.parseColor("#F5C45E"),
      goodText = Color.parseColor("#F5C45E"),
      dividerColor = Color.parseColor("#66E8C788"),
      dotGoodRes = R.drawable.widget_dot_lantern,
      dotBadRes = R.drawable.widget_dot_muted,
    )
    WidgetThemeStyle.MIEN_NAM -> WidgetPalette(
      bgRes = R.drawable.widget_bg_mien_nam,
      pillRes = R.drawable.widget_pill_mien_nam,
      primaryText = Color.parseColor("#2A2112"),
      secondaryText = Color.parseColor("#6D6046"),
      accentText = Color.parseColor("#B57900"),
      goodText = Color.parseColor("#1B6D8A"),
      dividerColor = Color.parseColor("#E3C87B"),
      dotGoodRes = R.drawable.widget_dot_mai,
      dotBadRes = R.drawable.widget_dot_muted,
    )
    WidgetThemeStyle.MINECRAFT -> WidgetPalette(
      bgRes = R.drawable.widget_bg_minecraft,
      pillRes = R.drawable.widget_pill_minecraft,
      primaryText = Color.parseColor("#F5F7EE"),
      secondaryText = Color.parseColor("#C2C9BA"),
      accentText = Color.parseColor("#F4C84B"),
      goodText = Color.parseColor("#5AE8E4"),
      dividerColor = Color.parseColor("#6B5A45"),
      dotGoodRes = R.drawable.widget_dot_diamond,
      dotBadRes = R.drawable.widget_dot_redstone,
    )
  }

  private fun launchAppPendingIntent(context: Context): PendingIntent {
    val intent = Intent(context, MainActivity::class.java).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
    }
    return PendingIntent.getActivity(
      context,
      1001,
      intent,
      PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
    )
  }

  fun updateAllWidgets(context: Context) {
    val manager = AppWidgetManager.getInstance(context)
    val dayIds = manager.getAppWidgetIds(ComponentName(context, LunarDayWidgetProvider::class.java))
    if (dayIds.isNotEmpty()) {
      updateDayWidgets(context, manager, dayIds)
    }
    val wideIds = manager.getAppWidgetIds(ComponentName(context, LunarWideWidgetProvider::class.java))
    if (wideIds.isNotEmpty()) {
      updateWideWidgets(context, manager, wideIds)
    }
    scheduleMidnightRefresh(context)
  }

  fun updateDayWidgets(context: Context, manager: AppWidgetManager, widgetIds: IntArray) {
    val settings = WidgetPreferences.load(context)
    val p = paletteFor(settings.themeStyle)
    val detail = LunarCalendar.getDayDetail(SimpleDate.today())
    val pendingIntent = launchAppPendingIntent(context)

    for (id in widgetIds) {
      val views = RemoteViews(context.packageName, R.layout.widget_lunar_day)
      views.setInt(R.id.widget_day_root, "setBackgroundResource", p.bgRes)
      views.setInt(R.id.lunar_pill_container, "setBackgroundResource", p.pillRes)

      views.setTextViewText(R.id.tv_solar_month_year, "THÁNG ${detail.solar.month} · ${detail.solar.year}")
      views.setTextColor(R.id.tv_solar_month_year, p.accentText)

      views.setTextViewText(R.id.tv_solar_day, "%02d".format(detail.solar.day))
      views.setTextColor(R.id.tv_solar_day, p.primaryText)

      views.setTextViewText(R.id.tv_weekday, detail.solar.dayOfWeekVietnamese)
      views.setTextColor(R.id.tv_weekday, p.secondaryText)

      val lunarText = "${detail.lunar.dayMonthLabel} ÂL"
      views.setTextViewText(R.id.tv_lunar_day_month, lunarText)
      views.setTextColor(R.id.tv_lunar_day_month, p.accentText)

      val canChiLine = if (settings.showSolarTerm) {
        "${detail.dayCanChi} · ${detail.solarTerm}"
      } else {
        "Ngày ${detail.dayCanChi}"
      }
      views.setTextViewText(R.id.tv_lunar_can_chi, canChiLine)
      views.setTextColor(R.id.tv_lunar_can_chi, p.secondaryText)

      views.setImageViewResource(
        R.id.iv_day_status_dot,
        if (detail.isHoangDaoDay) p.dotGoodRes else p.dotBadRes,
      )

      views.setOnClickPendingIntent(R.id.widget_day_root, pendingIntent)
      manager.updateAppWidget(id, views)
    }
  }

  fun updateWideWidgets(context: Context, manager: AppWidgetManager, widgetIds: IntArray) {
    val settings = WidgetPreferences.load(context)
    val p = paletteFor(settings.themeStyle)
    val detail = LunarCalendar.getDayDetail(SimpleDate.today())
    val pendingIntent = launchAppPendingIntent(context)

    for (id in widgetIds) {
      val views = RemoteViews(context.packageName, R.layout.widget_lunar_wide)
      views.setInt(R.id.widget_wide_root, "setBackgroundResource", p.bgRes)
      views.setInt(R.id.wide_hours_pill, "setBackgroundResource", p.pillRes)
      views.setInt(R.id.iv_wide_divider, "setBackgroundColor", p.dividerColor)

      views.setTextViewText(R.id.tv_wide_solar_month, "THÁNG ${detail.solar.month}")
      views.setTextColor(R.id.tv_wide_solar_month, p.accentText)

      views.setTextViewText(R.id.tv_wide_solar_day, "%02d".format(detail.solar.day))
      views.setTextColor(R.id.tv_wide_solar_day, p.primaryText)

      views.setTextViewText(R.id.tv_wide_weekday, detail.solar.dayOfWeekVietnamese)
      views.setTextColor(R.id.tv_wide_weekday, p.secondaryText)

      val dayType = if (detail.isHoangDaoDay) "Hoàng Đạo" else "Hắc Đạo"
      views.setTextViewText(R.id.tv_wide_status_label, "$dayType · ${detail.dayStarName}")
      views.setTextColor(
        R.id.tv_wide_status_label,
        if (detail.isHoangDaoDay) p.goodText else p.secondaryText,
      )
      views.setImageViewResource(
        R.id.iv_wide_status_dot,
        if (detail.isHoangDaoDay) p.dotGoodRes else p.dotBadRes,
      )

      val lunarTitle = "${detail.lunar.day} Tháng ${detail.lunar.month}${if (detail.lunar.isLeap) " nhuận" else ""} ÂL"
      views.setTextViewText(R.id.tv_wide_lunar_date, lunarTitle)
      views.setTextColor(R.id.tv_wide_lunar_date, p.accentText)

      views.setTextViewText(R.id.tv_wide_can_chi, "${detail.dayCanChi} · Năm ${detail.yearCanChi}")
      views.setTextColor(R.id.tv_wide_can_chi, p.primaryText)

      if (settings.showSolarTerm) {
        views.setViewVisibility(R.id.tv_wide_solar_term, View.VISIBLE)
        val holidayLabel = detail.holidays.firstOrNull { it.isMajor }?.name
        val termLine = if (holidayLabel != null) {
          "$holidayLabel · ${detail.solarTerm}"
        } else {
          "Tiết khí: ${detail.solarTerm} · Trực ${detail.guidance.trucName}"
        }
        views.setTextViewText(R.id.tv_wide_solar_term, termLine)
        views.setTextColor(R.id.tv_wide_solar_term, p.secondaryText)
      } else {
        views.setViewVisibility(R.id.tv_wide_solar_term, View.GONE)
      }

      if (settings.showAuspiciousHours) {
        views.setViewVisibility(R.id.wide_hours_pill, View.VISIBLE)
        views.setTextViewText(R.id.tv_wide_hours, "Giờ tốt: ${detail.auspiciousHoursCompact}")
        views.setTextColor(R.id.tv_wide_hours, p.accentText)
      } else {
        views.setViewVisibility(R.id.wide_hours_pill, View.GONE)
      }

      views.setOnClickPendingIntent(R.id.widget_wide_root, pendingIntent)
      manager.updateAppWidget(id, views)
    }
  }

  fun scheduleMidnightRefresh(context: Context) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
    val nextMidnight = Calendar.getInstance(TimeZone.getTimeZone("Asia/Ho_Chi_Minh")).apply {
      add(Calendar.DAY_OF_YEAR, 1)
      set(Calendar.HOUR_OF_DAY, 0)
      set(Calendar.MINUTE, 2)
      set(Calendar.SECOND, 0)
      set(Calendar.MILLISECOND, 0)
    }
    val intent = Intent(context, LunarDayWidgetProvider::class.java).apply {
      action = ACTION_REFRESH
    }
    val pending = PendingIntent.getBroadcast(
      context,
      2001,
      intent,
      PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
    )
    // Non-exact alarm respects Play policy without requiring SCHEDULE_EXACT_ALARM
    alarmManager.setAndAllowWhileIdle(
      AlarmManager.RTC,
      nextMidnight.timeInMillis,
      pending,
    )
  }

  /**
   * Attempts to open the system launcher pin-widget confirmation dialog.
   * Returns true if supported and request was dispatched.
   */
  fun requestPinWidget(context: Context, isWide: Boolean): Boolean {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return false
    val manager = AppWidgetManager.getInstance(context)
    if (!manager.isRequestPinAppWidgetSupported) return false
    val provider = ComponentName(
      context,
      if (isWide) LunarWideWidgetProvider::class.java else LunarDayWidgetProvider::class.java,
    )
    return manager.requestPinAppWidget(provider, null, null)
  }
}
