package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.lunar.DayDetail
import com.example.lunar.HolidayItem
import com.example.lunar.SimpleDate
import com.example.ui.components.EditorialCard
import com.example.ui.components.HoangDaoBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LunarTheme

private val WEEKDAY_HEADERS = listOf("T2", "T3", "T4", "T5", "T6", "T7", "CN")

@Composable
fun MonthScreen(
  displayYear: Int,
  displayMonth: Int,
  monthDays: List<DayDetail>,
  monthHolidays: List<Pair<DayDetail, HolidayItem>>,
  selectedDate: SimpleDate,
  selectedDetail: DayDetail,
  today: SimpleDate,
  onPrevMonth: () -> Unit,
  onNextMonth: () -> Unit,
  onJumpMonthYear: (Int, Int) -> Unit,
  onSelectDate: (SimpleDate) -> Unit,
  onOpenDetail: (SimpleDate) -> Unit,
  onJumpToday: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var showPickerDialog by remember { mutableStateOf(false) }

  // Monday-first leading blanks (dayOfWeekIndex: 0=Sun..6=Sat -> Monday=0..Sunday=6)
  val firstDayOffset = remember(monthDays) {
    val first = monthDays.firstOrNull()?.solar ?: return@remember 0
    (first.dayOfWeekIndex + 6) % 7
  }

  val rows = remember(monthDays, firstDayOffset) {
    val padded = List<DayDetail?>(firstDayOffset) { null } + monthDays
    padded.chunked(7)
  }

  Box(
    modifier = modifier.fillMaxSize(),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 640.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Month Header Row
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            modifier = Modifier
              .testTag("month_year_picker_trigger")
              .clip(RoundedCornerShape(14.dp))
              .clickable { showPickerDialog = true },
            color = MaterialTheme.colorScheme.surface,
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Rounded.CalendarMonth,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "Tháng $displayMonth, $displayYear",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
              )
            }
          }

          Row(verticalAlignment = Alignment.CenterVertically) {
            if (displayYear != today.year || displayMonth != today.month) {
              IconButton(
                onClick = onJumpToday,
                modifier = Modifier.testTag("month_jump_today_button"),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Today,
                  contentDescription = "Về hôm nay",
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
            }
            IconButton(
              onClick = onPrevMonth,
              modifier = Modifier.testTag("prev_month_button"),
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                contentDescription = stringResource(R.string.cd_prev_month),
              )
            }
            IconButton(
              onClick = onNextMonth,
              modifier = Modifier.testTag("next_month_button"),
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = stringResource(R.string.cd_next_month),
              )
            }
          }
        }
      }

      // Calendar Grid Card
      item {
        EditorialCard(modifier = Modifier.fillMaxWidth()) {
          Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            // Weekday Headers
            Row(modifier = Modifier.fillMaxWidth()) {
              WEEKDAY_HEADERS.forEachIndexed { idx, label ->
                Text(
                  text = label,
                  modifier = Modifier.weight(1f),
                  textAlign = TextAlign.Center,
                  style = MaterialTheme.typography.labelMedium,
                  fontWeight = FontWeight.SemiBold,
                  color = if (idx == 6) {
                    MaterialTheme.colorScheme.primary
                  } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                  },
                )
              }
            }
            HorizontalDivider(
              modifier = Modifier.padding(vertical = 6.dp, horizontal = 4.dp),
              color = LunarTheme.extended.hairline,
            )

            // Weeks
            rows.forEach { week ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(2.dp),
              ) {
                for (i in 0 until 7) {
                  val cell = week.getOrNull(i)
                  if (cell == null) {
                    Spacer(
                      modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.92f),
                    )
                  } else {
                    CalendarDayCell(
                      detail = cell,
                      isToday = cell.solar == today,
                      isSelected = cell.solar == selectedDate,
                      onClick = { onSelectDate(cell.solar) },
                      modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.92f),
                    )
                  }
                }
              }
            }

            Spacer(modifier = Modifier.height(6.dp))
            // Legend Row
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
              horizontalArrangement = Arrangement.spacedBy(16.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              LegendDot(color = LunarTheme.extended.auspicious, label = "Hoàng Đạo")
              LegendDot(color = MaterialTheme.colorScheme.primary, label = "Mùng 1 / Rằm / Lễ")
            }
          }
        }
      }

      // Selected Day Summary Card
      item {
        AnimatedContent(
          targetState = selectedDetail,
          transitionSpec = { fadeIn() togetherWith fadeOut() },
          label = "month_selected_day",
        ) { day ->
          EditorialCard(modifier = Modifier.fillMaxWidth()) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = "${day.solar.dayOfWeekVietnamese}, ${day.solar.formatted()}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "Âm lịch: ${day.lunar.fullLabel}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium,
                  )
                }
                HoangDaoBadge(
                  isHoangDao = day.isHoangDaoDay,
                  starName = day.dayStarName,
                )
              }

              Text(
                text = "Ngày ${day.dayCanChi} · Tháng ${day.monthCanChi} · Năm ${day.yearCanChi} · Tiết ${day.solarTerm}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = "Giờ tốt: ${day.auspiciousHoursCompact}",
                style = MaterialTheme.typography.labelMedium,
                color = LunarTheme.extended.goldAccent,
              )

              if (day.holidays.isNotEmpty()) {
                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                ) {
                  Text(
                    text = day.holidays.joinToString(" · ") { it.name },
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                  )
                }
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
              ) {
                Button(
                  onClick = { onOpenDetail(day.solar) },
                  modifier = Modifier.testTag("open_day_detail_button"),
                  shape = RoundedCornerShape(14.dp),
                ) {
                  Text("Xem chi tiết ngày")
                  Spacer(modifier = Modifier.width(6.dp))
                  Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                  )
                }
              }
            }
          }
        }
      }

      // Month Events List
      if (monthHolidays.isNotEmpty()) {
        item {
          SectionHeader(
            title = "Sự kiện trong tháng $displayMonth",
            subtitle = "Ngày lễ, Mùng 1 và Rằm",
          )
        }
        items(monthHolidays) { (day, holiday) ->
          Surface(
            modifier = Modifier
              .fillMaxWidth()
              .clickable { onOpenDetail(day.solar) },
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            border = BorderStroke(1.dp, LunarTheme.extended.hairline),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (holiday.isMajor) {
                  MaterialTheme.colorScheme.primary
                } else {
                  MaterialTheme.colorScheme.primaryContainer
                },
                modifier = Modifier.size(48.dp),
              ) {
                Column(
                  horizontalAlignment = Alignment.CenterHorizontally,
                  verticalArrangement = Arrangement.Center,
                ) {
                  Text(
                    text = "%02d".format(day.solar.day),
                    style = MaterialTheme.typography.titleMedium,
                    color = if (holiday.isMajor) {
                      MaterialTheme.colorScheme.onPrimary
                    } else {
                      MaterialTheme.colorScheme.onPrimaryContainer
                    },
                  )
                  Text(
                    text = "T${day.solar.month}",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (holiday.isMajor) {
                      MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                    } else {
                      MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    },
                  )
                }
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = holiday.name,
                  style = MaterialTheme.typography.titleSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Text(
                  text = "${holiday.day}/${holiday.month} ${if (holiday.isLunar) "Âm lịch" else "Dương lịch"} · ${day.solar.dayOfWeekVietnamese}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(16.dp)) }
    }
  }

  if (showPickerDialog) {
    MonthYearPickerDialog(
      initialYear = displayYear,
      initialMonth = displayMonth,
      onDismiss = { showPickerDialog = false },
      onConfirm = { y, m ->
        onJumpMonthYear(y, m)
        showPickerDialog = false
      },
    )
  }
}

@Composable
private fun CalendarDayCell(
  detail: DayDetail,
  isToday: Boolean,
  isSelected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val isMc = LunarTheme.extended.isMinecraft
  val cellShape = RoundedCornerShape(if (isMc) 2.dp else 12.dp)
  val bg = when {
    isSelected -> MaterialTheme.colorScheme.primary
    isToday -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
    else -> MaterialTheme.colorScheme.surfaceContainerLowest
  }
  val border = when {
    isSelected -> null
    isToday -> BorderStroke(if (isMc) 2.dp else 1.dp, MaterialTheme.colorScheme.primary)
    isMc -> BorderStroke(1.dp, LunarTheme.extended.hairline.copy(alpha = 0.55f))
    else -> null
  }
  val solarColor = when {
    isSelected -> MaterialTheme.colorScheme.onPrimary
    detail.solar.dayOfWeekIndex == 0 -> MaterialTheme.colorScheme.primary
    else -> MaterialTheme.colorScheme.onSurface
  }
  val lunarColor = when {
    isSelected -> MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
    detail.lunar.isSpecialDay || detail.holidays.any { it.isMajor } -> MaterialTheme.colorScheme.primary
    else -> MaterialTheme.colorScheme.onSurfaceVariant
  }

  Surface(
    modifier = modifier
      .clip(cellShape)
      .clickable(onClick = onClick),
    shape = cellShape,
    color = bg,
    border = border,
  ) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(vertical = 4.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
    ) {
      Text(
        text = detail.solar.day.toString(),
        style = MaterialTheme.typography.titleSmall,
        fontWeight = if (isToday || isSelected) FontWeight.Bold else FontWeight.Medium,
        color = solarColor,
      )
      Text(
        text = detail.lunar.shortLabel,
        style = MaterialTheme.typography.labelSmall,
        color = lunarColor,
        maxLines = 1,
      )
      Spacer(modifier = Modifier.height(2.dp))
      Box(
        modifier = Modifier
          .size(4.5.dp)
          .clip(if (isMc) RoundedCornerShape(0.dp) else CircleShape)
          .background(
            when {
              isSelected -> MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
              detail.holidays.any { it.isMajor } -> MaterialTheme.colorScheme.primary
              detail.isHoangDaoDay -> LunarTheme.extended.auspicious
              else -> MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0f)
            }
          ),
      )
    }
  }
}

