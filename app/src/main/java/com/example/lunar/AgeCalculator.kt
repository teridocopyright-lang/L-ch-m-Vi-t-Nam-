package com.example.lunar

/**
 * Result of computing Solar & Vietnamese Lunar age details relative to a reference date.
 */
data class AgeResult(
  val birthSolar: SimpleDate,
  val birthLunar: LunarDate,
  val referenceDate: SimpleDate,
  val referenceLunar: LunarDate,
  val isFutureBirth: Boolean,
  val solarYears: Int,
  val solarMonths: Int,
  val solarDays: Int,
  val tuoiMu: Int,
  val totalDaysLived: Int,
  val totalWeeksLived: Int,
  val totalMonthsLived: Int,
  val birthYearCanChi: String,
  val birthZodiac: String,
  val birthMonthCanChi: String,
  val birthDayCanChi: String,
  val napAm: String,
  val element: String,
  val westernZodiac: String,
  val nextSolarBirthday: SimpleDate,
  val daysUntilSolarBirthday: Int,
  val nextLunarBirthdaySolar: SimpleDate?,
  val nextLunarBirthdayLabel: String,
  val daysUntilLunarBirthday: Int?,
  val isSolarBirthdayToday: Boolean,
  val isLunarBirthdayToday: Boolean,
  val yearProgress: Float,
  val tamTaiLabel: String,
  val isTamTai: Boolean,
  val kimLauLabel: String,
  val isKimLau: Boolean,
)

/**
 * Pure-Kotlin, API-24-safe Solar & Vietnamese Lunar age calculator.
 */
object AgeCalculator {

  private val NAP_AM_LIST: List<Pair<String, String>> = listOf(
    "Hải Trung Kim" to "Kim",
    "Lư Trung Hỏa" to "Hỏa",
    "Đại Lâm Mộc" to "Mộc",
    "Lộ Bàng Thổ" to "Thổ",
    "Kiếm Phong Kim" to "Kim",
    "Sơn Đầu Hỏa" to "Hỏa",
    "Giản Hạ Thủy" to "Thủy",
    "Thành Đầu Thổ" to "Thổ",
    "Bạch Lạp Kim" to "Kim",
    "Dương Liễu Mộc" to "Mộc",
    "Tuyền Trung Thủy" to "Thủy",
    "Ốc Thượng Thổ" to "Thổ",
    "Tích Lịch Hỏa" to "Hỏa",
    "Tùng Bách Mộc" to "Mộc",
    "Trường Lưu Thủy" to "Thủy",
    "Sa Trung Kim" to "Kim",
    "Sơn Hạ Hỏa" to "Hỏa",
    "Bình Địa Mộc" to "Mộc",
    "Bích Thượng Thổ" to "Thổ",
    "Kim Bạch Kim" to "Kim",
    "Phú Đăng Hỏa" to "Hỏa",
    "Thiên Hà Thủy" to "Thủy",
    "Đại Trạch Thổ" to "Thổ",
    "Thoa Xuyến Kim" to "Kim",
    "Tang Đố Mộc" to "Mộc",
    "Đại Khe Thủy" to "Thủy",
    "Sa Trung Thổ" to "Thổ",
    "Thiên Thượng Hỏa" to "Hỏa",
    "Thạch Lựu Mộc" to "Mộc",
    "Đại Hải Thủy" to "Thủy",
  )

  fun getNapAm(lunarYear: Int): Pair<String, String> {
    val sexagenaryIdx = Math.floorMod(lunarYear - 4, 60)
    return NAP_AM_LIST[sexagenaryIdx / 2]
  }

  fun getWesternZodiac(month: Int, day: Int): String = when (month) {
    1 -> if (day >= 20) "Bảo Bình" else "Ma Kết"
    2 -> if (day >= 19) "Song Ngư" else "Bảo Bình"
    3 -> if (day >= 21) "Bạch Dương" else "Song Ngư"
    4 -> if (day >= 20) "Kim Ngưu" else "Bạch Dương"
    5 -> if (day >= 21) "Song Tử" else "Kim Ngưu"
    6 -> if (day >= 21) "Cự Giải" else "Song Tử"
    7 -> if (day >= 23) "Sư Tử" else "Cự Giải"
    8 -> if (day >= 23) "Xử Nữ" else "Sư Tử"
    9 -> if (day >= 23) "Thiên Bình" else "Xử Nữ"
    10 -> if (day >= 23) "Bọ Cạp" else "Thiên Bình"
    11 -> if (day >= 22) "Nhân Mã" else "Bọ Cạp"
    else -> if (day >= 22) "Ma Kết" else "Nhân Mã"
  }

