package com.example.lunar

data class LunarDate(
  val day: Int,
  val month: Int,
  val year: Int,
  val isLeap: Boolean,
) {
  val isSpecialDay: Boolean
    get() = day == 1 || day == 15

  val shortLabel: String
    get() = when (day) {
      1 -> "1/$month${if (isLeap) "N" else ""}"
      else -> day.toString()
    }

  val fullLabel: String
    get() = "$day tháng $month${if (isLeap) " (nhuận)" else ""} năm $year"

  val dayMonthLabel: String
    get() = when (day) {
      1 -> "Mùng 1/$month${if (isLeap) "N" else ""}"
      15 -> "Rằm/$month${if (isLeap) "N" else ""}"
      else -> "$day/$month${if (isLeap) "N" else ""}"
    }
}

data class AuspiciousHour(
  val chiIndex: Int,
  val canChi: String,
  val chiName: String,
  val timeRange: String,
  val isAuspicious: Boolean,
  val startHour: Int,
  val endHour: Int,
) {
  fun containsHour(hour24: Int): Boolean =
    if (startHour > endHour) {
      hour24 >= startHour || hour24 < endHour
    } else {
      hour24 in startHour until endHour
    }
}

data class DayGuidance(
  val trucName: String,
  val trucMeaning: String,
  val shouldDo: List<String>,
  val shouldAvoid: List<String>,
  val hyThanDirection: String,
  val taiThanDirection: String,
)

data class HolidayItem(
  val name: String,
  val isLunar: Boolean,
  val day: Int,
  val month: Int,
  val isMajor: Boolean,
  val description: String,
  val solarDate: SimpleDate? = null,
)

data class DayDetail(
  val solar: SimpleDate,
  val lunar: LunarDate,
  val lunarMonthLength: Int,
  val yearCanChi: String,
  val yearZodiac: String,
  val monthCanChi: String,
  val dayCanChi: String,
  val dayStarName: String,
  val isHoangDaoDay: Boolean,
  val solarTerm: String,
  val hours: List<AuspiciousHour>,
  val guidance: DayGuidance,
  val holidays: List<HolidayItem>,
  val moonPhaseRatio: Float, // 0.0 (New) .. 0.5 (Full) .. 1.0 (New)
  val moonPhaseName: String,
) {
  val auspiciousHoursSummary: String
    get() = hours.filter { it.isAuspicious }.joinToString(", ") { "${it.chiName} (${it.timeRange.substringBefore("-")})" }

  val auspiciousHoursCompact: String
    get() = hours.filter { it.isAuspicious }.joinToString(" · ") { it.chiName }
}
