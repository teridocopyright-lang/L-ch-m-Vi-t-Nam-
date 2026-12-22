package com.example.lunar

import kotlin.math.PI
import kotlin.math.floor
import kotlin.math.sin

/**
 * Vietnamese Lunar Calendar Engine based on Ho Ngoc Duc's astronomical algorithm (UTC+7).
 */
object LunarCalendar {
  const val VIETNAM_TIMEZONE = 7.0

  val CAN = listOf("Giáp", "Ất", "Bính", "Đinh", "Mậu", "Kỷ", "Canh", "Tân", "Nhâm", "Quý")
  val CHI = listOf("Tý", "Sửu", "Dần", "Mão", "Thìn", "Tỵ", "Ngọ", "Mùi", "Thân", "Dậu", "Tuất", "Hợi")
  val ZODIAC_VI = listOf("Chuột", "Trâu", "Hổ", "Mèo", "Rồng", "Rắn", "Ngựa", "Dê", "Khỉ", "Gà", "Chó", "Lợn")

  val SOLAR_TERMS = listOf(
    "Xuân phân", "Thanh minh", "Cốc vũ", "Lập hạ", "Tiểu mãn", "Mang chủng",
    "Hạ chí", "Tiểu thử", "Đại thử", "Lập thu", "Xử thử", "Bạch lộ",
    "Thu phân", "Hàn lộ", "Sương giáng", "Lập đông", "Tiểu tuyết", "Đại tuyết",
    "Đông chí", "Tiểu hàn", "Đại hàn", "Lập xuân", "Vũ thủy", "Kinh trập",
  )

  private val STAR_NAMES = listOf(
    "Thanh Long", "Minh Đường", "Thiên Hình", "Chu Tước",
    "Kim Quỹ", "Thiên Đức", "Bạch Hổ", "Ngọc Đường",
    "Thiên Lao", "Huyền Vũ", "Tư Mệnh", "Câu Trận",
  )

  private val HOANG_DAO_OFFSETS = setOf(0, 1, 4, 5, 7, 10)

  private val TRUC_LIST = listOf(
    Triple("Kiến", "Tốt cho khởi đầu mới, xuất hành, nhậm chức.", listOf("Xuất hành", "Khởi sự", "Ký kết")),
    Triple("Trừ", "Thuận lợi để dọn dẹp, chữa bệnh, giải hạn.", listOf("Dọn nhà", "Khám bệnh", "Cắt tỉa")),
    Triple("Mãn", "Đầy đủ viên mãn, hợp cầu tài, khai trương.", listOf("Khai trương", "Cầu tài", "Tiệc mừng")),
    Triple("Bình", "Ổn định hòa hợp, thích hợp giao tiếp, tu sửa.", listOf("Tu sửa", "Gặp gỡ", "Lập kế hoạch")),
    Triple("Định", "Vững vàng, tốt cho cưới hỏi, giao dịch dài hạn.", listOf("Cưới hỏi", "Ký hợp đồng", "Mua sắm")),
    Triple("Chấp", "Nắm giữ bền bỉ, hợp trồng trọt, xây đắp.", listOf("Xây dựng", "Trồng cây", "Học tập")),
    Triple("Phá", "Nên cẩn trọng, tránh việc trọng đại mới.", listOf("Phá dỡ cũ", "Nghỉ ngơi", "Sắp xếp")),
    Triple("Nguy", "Dễ gặp trở ngại, ưu tiên việc nhẹ nhàng.", listOf("Cúng lễ", "Tĩnh tâm", "Rà soát")),
    Triple("Thành", "Thành tựu tốt đẹp, đại cát cho nhiều việc lớn.", listOf("Khai trương", "Cưới hỏi", "Xuất hành")),
    Triple("Thu", "Thu hoạch gặt hái, hợp tích lũy, đòi nợ.", listOf("Thu hồi vốn", "Lưu trữ", "Tổng kết")),
    Triple("Khai", "Mở mang hanh thông, tốt cho nhập học, khai trương.", listOf("Nhập học", "Khai trương", "Du lịch")),
    Triple("Bế", "Khép lại chu kỳ, nên nghỉ ngơi và bảo toàn.", listOf("Bảo quản", "Chăm sóc sức khỏe", "Đọc sách")),
  )