@Composable
private fun LegendDot(
  color: androidx.compose.ui.graphics.Color,
  label: String,
) {
  Row(verticalAlignment = Alignment.CenterVertically) {
    Box(
      modifier = Modifier
        .size(6.dp)
        .clip(CircleShape)
        .background(color),
    )
    Spacer(modifier = Modifier.width(6.dp))
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@Composable
private fun MonthYearPickerDialog(
  initialYear: Int,
  initialMonth: Int,
  onDismiss: () -> Unit,
  onConfirm: (Int, Int) -> Unit,
) {
  var year by remember { mutableIntStateOf(initialYear) }
  var month by remember { mutableIntStateOf(initialMonth) }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text("Chọn tháng & năm") },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          IconButton(onClick = { year = (year - 1).coerceAtLeast(1900) }) {
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = "Năm trước")
          }
          Text(
            text = "Năm $year",
            style = MaterialTheme.typography.titleLarge,
          )
          IconButton(onClick = { year = (year + 1).coerceAtMost(2100) }) {
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = "Năm sau")
          }
        }
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          (1..12).chunked(4).forEach { chunk ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              chunk.forEach { m ->
                val selected = m == month
                Surface(
                  modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { month = m },
                  color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Text(
                      text = "T$m",
                      style = MaterialTheme.typography.labelLarge,
                      color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                }
              }
            }
          }
        }
      }
    },
    confirmButton = {
      TextButton(onClick = { onConfirm(year, month) }) {
        Text("Xem lịch")
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Đóng")
      }
    },
  )
}
