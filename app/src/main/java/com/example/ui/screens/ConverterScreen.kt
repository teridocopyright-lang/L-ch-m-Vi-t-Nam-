package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.lunar.HolidayItem
import com.example.lunar.LunarCalendar
import com.example.lunar.SimpleDate
import com.example.ui.ConverterState
import com.example.ui.components.EditorialCard
import com.example.ui.components.HoangDaoBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LunarTheme

@Composable
fun ConverterScreen(
  state: ConverterState,
  upcomingHolidays: List<Pair<HolidayItem, Int>>,
  onSetMode: (Boolean) -> Unit,
  onUpdateDate: (day: Int?, month: Int?, year: Int?, isLeap: Boolean?) -> Unit,
  onOpenOnToday: (SimpleDate) -> Unit,
  modifier: Modifier = Modifier,
) {
  val result = state.resultDetail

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
      item {
        Column {
          Text(
            text = "CÔNG CỤ TRA CỨU",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = "Đổi ngày & Lễ Tết",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
        }
      }

      // Converter Mode Toggle
      item {
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
          SegmentedButton(
            selected = state.solarToLunar,
            onClick = { onSetMode(true) },
            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
            modifier = Modifier.testTag("mode_solar_to_lunar"),
          ) {
            Text("Dương → Âm")
          }
          SegmentedButton(
            selected = !state.solarToLunar,
            onClick = { onSetMode(false) },
            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
            modifier = Modifier.testTag("mode_lunar_to_solar"),
          ) {
            Text("Âm → Dương")
          }
        }
      }

      // Date Steppers Card
      item {
        EditorialCard(modifier = Modifier.fillMaxWidth()) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = if (state.solarToLunar) "Chọn ngày Dương lịch" else "Chọn ngày Âm lịch",
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              NumberStepper(
                label = "Ngày",
                value = "%02d".format(state.day),
                onDecrement = { onUpdateDate(state.day - 1, null, null, null) },
                onIncrement = { onUpdateDate(state.day + 1, null, null, null) },
                modifier = Modifier.weight(1f),
              )
              NumberStepper(
                label = "Tháng",
                value = "%02d".format(state.month),
                onDecrement = { onUpdateDate(null, state.month - 1, null, null) },
                onIncrement = { onUpdateDate(null, state.month + 1, null, null) },
                modifier = Modifier.weight(1f),
              )
              NumberStepper(
                label = "Năm",
                value = state.year.toString(),
                onDecrement = { onUpdateDate(null, null, state.year - 1, null) },
                onIncrement = { onUpdateDate(null, null, state.year + 1, null) },
                modifier = Modifier.weight(1.25f),
              )
            }

            if (!state.solarToLunar) {
              val leapMonth = state.leapMonthOfYear
              if (leapMonth != null) {
                Surface(
                  modifier = Modifier.fillMaxWidth(),
                  shape = RoundedCornerShape(14.dp),
                  color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Column(modifier = Modifier.weight(1f)) {
                      Text(
                        text = "Tháng nhuận (Năm ${state.year} nhuận tháng $leapMonth)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                      )
                      Text(
                        text = if (state.month == leapMonth) {
                          "Bật để chọn tháng $leapMonth nhuận"
                        } else {
                          "Chuyển tháng về $leapMonth để bật nhuận"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                      )
                    }
                    Switch(
                      checked = state.isLeapMonth && state.month == leapMonth,
                      enabled = state.month == leapMonth,
                      onCheckedChange = { onUpdateDate(null, null, null, it) },
                    )
                  }
                }
              } else {
                Text(
                  text = "Năm ${LunarCalendar.getYearCanChi(state.year)} (${state.year}) không có tháng nhuận.",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }

      // Converted Result Card
      if (result != null) {
        item {
          val isMc = LunarTheme.extended.isMinecraft
          Surface(
            modifier = Modifier
              .fillMaxWidth()
              .testTag("converter_result_card"),
            shape = RoundedCornerShape(if (isMc) 4.dp else 24.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
            border = BorderStroke(if (isMc) 2.dp else 1.dp, MaterialTheme.colorScheme.primary.copy(alpha = if (isMc) 0.7f else 0.3f)),
          ) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.SwapHoriz,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                )
                Text(
                  text = if (state.solarToLunar) "Kết quả Âm lịch" else "Kết quả Dương lịch",
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.primary,
                )
              }

              Text(
                text = if (state.solarToLunar) {
                  result.lunar.fullLabel
                } else {
                  "${result.solar.dayOfWeekVietnamese}, ${result.solar.formatted()}"
                },
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
              )

              Text(
                text = if (state.solarToLunar) {
                  "${result.solar.dayOfWeekVietnamese} · Năm ${result.yearCanChi} · Tuổi ${result.yearZodiac}"
                } else {
                  "Âm lịch: ${result.lunar.fullLabel} (${result.yearCanChi})"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )

              HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                HoangDaoBadge(
                  isHoangDao = result.isHoangDaoDay,
                  starName = result.dayStarName,
                )
                Text(
                  text = "Tiết ${result.solarTerm}",
                  style = MaterialTheme.typography.labelMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }

              Text(
                text = "Ngày ${result.dayCanChi} · Tháng ${result.monthCanChi} · Trực ${result.guidance.trucName}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )

              Button(
                onClick = { onOpenOnToday(result.solar) },
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("converter_open_day_button"),
                shape = RoundedCornerShape(if (isMc) 2.dp else 14.dp),
              ) {
                Text("Mở trên Lịch ngày")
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

      // Upcoming Vietnamese Holidays List
      item {
        Spacer(modifier = Modifier.height(4.dp))
        SectionHeader(
          title = "Lễ Tết Việt Nam sắp tới",
          subtitle = "Tự động quy đổi cả ngày Âm và Dương lịch",
        )
      }

      items(upcomingHolidays) { (holiday, daysLeft) ->
        Surface(
          modifier = Modifier
            .fillMaxWidth()
            .clickable { holiday.solarDate?.let(onOpenOnToday) },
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
              color = if (holiday.isLunar) {
                MaterialTheme.colorScheme.primaryContainer
              } else {
                MaterialTheme.colorScheme.secondaryContainer
              },
              modifier = Modifier.size(50.dp),
            ) {
              Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
              ) {
                Text(
                  text = "${holiday.day}/${holiday.month}",
                  style = MaterialTheme.typography.labelLarge,
                  color = if (holiday.isLunar) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                  } else {
                    MaterialTheme.colorScheme.onSecondaryContainer
                  },
                )
                Text(
                  text = if (holiday.isLunar) "ÂL" else "DL",
                  style = MaterialTheme.typography.labelSmall,
                  color = if (holiday.isLunar) {
                    MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                  } else {
                    MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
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
                text = holiday.solarDate?.let { "${it.dayOfWeekVietnamese}, ${it.formatted()}" }.orEmpty(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
              shape = RoundedCornerShape(50),
              color = if (daysLeft <= 14) {
                MaterialTheme.colorScheme.primary
              } else {
                MaterialTheme.colorScheme.surfaceVariant
              },
            ) {
              Text(
                text = if (daysLeft == 0) "Hôm nay" else "$daysLeft ngày",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = if (daysLeft <= 14) {
                  MaterialTheme.colorScheme.onPrimary
                } else {
                  MaterialTheme.colorScheme.onSurfaceVariant
                },
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
              )
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(16.dp)) }
    }
  }
}

@Composable
private fun NumberStepper(
  label: String,
  value: String,
  onDecrement: () -> Unit,
  onIncrement: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(16.dp),
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
  ) {
    Column(
      modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = value,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Row(horizontalArrangement = Arrangement.Center) {
        IconButton(onClick = onDecrement) {
          Icon(
            imageVector = Icons.Rounded.Remove,
            contentDescription = "Giảm $label",
            modifier = Modifier.size(18.dp),
          )
        }
        IconButton(onClick = onIncrement) {
          Icon(
            imageVector = Icons.Rounded.Add,
            contentDescription = "Tăng $label",
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}