  private val TRUC_AVOID = listOf(
    listOf("Động thổ", "Chôn cất"),
    listOf("Cưới hỏi", "Khai trương lớn"),
    listOf("Kiện tụng", "Động thổ"),
    listOf("Xuất hành xa", "Tranh chấp"),
    listOf("Kiện tụng", "Vay mượn"),
    listOf("Xuất hành xa", "Dời nhà"),
    listOf("Cưới hỏi", "Khai trương", "Ký kết"),
    listOf("Leo cao", "Đi xa", "Đầu tư lớn"),
    listOf("Kiện tụng", "Tranh cãi"),
    listOf("Động thổ", "Khai trương", "Cưới hỏi"),
    listOf("An táng", "Vay nợ"),
    listOf("Cưới hỏi", "Khai trương", "Xuất hành"),
  )

  private val HOUR_RANGES = listOf(
    Triple("23:00-01:00", 23, 1),
    Triple("01:00-03:00", 1, 3),
    Triple("03:00-05:00", 3, 5),
    Triple("05:00-07:00", 5, 7),
    Triple("07:00-09:00", 7, 9),
    Triple("09:00-11:00", 9, 11),
    Triple("11:00-13:00", 11, 13),
    Triple("13:00-15:00", 13, 15),
    Triple("15:00-17:00", 15, 17),
    Triple("17:00-19:00", 17, 19),
    Triple("19:00-21:00", 19, 21),
    Triple("21:00-23:00", 21, 23),
  )

  private val AUSPICIOUS_HOURS_BY_CHI = mapOf(
    0 to setOf(0, 1, 3, 6, 8, 9),
    6 to setOf(0, 1, 3, 6, 8, 9),
    1 to setOf(2, 3, 5, 8, 10, 11),
    7 to setOf(2, 3, 5, 8, 10, 11),
    2 to setOf(0, 1, 4, 5, 7, 10),
    8 to setOf(0, 1, 4, 5, 7, 10),
    3 to setOf(0, 2, 3, 6, 7, 9),
    9 to setOf(0, 2, 3, 6, 7, 9),
    4 to setOf(2, 4, 5, 8, 9, 11),
    10 to setOf(2, 4, 5, 8, 9, 11),
    5 to setOf(1, 4, 6, 7, 10, 11),
    11 to setOf(1, 4, 6, 7, 10, 11),
  )

  private val HY_THAN_BY_CAN = listOf(
    "Đông Bắc", "Tây Bắc", "Tây Nam", "Chính Nam", "Đông Nam",
    "Đông Bắc", "Tây Bắc", "Tây Nam", "Chính Nam", "Đông Nam",
  )

  private val TAI_THAN_BY_CAN = listOf(
    "Đông Nam", "Đông Nam", "Chính Đông", "Chính Đông", "Chính Bắc",
    "Chính Nam", "Tây Nam", "Tây Nam", "Chính Tây", "Tây Bắc",
  )

  fun jdFromDate(dd: Int, mm: Int, yy: Int): Int {
    val a = (14 - mm) / 12
    val y = yy + 4800 - a
    val m = mm + 12 * a - 3
    var jd = dd + (153 * m + 2) / 5 + 365 * y + y / 4 - y / 100 + y / 400 - 32045
    if (jd < 2299161) {
      jd = dd + (153 * m + 2) / 5 + 365 * y + y / 4 - 32083
    }
    return jd
  }

  fun jdToDate(jd: Int): SimpleDate {
    val a: Int
    val b: Int
    val c: Int
    if (jd > 2299160) {
      a = jd + 32044
      b = (4 * a + 3) / 146097
      c = a - (b * 146097) / 4
    } else {
      b = 0
      c = jd + 32082
    }
    val d = (4 * c + 3) / 1461
    val e = c - (1461 * d) / 4
    val m = (5 * e + 2) / 153
    val day = e - (153 * m + 2) / 5 + 1
    val month = m + 3 - 12 * (m / 10)
    val year = b * 100 + d - 4800 + m / 10
    return SimpleDate(year, month, day)
  }