  fun checkTamTai(birthLunarYear: Int, currentLunarYear: Int): Pair<Boolean, String> {
    val birthChi = Math.floorMod(birthLunarYear + 8, 12)
    val currentChi = Math.floorMod(currentLunarYear + 8, 12)
    val badChiSet = when (birthChi) {
      8, 0, 4 -> listOf(2, 3, 4)    // Thân-Tý-Thìn -> Dần-Mão-Thìn
      2, 6, 10 -> listOf(8, 9, 10)  // Dần-Ngọ-Tuất -> Thân-Dậu-Tuất
      5, 9, 1 -> listOf(11, 0, 1)   // Tỵ-Dậu-Sửu -> Hợi-Tý-Sửu
      else -> listOf(5, 6, 7)       // Hợi-Mão-Mùi -> Tỵ-Ngọ-Mùi
    }
    val names = badChiSet.joinToString(" · ") { LunarCalendar.CHI[it] }
    val hit = currentChi in badChiSet
    return if (hit) {
      true to "Phạm Tam Tai (${LunarCalendar.CHI[currentChi]}) · Năm hạn: $names"
    } else {
      false to "Không phạm · Năm hạn: $names"
    }
  }

  fun checkKimLau(tuoiMu: Int): Pair<Boolean, String> {
    if (tuoiMu <= 0) return false to "Chưa đến tuổi tính"
    return when (tuoiMu % 9) {
      1 -> true to "Kim Lâu Thân"
      3 -> true to "Kim Lâu Thê"
      6 -> true to "Kim Lâu Tử"
      8 -> true to "Kim Lâu Súc"
      else -> false to "Không phạm Kim Lâu"
    }
  }

  fun calculate(birthSolar: SimpleDate, referenceDate: SimpleDate = SimpleDate.today()): AgeResult {
    val birthDetail = LunarCalendar.getDayDetail(birthSolar)
    val refLunar = LunarCalendar.convertSolar2Lunar(referenceDate)
    val isFuture = birthSolar > referenceDate

    val (napAm, element) = getNapAm(birthDetail.lunar.year)
    val westernZodiac = getWesternZodiac(birthSolar.month, birthSolar.day)

    val (years, months, days) = if (isFuture) {
      Triple(0, 0, 0)
    } else {
      computeYmdDiff(birthSolar, referenceDate)
    }

    val totalDays = if (isFuture) 0 else birthSolar.daysUntil(referenceDate).coerceAtLeast(0)
    val totalWeeks = totalDays / 7
    val totalMonths = if (isFuture) 0 else (years * 12 + months)
    val tuoiMu = if (isFuture) 0 else (refLunar.year - birthDetail.lunar.year + 1).coerceAtLeast(1)

    // Next Solar birthday
    val thisYearSolarBday = safeSolarDate(referenceDate.year, birthSolar.month, birthSolar.day)
    val isSolarBirthdayToday = !isFuture && thisYearSolarBday == referenceDate
    val nextSolarBirthday = when {
      isFuture -> birthSolar
      thisYearSolarBday > referenceDate -> thisYearSolarBday
      isSolarBirthdayToday -> thisYearSolarBday
      else -> safeSolarDate(referenceDate.year + 1, birthSolar.month, birthSolar.day)
    }
    val daysUntilSolar = if (isSolarBirthdayToday) 0 else referenceDate.daysUntil(nextSolarBirthday).coerceAtLeast(0)

    // Year progress between last and next solar birthday
    val prevSolarBday = if (isSolarBirthdayToday || thisYearSolarBday < referenceDate) {
      thisYearSolarBday
    } else {
      safeSolarDate(referenceDate.year - 1, birthSolar.month, birthSolar.day)
    }
    val cycleEnd = if (isSolarBirthdayToday) {
      safeSolarDate(referenceDate.year + 1, birthSolar.month, birthSolar.day)
    } else {
      nextSolarBirthday
    }
    val spanDays = prevSolarBday.daysUntil(cycleEnd).coerceAtLeast(1)
    val progress = when {
      isFuture -> 0f
      isSolarBirthdayToday -> 1f
      else -> (prevSolarBday.daysUntil(referenceDate).toFloat() / spanDays.toFloat()).coerceIn(0f, 1f)
    }

    // Next Lunar birthday (if born in a leap month, check matching leap month first, else regular month)
    val isLunarBirthdayToday = !isFuture &&
      refLunar.month == birthDetail.lunar.month &&
      refLunar.day == birthDetail.lunar.day &&
      (!birthDetail.lunar.isLeap || refLunar.isLeap)

    val nextLunarPair: Pair<SimpleDate?, String> = if (isFuture) {
      birthSolar to "${birthDetail.lunar.day}/${birthDetail.lunar.month}${if (birthDetail.lunar.isLeap) "N" else ""}/${birthDetail.lunar.year}"
    } else if (isLunarBirthdayToday) {
      referenceDate to "${refLunar.day}/${refLunar.month}${if (refLunar.isLeap) "N" else ""}/${refLunar.year}"
    } else {
      findNextLunarBirthday(birthDetail.lunar, referenceDate, refLunar.year)
    }

    val daysUntilLunar = if (isLunarBirthdayToday) {
      0
    } else {
      nextLunarPair.first?.let { referenceDate.daysUntil(it).coerceAtLeast(0) }
    }

    val (isTamTai, tamTaiLabel) = checkTamTai(birthDetail.lunar.year, refLunar.year)
    val (isKimLau, kimLauLabel) = checkKimLau(tuoiMu)

    return AgeResult(
      birthSolar = birthSolar,
      birthLunar = birthDetail.lunar,
      referenceDate = referenceDate,
      referenceLunar = refLunar,
      isFutureBirth = isFuture,
      solarYears = years,
      solarMonths = months,
      solarDays = days,
      tuoiMu = tuoiMu,
      totalDaysLived = totalDays,
      totalWeeksLived = totalWeeks,
      totalMonthsLived = totalMonths,
      birthYearCanChi = birthDetail.yearCanChi,
      birthZodiac = birthDetail.yearZodiac,
      birthMonthCanChi = birthDetail.monthCanChi,
      birthDayCanChi = birthDetail.dayCanChi,
      napAm = napAm,
      element = element,
      westernZodiac = westernZodiac,
      nextSolarBirthday = nextSolarBirthday,
      daysUntilSolarBirthday = daysUntilSolar,
      nextLunarBirthdaySolar = nextLunarPair.first,
      nextLunarBirthdayLabel = nextLunarPair.second,
      daysUntilLunarBirthday = daysUntilLunar,
      isSolarBirthdayToday = isSolarBirthdayToday,
      isLunarBirthdayToday = isLunarBirthdayToday,
      yearProgress = progress,
      tamTaiLabel = tamTaiLabel,
      isTamTai = isTamTai,
      kimLauLabel = kimLauLabel,
      isKimLau = isKimLau,
    )
  }

