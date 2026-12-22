package com.example.widget

import android.content.Context
import androidx.core.content.edit

enum class WidgetThemeStyle(val id: String, val label: String, val subtitle: String) {
  GIAY_DO("giay_do", "Giấy Dó", "Sáng thanh lịch"),
  SON_MAI("son_mai", "Sơn Mài", "Tối sang trọng"),
  CHU_SA("chu_sa", "Chu Sa", "Đỏ may mắn"),
  MIEN_BAC("mien_bac", "Miền Bắc", "Hồ Gươm · Đào"),
  MIEN_TRUNG("mien_trung", "Miền Trung", "Cố đô · Lồng đèn"),
  MIEN_NAM("mien_nam", "Miền Nam", "Mai vàng · Sông"),
  MINECRAFT("minecraft", "Minecraft", "Khối vuông");

  companion object {
    fun fromId(id: String?): WidgetThemeStyle =
      entries.firstOrNull { it.id == id } ?: GIAY_DO
  }
}

enum class AppVisualStyle(val id: String, val label: String, val subtitle: String) {
  CLASSIC("classic", "Cổ điển", "Giấy Dó & Son Mài"),
  MIEN_BAC("mien_bac", "Miền Bắc", "Hồ Gươm & Hoa Đào"),
  MIEN_TRUNG("mien_trung", "Miền Trung", "Cố đô Huế & Đèn lồng"),
  MIEN_NAM("mien_nam", "Miền Nam", "Mai vàng & Sông nước"),
  MINECRAFT("minecraft", "Minecraft", "Khối vuông pixel");

  companion object {
    fun fromId(id: String?): AppVisualStyle =
      entries.firstOrNull { it.id == id } ?: CLASSIC
  }

  fun matchingWidgetTheme(): WidgetThemeStyle = when (this) {
    CLASSIC -> WidgetThemeStyle.GIAY_DO
    MIEN_BAC -> WidgetThemeStyle.MIEN_BAC
    MIEN_TRUNG -> WidgetThemeStyle.MIEN_TRUNG
    MIEN_NAM -> WidgetThemeStyle.MIEN_NAM
    MINECRAFT -> WidgetThemeStyle.MINECRAFT
  }
}

enum class AppThemeMode(val id: String, val label: String) {
  SYSTEM("system", "Hệ thống"),
  LIGHT("light", "Sáng"),
  DARK("dark", "Tối");

  companion object {
    fun fromId(id: String?): AppThemeMode =
      entries.firstOrNull { it.id == id } ?: SYSTEM
  }
}

data class WidgetSettings(
  val themeStyle: WidgetThemeStyle = WidgetThemeStyle.GIAY_DO,
  val showAuspiciousHours: Boolean = true,
  val showSolarTerm: Boolean = true,
  val appThemeMode: AppThemeMode = AppThemeMode.SYSTEM,
  val appVisualStyle: AppVisualStyle = AppVisualStyle.CLASSIC,
)

object WidgetPreferences {
  private const val PREFS_NAME = "lich_am_widget_prefs"
  private const val KEY_THEME = "widget_theme"
  private const val KEY_SHOW_HOURS = "show_auspicious_hours"
  private const val KEY_SHOW_SOLAR_TERM = "show_solar_term"
  private const val KEY_APP_THEME = "app_theme_mode"
  private const val KEY_APP_VISUAL_STYLE = "app_visual_style"

  private fun prefs(context: Context) =
    context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

  fun load(context: Context): WidgetSettings {
    val p = prefs(context)
    return WidgetSettings(
      themeStyle = WidgetThemeStyle.fromId(p.getString(KEY_THEME, WidgetThemeStyle.GIAY_DO.id)),
      showAuspiciousHours = p.getBoolean(KEY_SHOW_HOURS, true),
      showSolarTerm = p.getBoolean(KEY_SHOW_SOLAR_TERM, true),
      appThemeMode = AppThemeMode.fromId(p.getString(KEY_APP_THEME, AppThemeMode.SYSTEM.id)),
      appVisualStyle = AppVisualStyle.fromId(p.getString(KEY_APP_VISUAL_STYLE, AppVisualStyle.CLASSIC.id)),
    )
  }

  fun saveTheme(context: Context, style: WidgetThemeStyle) {
    prefs(context).edit { putString(KEY_THEME, style.id) }
  }

  fun saveShowHours(context: Context, show: Boolean) {
    prefs(context).edit { putBoolean(KEY_SHOW_HOURS, show) }
  }

  fun saveShowSolarTerm(context: Context, show: Boolean) {
    prefs(context).edit { putBoolean(KEY_SHOW_SOLAR_TERM, show) }
  }

  fun saveAppThemeMode(context: Context, mode: AppThemeMode) {
    prefs(context).edit { putString(KEY_APP_THEME, mode.id) }
  }

  fun saveAppVisualStyle(context: Context, style: AppVisualStyle) {
    prefs(context).edit { putString(KEY_APP_VISUAL_STYLE, style.id) }
  }
}