  private fun newMoon(k: Int): Double {
    val t = k / 1236.85
    val t2 = t * t
    val t3 = t2 * t
    val dr = PI / 180.0
    var jd1 = 2415020.75933 + 29.53058868 * k + 0.0001178 * t2 - 0.000000155 * t3
    jd1 += 0.00033 * sin((166.56 + 132.87 * t - 0.009173 * t2) * dr)
    val m = 359.2242 + 29.10535608 * k - 0.0000333 * t2 - 0.00000347 * t3
    val mpr = 306.0253 + 385.81691806 * k + 0.0107306 * t2 + 0.00001236 * t3
    val f = 21.2964 + 390.67050646 * k - 0.0016528 * t2 - 0.00000239 * t3
    var c1 = (0.1734 - 0.000393 * t) * sin(m * dr) + 0.0021 * sin(2 * dr * m)
    c1 = c1 - 0.4068 * sin(mpr * dr) + 0.0161 * sin(dr * 2 * mpr)
    c1 -= 0.0004 * sin(dr * 3 * mpr)
    c1 = c1 + 0.0104 * sin(dr * 2 * f) - 0.0051 * sin(dr * (m + mpr))
    c1 = c1 - 0.0074 * sin(dr * (m - mpr)) + 0.0004 * sin(dr * (2 * f + m))
    c1 = c1 - 0.0004 * sin(dr * (2 * f - m)) - 0.0006 * sin(dr * (2 * f + mpr))
    c1 = c1 + 0.0010 * sin(dr * (2 * f - mpr)) + 0.0005 * sin(dr * (2 * mpr + m))
    val deltat = if (t < -11) {
      0.001 + 0.000839 * t + 0.0002261 * t2 - 0.00000845 * t3 - 0.000000081 * t * t3
    } else {
      -0.000278 + 0.000265 * t + 0.000262 * t2
    }
    return jd1 + c1 - deltat
  }

  private fun getNewMoonDay(k: Int, timeZone: Double = VIETNAM_TIMEZONE): Int =
    floor(newMoon(k) + 0.5 + timeZone / 24.0).toInt()

  private fun sunLongitudeRadians(jdn: Double): Double {
    val t = (jdn - 2451545.0) / 36525.0
    val t2 = t * t
    val dr = PI / 180.0
    val m = 357.52910 + 35999.05030 * t - 0.0001559 * t2 - 0.00000048 * t * t2
    val l0 = 280.46645 + 36000.76983 * t + 0.0003032 * t2
    var dl = (1.914600 - 0.004817 * t - 0.000014 * t2) * sin(dr * m)
    dl += (0.019993 - 0.000101 * t) * sin(dr * 2 * m) + 0.000290 * sin(dr * 3 * m)
    var l = (l0 + dl) * dr
    l -= PI * 2 * floor(l / (PI * 2))
    return l
  }

  private fun getSunLongitude(dayNumber: Int, timeZone: Double = VIETNAM_TIMEZONE): Int =
    floor(sunLongitudeRadians(dayNumber - 0.5 - timeZone / 24.0) / PI * 6).toInt()

  private fun getSunLongitude24(dayNumber: Int, timeZone: Double = VIETNAM_TIMEZONE): Int =
    floor(sunLongitudeRadians(dayNumber + 0.5 - timeZone / 24.0) / PI * 12).toInt() % 24

  private fun getLunarMonth11(yy: Int, timeZone: Double = VIETNAM_TIMEZONE): Int {
    val off = jdFromDate(31, 12, yy) - 2415021
    val k = floor(off / 29.530588853).toInt()
    var nm = getNewMoonDay(k, timeZone)
    val sunLong = getSunLongitude(nm, timeZone)
    if (sunLong >= 9) {
      nm = getNewMoonDay(k - 1, timeZone)
    }
    return nm
  }

  private fun getLeapMonthOffset(a11: Int, timeZone: Double = VIETNAM_TIMEZONE): Int {
    val k = floor((a11 - 2415021.076998695) / 29.530588853 + 0.5).toInt()
    var last: Int
    var i = 1
    var arc = getSunLongitude(getNewMoonDay(k + i, timeZone), timeZone)
    do {
      last = arc
      i++
      arc = getSunLongitude(getNewMoonDay(k + i, timeZone), timeZone)
    } while (arc != last && i < 14)
    return i - 1
  }

  fun convertSolar2Lunar(solar: SimpleDate, timeZone: Double = VIETNAM_TIMEZONE): LunarDate =
    convertSolar2Lunar(solar.day, solar.month, solar.year, timeZone)

