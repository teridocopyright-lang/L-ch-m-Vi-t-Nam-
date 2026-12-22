package com.example.lunar

object VietnameseHolidays {

  private data class HolidayRule(
    val name: String,
    val day: Int,
    val month: Int,
    val isLunar: Boolean,
    val isMajor: Boolean,
    val description: String,
  )

  private val RULES = listOf(
    // Lunar holidays
    HolidayRule("Tết Nguyên Đán", 1, 1, true, true, "Mùng 1 Tết — khởi đầu năm mới âm lịch"),
    HolidayRule("Mùng 2 Tết", 2, 1, true, true, "Chúc Tết họ hàng, du xuân"),
    HolidayRule("Mùng 3 Tết", 3, 1, true, true, "Lễ hóa vàng, thăm thầy cô"),
    HolidayRule("Rằm tháng Giêng (Tết Nguyên Tiêu)", 15, 1, true, true, "Lễ hội đèn hoa, cầu an đầu năm"),
    HolidayRule("Tết Hàn Thực", 3, 3, true, false, "Phong tục làm bánh trôi, bánh chay"),
    HolidayRule("Giỗ Tổ Hùng Vương", 10, 3, true, true, "Quốc lễ tưởng nhớ các Vua Hùng"),
    HolidayRule("Lễ Phật Đản", 15, 4, true, false, "Ngày kỷ niệm Đức Phật đản sinh"),
    HolidayRule("Tết Đoan Ngọ", 5, 5, true, true, "Tết diệt sâu bọ, ăn cơm rượu nếp"),
    HolidayRule("Lễ Thất Tịch", 7, 7, true, false, "Ngày Ngưu Lang – Chức Nữ gặp nhau"),
    HolidayRule("Lễ Vu Lan (Rằm tháng 7)", 15, 7, true, true, "Mùa báo hiếu cha mẹ và tổ tiên"),
    HolidayRule("Tết Trung Thu", 15, 8, true, true, "Đêm hội trăng rằm, rước đèn phá cỗ"),
    HolidayRule("Tết Trùng Cửu", 9, 9, true, false, "Ngày lễ hướng về sức khỏe và trường thọ"),
    HolidayRule("Tết Hạ Nguyên", 15, 10, true, false, "Lễ tạ ơn mùa màng cuối năm"),
    HolidayRule("Ông Công Ông Táo", 23, 12, true, true, "Tiễn Táo quân về trời báo cáo cuối năm"),

    // Solar holidays
    HolidayRule("Tết Dương Lịch", 1, 1, false, true, "Ngày đầu năm mới theo lịch Dương"),
    HolidayRule("Quốc tế Phụ nữ", 8, 3, false, false, "Ngày tôn vinh phụ nữ toàn cầu"),
    HolidayRule("Giải phóng miền Nam", 30, 4, false, true, "Ngày thống nhất đất nước"),
    HolidayRule("Quốc tế Lao động", 1, 5, false, true, "Ngày kỷ niệm người lao động"),
    HolidayRule("Quốc tế Thiếu nhi", 1, 6, false, false, "Ngày hội dành cho trẻ em"),
    HolidayRule("Quốc khánh Việt Nam", 2, 9, false, true, "Ngày kỷ niệm khai sinh nước Việt Nam"),
    HolidayRule("Ngày Phụ nữ Việt Nam", 20, 10, false, false, "Tôn vinh người phụ nữ Việt Nam"),
    HolidayRule("Ngày Nhà giáo Việt Nam", 20, 11, false, false, "Tri ân các thầy cô giáo"),
    HolidayRule("Lễ Giáng Sinh", 25, 12, false, false, "Mùa an lành cuối năm"),
  )

  fun getHolidaysForDate(solar: SimpleDate, lunar: LunarDate): List<HolidayItem> {
    val result = mutableListOf<HolidayItem>()
    for (rule in RULES) {
      val matches = if (rule.isLunar) {
        !lunar.isLeap && lunar.day == rule.day && lunar.month == rule.month
      } else {
        solar.day == rule.day && solar.month == rule.month
      }
      if (matches) {
        result += HolidayItem(
          name = rule.name,
          isLunar = rule.isLunar,
          day = rule.day,
          month = rule.month,
          isMajor = rule.isMajor,
          description = rule.description,
          solarDate = solar,
        )
      }
    }
    // Monthly lunar observances if not already a named holiday
    if (lunar.day == 1 && result.none { it.isLunar }) {
      result += HolidayItem(
        name = "Mùng 1 tháng ${lunar.month}${if (lunar.isLeap) " nhuận" else ""}",
        isLunar = true,
        day = 1,
        month = lunar.month,
        isMajor = false,
        description = "Ngày Sóc đầu tháng âm lịch",
        solarDate = solar,
      )
    } else if (lunar.day == 15 && result.none { it.isLunar }) {
      result += HolidayItem(
        name = "Rằm tháng ${lunar.month}${if (lunar.isLeap) " nhuận" else ""}",
        isLunar = true,
        day = 15,
        month = lunar.month,
        isMajor = false,
        description = "Ngày Vọng trăng tròn giữa tháng âm lịch",
        solarDate = solar,
      )
    }
    return result
  }

  /**
   * Returns upcoming holidays within the next year starting from [fromDate], sorted chronologically.
   */
  fun getUpcomingHolidays(fromDate: SimpleDate, limit: Int = 10): List<Pair<HolidayItem, Int>> {
    val items = mutableListOf<Pair<HolidayItem, Int>>()
    val years = listOf(fromDate.year, fromDate.year + 1)

    for (rule in RULES) {
      if (rule.name == "Mùng 2 Tết" || rule.name == "Mùng 3 Tết") continue
      for (y in years) {
        val targetSolar = if (rule.isLunar) {
          LunarCalendar.convertLunar2Solar(rule.day, rule.month, y, false)
        } else {
          SimpleDate(y, rule.month, rule.day)
        } ?: continue
        val diff = fromDate.daysUntil(targetSolar)
        if (diff >= 0 && diff <= 366) {
          items += HolidayItem(
            name = rule.name,
            isLunar = rule.isLunar,
            day = rule.day,
            month = rule.month,
            isMajor = rule.isMajor,
            description = rule.description,
            solarDate = targetSolar,
          ) to diff
          break
        }
      }
    }
    return items.sortedBy { it.second }.take(limit)
  }
}
