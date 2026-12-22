package com.example

import com.example.lunar.LunarCalendar
import com.example.lunar.SimpleDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LunarCalendarTest {

  @Test
  fun tetNguyenDanDatesAreAccurate() {
    // Tết 2024 (Giáp Thìn): 10/02/2024
    val tet2024 = LunarCalendar.convertSolar2Lunar(10, 2, 2024)
    assertEquals(1, tet2024.day)
    assertEquals(1, tet2024.month)
    assertEquals(2024, tet2024.year)
    assertEquals("Giáp Thìn", LunarCalendar.getYearCanChi(tet2024.year))

    // Tết 2025 (Ất Tỵ): 29/01/2025
    val tet2025 = LunarCalendar.convertSolar2Lunar(29, 1, 2025)
    assertEquals(1, tet2025.day)
    assertEquals(1, tet2025.month)
    assertEquals(2025, tet2025.year)
    assertEquals("Ất Tỵ", LunarCalendar.getYearCanChi(tet2025.year))

    // Tết 2026 (Bính Ngọ): 17/02/2026
    val tet2026 = LunarCalendar.convertSolar2Lunar(17, 2, 2026)
    assertEquals(1, tet2026.day)
    assertEquals(1, tet2026.month)
    assertEquals(2026, tet2026.year)
    assertEquals("Bính Ngọ", LunarCalendar.getYearCanChi(tet2026.year))
  }

  @Test
  fun roundTripSolarLunarConversionMatches() {
    val start = SimpleDate(2025, 1, 1)
    for (offset in 0..800) {
      val solar = start.plusDays(offset)
      val lunar = LunarCalendar.convertSolar2Lunar(solar)
      val back = LunarCalendar.convertLunar2Solar(lunar.day, lunar.month, lunar.year, lunar.isLeap)
      assertNotNull("Failed reverse conversion for $solar -> $lunar", back)
      assertEquals("Mismatch for $solar -> $lunar -> $back", solar, back)
    }
  }

  @Test
  fun leapMonthDetectionWorksFor2025() {
    // 2025 (Ất Tỵ) has leap month 6
    val leapMonth = LunarCalendar.getLeapMonthOfYear(2025)
    assertEquals(6, leapMonth)
    val solar = LunarCalendar.convertLunar2Solar(1, 6, 2025, isLeap = true)
    assertNotNull(solar)
    val back = LunarCalendar.convertSolar2Lunar(solar!!)
    assertTrue(back.isLeap)
    assertEquals(6, back.month)
    assertEquals(1, back.day)
  }

  @Test
  fun winterSolsticeDec21_2026() {
    val detail = LunarCalendar.getDayDetail(SimpleDate(2026, 12, 21))
    assertEquals(12, detail.hours.size)
    assertEquals(6, detail.hours.count { it.isAuspicious })
    assertTrue("Expected Đông chí or Đại tuyết, got ${detail.solarTerm}", detail.solarTerm == "Đông chí" || detail.solarTerm == "Đại tuyết")
  }

  @Test
  fun longRangeLeapMonthsRoundTripProperly() {
    for (year in 1995..2045) {
      val leap = LunarCalendar.getLeapMonthOfYear(year)
      if (leap != null) {
        val solar = LunarCalendar.convertLunar2Solar(1, leap, year, isLeap = true)
        assertNotNull("Expected valid solar date for leap month $leap/$year", solar)
        val back = LunarCalendar.convertSolar2Lunar(solar!!)
        assertTrue("Expected leap flag true for $solar ($leap/$year), got $back", back.isLeap)
        assertEquals(leap, back.month)
        assertEquals(year, back.year)
      }
    }
  }
}
