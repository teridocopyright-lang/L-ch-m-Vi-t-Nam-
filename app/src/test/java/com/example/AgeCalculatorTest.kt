package com.example

import com.example.lunar.AgeCalculator
import com.example.lunar.LunarCalendar
import com.example.lunar.SimpleDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AgeCalculatorTest {

  @Test
  fun calculatesStandardSolarAndLunarAge() {
    val birth = SimpleDate(2000, 6, 15)
    val ref = SimpleDate(2026, 12, 21)
    val result = AgeCalculator.calculate(birth, ref)

    assertFalse(result.isFutureBirth)
    assertEquals(26, result.solarYears)
    assertEquals(6, result.solarMonths)
    assertEquals(6, result.solarDays)
    // Lunar year 2026 (Bính Ngọ) - lunar year 2000 (Canh Thìn) + 1 = 27
    assertEquals(27, result.tuoiMu)
    assertEquals("Canh Thìn", result.birthYearCanChi)
    assertEquals("Rồng", result.birthZodiac)
    assertEquals("Bạch Lạp Kim", result.napAm)
    assertEquals("Kim", result.element)
    assertEquals("Song Tử", result.westernZodiac)
    assertTrue(result.totalDaysLived > 9600)
    assertEquals(result.totalDaysLived / 7, result.totalWeeksLived)
    assertFalse(result.isSolarBirthdayToday)
    assertTrue(result.daysUntilSolarBirthday > 0)
    assertNotNull(result.nextLunarBirthdaySolar)
    assertTrue(result.nextLunarBirthdaySolar!! >= ref)
  }

  @Test
  fun handlesBirthdayTodayAndLeapDay() {
    val ref = SimpleDate(2026, 12, 21)
    val bday = AgeCalculator.calculate(SimpleDate(1996, 12, 21), ref)
    assertTrue(bday.isSolarBirthdayToday)
    assertEquals(0, bday.daysUntilSolarBirthday)
    assertEquals(30, bday.solarYears)
    assertEquals(1f, bday.yearProgress, 0.001f)

    // Leap day birth in non-leap year clamps safely to Feb 28
    val leapBirth = AgeCalculator.calculate(SimpleDate(2000, 2, 29), SimpleDate(2026, 3, 1))
    assertEquals(26, leapBirth.solarYears)
    assertEquals(SimpleDate(2027, 2, 28), leapBirth.nextSolarBirthday)
  }

  @Test
  fun handlesFutureBirthSafely() {
    val ref = SimpleDate(2026, 12, 21)
    val future = AgeCalculator.calculate(SimpleDate(2027, 1, 10), ref)
    assertTrue(future.isFutureBirth)
    assertEquals(0, future.solarYears)
    assertEquals(0, future.tuoiMu)
    assertEquals(0, future.totalDaysLived)
  }

  @Test
  fun verifiesNapAmTamTaiAndKimLau() {
    assertEquals("Hải Trung Kim" to "Kim", AgeCalculator.getNapAm(1984))
    assertEquals("Lư Trung Hỏa" to "Hỏa", AgeCalculator.getNapAm(1986))
    assertEquals("Giản Hạ Thủy" to "Thủy", AgeCalculator.getNapAm(1996))
    assertEquals("Phú Đăng Hỏa" to "Hỏa", AgeCalculator.getNapAm(2024))
    assertEquals("Thiên Hà Thủy" to "Thủy", AgeCalculator.getNapAm(2026))
    assertEquals("Đại Hải Thủy" to "Thủy", AgeCalculator.getNapAm(2043))

    // Thân-Tý-Thìn hits Tam Tai in Dần-Mão-Thìn
    assertTrue(AgeCalculator.checkTamTai(2000, 2024).first) // Thìn in Thìn
    assertFalse(AgeCalculator.checkTamTai(2000, 2026).first) // Thìn in Ngọ
    // Dần-Ngọ-Tuất hits Tam Tai in Thân-Dậu-Tuất
    assertTrue(AgeCalculator.checkTamTai(1990, 2028).first) // Ngọ in Thân

    // Kim Lâu: 1, 3, 6, 8 mod 9
    assertTrue(AgeCalculator.checkKimLau(28).first) // 28 % 9 = 1 (Thân)
    assertTrue(AgeCalculator.checkKimLau(30).first) // 30 % 9 = 3 (Thê)
    assertFalse(AgeCalculator.checkKimLau(27).first) // 27 % 9 = 0

    // Ensure lunar year Can Chi stays aligned with LunarCalendar
    assertEquals("Bính Ngọ", LunarCalendar.getYearCanChi(2026))
  }
}