  private fun findNextLunarBirthday(
    birthLunar: LunarDate,
    referenceDate: SimpleDate,
    startLunarYear: Int,
  ): Pair<SimpleDate?, String> {
    for (yearOffset in 0..2) {
      val candidateYear = startLunarYear + yearOffset
      val leapOfYear = LunarCalendar.getLeapMonthOfYear(candidateYear)
      val useLeap = birthLunar.isLeap && leapOfYear == birthLunar.month
      val candidateSolar = LunarCalendar.convertLunar2Solar(
        lunarDay = birthLunar.day,
        lunarMonth = birthLunar.month,
        lunarYear = candidateYear,
        isLeap = useLeap,
      ) ?: continue
      if (candidateSolar > referenceDate) {
        val actualLunar = LunarCalendar.convertSolar2Lunar(candidateSolar)
        val label = "${actualLunar.day}/${actualLunar.month}${if (actualLunar.isLeap) "N" else ""}/${actualLunar.year}"
        return candidateSolar to label
      }
    }
    return null to "${birthLunar.day}/${birthLunar.month}"
  }

  private fun safeSolarDate(year: Int, month: Int, day: Int): SimpleDate {
    val maxDay = LunarCalendar.daysInSolarMonth(year, month)
    return SimpleDate(year, month, day.coerceIn(1, maxDay))
  }

  private fun computeYmdDiff(start: SimpleDate, end: SimpleDate): Triple<Int, Int, Int> {
    var years = end.year - start.year
    var months = end.month - start.month
    var days = end.day - start.day

    if (days < 0) {
      months -= 1
      val prevMonthDate = SimpleDate(end.year, end.month, 1).plusMonths(-1)
      val prevMonthDays = LunarCalendar.daysInSolarMonth(prevMonthDate.year, prevMonthDate.month)
      days += prevMonthDays
    }
    if (months < 0) {
      years -= 1
      months += 12
    }
    return Triple(years.coerceAtLeast(0), months.coerceAtLeast(0), days.coerceAtLeast(0))
  }
}