  fun convertSolar2Lunar(dd: Int, mm: Int, yy: Int, timeZone: Double = VIETNAM_TIMEZONE): LunarDate {
    val dayNumber = jdFromDate(dd, mm, yy)
    val k = floor((dayNumber - 2415021.076998695) / 29.530588853).toInt()
    var monthStart = getNewMoonDay(k + 1, timeZone)
    if (monthStart > dayNumber) {
      monthStart = getNewMoonDay(k, timeZone)
    }
    var a11 = getLunarMonth11(yy, timeZone)
    var b11 = a11
    val lunarYearBase: Int
    if (a11 >= monthStart) {
      lunarYearBase = yy
      a11 = getLunarMonth11(yy - 1, timeZone)
    } else {
      lunarYearBase = yy + 1
      b11 = getLunarMonth11(yy + 1, timeZone)
    }
    val lunarDay = dayNumber - monthStart + 1
    val diff = floor((monthStart - a11) / 29.0).toInt()
    var lunarLeap = false
    var lunarMonth = diff + 11
    if (b11 - a11 > 365) {
      val leapMonthDiff = getLeapMonthOffset(a11, timeZone)
      if (diff >= leapMonthDiff) {
        lunarMonth = diff + 10
        if (diff == leapMonthDiff) {
          lunarLeap = true
        }
      }
    }
    if (lunarMonth > 12) {
      lunarMonth -= 12
    }
    val lunarYear = if (lunarMonth >= 11 && diff < 4) lunarYearBase - 1 else lunarYearBase
    return LunarDate(lunarDay, lunarMonth, lunarYear, lunarLeap)
  }

  fun convertLunar2Solar(
    lunarDay: Int,
    lunarMonth: Int,
    lunarYear: Int,
    isLeap: Boolean = false,
    timeZone: Double = VIETNAM_TIMEZONE,
  ): SimpleDate? {
    val a11: Int
    val b11: Int
    if (lunarMonth < 11) {
      a11 = getLunarMonth11(lunarYear - 1, timeZone)
      b11 = getLunarMonth11(lunarYear, timeZone)
    } else {
      a11 = getLunarMonth11(lunarYear, timeZone)
      b11 = getLunarMonth11(lunarYear + 1, timeZone)
    }
    val k = floor(0.5 + (a11 - 2415021.076998695) / 29.530588853).toInt()
    var off = lunarMonth - 11
    if (off < 0) off += 12
    if (b11 - a11 > 365) {
      val leapOff = getLeapMonthOffset(a11, timeZone)
      var leapMonth = leapOff - 2
      if (leapMonth <= 0) leapMonth += 12
      if (isLeap && lunarMonth != leapMonth) {
        return null
      } else if (isLeap || off >= leapOff) {
        off += 1
      }
    } else if (isLeap) {
      return null
    }
    val monthStart = getNewMoonDay(k + off, timeZone)
    val nextMonthStart = getNewMoonDay(k + off + 1, timeZone)
    val monthLength = nextMonthStart - monthStart
    val safeDay = lunarDay.coerceIn(1, monthLength)
    return jdToDate(monthStart + safeDay - 1)
  }

  /**
   * Returns the leap lunar month number (1..12) for the given lunar year, or null if not a leap year.
   */
  fun getLeapMonthOfYear(lunarYear: Int, timeZone: Double = VIETNAM_TIMEZONE): Int? {
    val prev11 = getLunarMonth11(lunarYear - 1, timeZone)
    val curr11 = getLunarMonth11(lunarYear, timeZone)
    if (curr11 - prev11 > 365) {
      val leapOff = getLeapMonthOffset(prev11, timeZone)
      var leapMonth = leapOff - 2
      if (leapMonth <= 0) leapMonth += 12
      if (leapMonth < 11) return leapMonth
    }
    val next11 = getLunarMonth11(lunarYear + 1, timeZone)
    if (next11 - curr11 > 365) {
      val leapOff = getLeapMonthOffset(curr11, timeZone)
      var leapMonth = leapOff - 2
      if (leapMonth <= 0) leapMonth += 12
      if (leapMonth >= 11) return leapMonth
    }
    return null
  }

  fun getLunarMonthLength(solar: SimpleDate, timeZone: Double = VIETNAM_TIMEZONE): Int {
    val jd = solar.julianDay
    val k = floor((jd - 2415021.076998695) / 29.530588853).toInt()
    var monthStart = getNewMoonDay(k + 1, timeZone)
    val nextStart: Int
    if (monthStart > jd) {
      monthStart = getNewMoonDay(k, timeZone)
      nextStart = getNewMoonDay(k + 1, timeZone)
    } else {
      nextStart = getNewMoonDay(k + 2, timeZone)
    }
    return nextStart - monthStart
  }

