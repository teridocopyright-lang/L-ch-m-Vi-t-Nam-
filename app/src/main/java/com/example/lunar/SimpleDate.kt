package com.example.lunar

import java.util.Calendar
import java.util.TimeZone

/**
 * Lightweight, immutable calendar date safe on API 24+ without core library desugaring.
 */
data class SimpleDate(
  val year: Int,
  val month: Int, // 1..12
  val day: Int,   // 1..31
) : Comparable<SimpleDate> {

  val julianDay: Int
    get() = LunarCalendar.jdFromDate(day, month, year)

  /** 0 = Sunday, 1 = Monday, ..., 6 = Saturday */
  val dayOfWeekIndex: Int
    get() = (julianDay + 1) % 7

  val dayOfWeekVietnamese: String
    get() = when (dayOfWeekIndex) {
      0 -> "Chủ Nhật"
      1 -> "Thứ Hai"
      2 -> "Thứ Ba"
      3 -> "Thứ Tư"
      4 -> "Thứ Năm"
      5 -> "Thứ Sáu"
      else -> "Thứ Bảy"
    }

  val dayOfWeekShort: String
    get() = when (dayOfWeekIndex) {
      0 -> "CN"
      1 -> "T2"
      2 -> "T3"
      3 -> "T4"
      4 -> "T5"
      5 -> "T6"
      else -> "T7"
    }

  fun plusDays(days: Int): SimpleDate = LunarCalendar.jdToDate(julianDay + days)

  fun minusDays(days: Int): SimpleDate = plusDays(-days)

  fun plusMonths(months: Int): SimpleDate {
    val totalMonths = (year * 12 + (month - 1)) + months
    val newYear = Math.floorDiv(totalMonths, 12)
    val newMonth = Math.floorMod(totalMonths, 12) + 1
    val maxDay = LunarCalendar.daysInSolarMonth(newYear, newMonth)
    return SimpleDate(newYear, newMonth, day.coerceAtMost(maxDay))
  }

  fun daysUntil(other: SimpleDate): Int = other.julianDay - this.julianDay

  fun formatted(): String = "%02d/%02d/%04d".format(day, month, year)

  override fun compareTo(other: SimpleDate): Int =
    compareValuesBy(this, other, SimpleDate::year, SimpleDate::month, SimpleDate::day)

  companion object {
    private val VIETNAM_TZ: TimeZone = TimeZone.getTimeZone("Asia/Ho_Chi_Minh")

    fun today(): SimpleDate {
      val cal = Calendar.getInstance(VIETNAM_TZ)
      return SimpleDate(
        year = cal.get(Calendar.YEAR),
        month = cal.get(Calendar.MONTH) + 1,
        day = cal.get(Calendar.DAY_OF_MONTH),
      )
    }

    fun currentHourInVietnam(): Int {
      val cal = Calendar.getInstance(VIETNAM_TZ)
      return cal.get(Calendar.HOUR_OF_DAY)
    }
  }
}