  fun daysInSolarMonth(year: Int, month: Int): Int = when (month) {
    1, 3, 5, 7, 8, 10, 12 -> 31
    4, 6, 9, 11 -> 30
    2 -> if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) 29 else 28
    else -> 30
  }

  fun getYearCanChi(lunarYear: Int): String {
    val can = CAN[Math.floorMod(lunarYear + 6, 10)]
    val chi = CHI[Math.floorMod(lunarYear + 8, 12)]
    return "$can $chi"
  }

  fun getYearZodiac(lunarYear: Int): String = ZODIAC_VI[Math.floorMod(lunarYear + 8, 12)]

  fun getMonthCanChi(lunarMonth: Int, lunarYear: Int): String {
    val can = CAN[Math.floorMod(lunarYear * 12 + lunarMonth + 3, 10)]
    val chi = CHI[Math.floorMod(lunarMonth + 1, 12)]
    return "$can $chi"
  }

  fun getDayDetail(solar: SimpleDate): DayDetail {
    val jd = solar.julianDay
    val lunar = convertSolar2Lunar(solar)
    val monthLength = getLunarMonthLength(solar)

    val dayCanIdx = Math.floorMod(jd + 9, 10)
    val dayChiIdx = Math.floorMod(jd + 1, 12)
    val dayCanChi = "${CAN[dayCanIdx]} ${CHI[dayChiIdx]}"

    val monthChiIdx = Math.floorMod(lunar.month + 1, 12)
    val yearCanChi = getYearCanChi(lunar.year)
    val yearZodiac = getYearZodiac(lunar.year)
    val monthCanChi = getMonthCanChi(lunar.month, lunar.year)

    val starStartChi = Math.floorMod((lunar.month - 1) * 2, 12)
    val starOffset = Math.floorMod(dayChiIdx - starStartChi, 12)
    val starName = STAR_NAMES[starOffset]
    val isHoangDao = starOffset in HOANG_DAO_OFFSETS

    val solarTermIdx = getSunLongitude24(jd)
    val solarTerm = SOLAR_TERMS[solarTermIdx]

    val auspiciousSet = AUSPICIOUS_HOURS_BY_CHI[dayChiIdx] ?: emptySet()
    val startHourCan = Math.floorMod(dayCanIdx * 2, 10)
    val hours = HOUR_RANGES.mapIndexed { idx, (range, startH, endH) ->
      val hCan = CAN[Math.floorMod(startHourCan + idx, 10)]
      val hChi = CHI[idx]
      AuspiciousHour(
        chiIndex = idx,
        canChi = "$hCan $hChi",
        chiName = hChi,
        timeRange = range,
        isAuspicious = idx in auspiciousSet,
        startHour = startH,
        endHour = endH,
      )
    }

    val trucIdx = Math.floorMod(dayChiIdx - monthChiIdx, 12)
    val (trucName, trucMeaning, shouldDo) = TRUC_LIST[trucIdx]
    val guidance = DayGuidance(
      trucName = trucName,
      trucMeaning = trucMeaning,
      shouldDo = shouldDo,
      shouldAvoid = TRUC_AVOID[trucIdx],
      hyThanDirection = HY_THAN_BY_CAN[dayCanIdx],
      taiThanDirection = TAI_THAN_BY_CAN[dayCanIdx],
    )

    val phaseRatio = ((lunar.day - 1).toFloat() / monthLength.toFloat()).coerceIn(0f, 1f)
    val phaseName = when {
      lunar.day == 1 -> "Trăng non (Sóc)"
      lunar.day in 2..6 -> "Trăng lưỡi liềm đầu tháng"
      lunar.day in 7..9 -> "Thượng huyền"
      lunar.day in 10..13 -> "Trăng khuyết đầu tháng"
      lunar.day in 14..16 -> "Trăng tròn (Rằm)"
      lunar.day in 17..21 -> "Trăng khuyết cuối tháng"
      lunar.day in 22..24 -> "Hạ huyền"
      else -> "Trăng lưỡi liềm cuối tháng"
    }

    return DayDetail(
      solar = solar,
      lunar = lunar,
      lunarMonthLength = monthLength,
      yearCanChi = yearCanChi,
      yearZodiac = yearZodiac,
      monthCanChi = monthCanChi,
      dayCanChi = dayCanChi,
      dayStarName = starName,
      isHoangDaoDay = isHoangDao,
      solarTerm = solarTerm,
      hours = hours,
      guidance = guidance,
      holidays = VietnameseHolidays.getHolidaysForDate(solar, lunar),
      moonPhaseRatio = phaseRatio,
      moonPhaseName = phaseName,
    )
  }

  fun getMonthDays(year: Int, month: Int): List<DayDetail> {
    val count = daysInSolarMonth(year, month)
    return (1..count).map { day -> getDayDetail(SimpleDate(year, month, day)) }
  }
}
