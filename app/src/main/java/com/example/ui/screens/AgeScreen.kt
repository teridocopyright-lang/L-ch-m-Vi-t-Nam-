package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.lunar.LunarCalendar
import com.example.lunar.SimpleDate
import com.example.ui.AgeState
import com.example.ui.components.EditorialCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LunarTheme
import java.text.NumberFormat
import java.util.Locale

private enum class DateFieldType(val label: String, val min: Int, val max: Int) {
  DAY("Ngày", 1, 31),
  MONTH("Tháng", 1, 12),
  YEAR("Năm", 1900, 2100),
}

@Composable
fun AgeScreen(
  state: AgeState,
  today: SimpleDate,
  onSetInputMode: (Boolean) -> Unit,
  onUpdateBirthDate: (day: Int?, month: Int?, year: Int?, isLeap: Boolean?) -> Unit,
  onOpenOnToday: (SimpleDate) -> Unit,
  modifier: Modifier = Modifier,
) {
  val isMc = LunarTheme.extended.isMinecraft
  val result = remember(state, today) { state.calculate(today) }
  val numberFormat = remember { NumberFormat.getIntegerInstance(Locale.forLanguageTag("vi-VN")) }
  var editingField by remember { mutableStateOf<DateFieldType?>(null) }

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
            text = "TÍNH TUỔI ÂM & DƯƠNG",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = "Tuổi & Can Chi",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
        }
      }

      // Input calendar mode toggle
      item {
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
          SegmentedButton(
            selected = state.inputIsSolar,
            onClick = { onSetInputMode(true) },
            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
            modifier = Modifier.testTag("age_mode_solar"),
          ) {
            Text("Sinh Dương lịch")
          }
          SegmentedButton(
            selected = !state.inputIsSolar,
            onClick = { onSetInputMode(false) },
            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
            modifier = Modifier.testTag("age_mode_lunar"),
          ) {
            Text("Sinh Âm lịch")
          }
        }
      }

      // Birth date input card
      item {
        EditorialCard(modifier = Modifier.fillMaxWidth()) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = if (state.inputIsSolar) "Ngày sinh Dương lịch" else "Ngày sinh Âm lịch",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = "Chạm số để nhập",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              AgeDateStepper(
                label = "Ngày",
                value = "%02d".format(state.day),
                isMc = isMc,
                onTapValue = { editingField = DateFieldType.DAY },
                onDecrement = { onUpdateBirthDate(state.day - 1, null, null, null) },
                onIncrement = { onUpdateBirthDate(state.day + 1, null, null, null) },
                modifier = Modifier
                  .weight(1f)
                  .testTag("age_day_stepper"),
              )
              AgeDateStepper(
                label = "Tháng",
                value = "%02d".format(state.month),
                isMc = isMc,
                onTapValue = { editingField = DateFieldType.MONTH },
                onDecrement = { onUpdateBirthDate(null, state.month - 1, null, null) },
                onIncrement = { onUpdateBirthDate(null, state.month + 1, null, null) },
                modifier = Modifier
                  .weight(1f)
                  .testTag("age_month_stepper"),
              )
              AgeDateStepper(
                label = "Năm",
                value = state.year.toString(),
                isMc = isMc,
                onTapValue = { editingField = DateFieldType.YEAR },
                onDecrement = { onUpdateBirthDate(null, null, state.year - 1, null) },
                onIncrement = { onUpdateBirthDate(null, null, state.year + 1, null) },
                modifier = Modifier
                  .weight(1.25f)
                  .testTag("age_year_stepper"),
              )
            }

            // Quick year jump chips
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              FilterChip(
                selected = false,
                onClick = { onUpdateBirthDate(null, null, state.year - 10, null) },
                label = { Text("-10 năm") },
                shape = RoundedCornerShape(if (isMc) 2.dp else 12.dp),
                modifier = Modifier.testTag("age_year_minus_10"),
              )
              FilterChip(
                selected = false,
                onClick = { onUpdateBirthDate(null, null, state.year + 10, null) },
                label = { Text("+10 năm") },
                shape = RoundedCornerShape(if (isMc) 2.dp else 12.dp),
                modifier = Modifier.testTag("age_year_plus_10"),
              )
              listOf(1980, 1990, 2000, 2010).forEach { presetYear ->
                FilterChip(
                  selected = state.year == presetYear,
                  onClick = { onUpdateBirthDate(null, null, presetYear, null) },
                  label = { Text(presetYear.toString()) },
                  shape = RoundedCornerShape(if (isMc) 2.dp else 12.dp),
                  modifier = Modifier.testTag("age_preset_$presetYear"),
                )
              }
            }

            if (!state.inputIsSolar) {
              val leapMonth = state.leapMonthOfYear
              if (leapMonth != null) {
                Surface(
                  modifier = Modifier.fillMaxWidth(),
                  shape = RoundedCornerShape(if (isMc) 2.dp else 14.dp),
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
                          "Bật nếu sinh vào tháng $leapMonth nhuận"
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
                      onCheckedChange = { onUpdateBirthDate(null, null, null, it) },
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

      // Main Result Hero Card
      if (result != null) {
        item {
          Surface(
            modifier = Modifier
              .fillMaxWidth()
              .testTag("age_result_card"),
            shape = RoundedCornerShape(if (isMc) 4.dp else 24.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
            border = BorderStroke(
              if (isMc) 2.dp else 1.dp,
              MaterialTheme.colorScheme.primary.copy(alpha = if (isMc) 0.7f else 0.3f),
            ),
          ) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Cake,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                )
                Text(
                  text = if (result.isFutureBirth) "Ngày sinh ở tương lai" else "Kết quả tính tuổi",
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.primary,
                )
              }

              if (result.isFutureBirth) {
                Text(
                  text = "Còn ${numberFormat.format(today.daysUntil(result.birthSolar))} ngày nữa đến ngày đã chọn (${result.birthSolar.formatted()}).",
                  style = MaterialTheme.typography.bodyLarge,
                  color = MaterialTheme.colorScheme.onBackground,
                )
              } else {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = "${result.solarYears} tuổi",
                      style = MaterialTheme.typography.displaySmall,
                      color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                      text = "${result.solarMonths} tháng · ${result.solarDays} ngày",
                      style = MaterialTheme.typography.bodyMedium,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                  Surface(
                    shape = RoundedCornerShape(if (isMc) 2.dp else 16.dp),
                    color = MaterialTheme.colorScheme.primary,
                  ) {
                    Column(
                      modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                      horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                      Text(
                        text = "${result.tuoiMu}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary,
                      )
                      Text(
                        text = "tuổi mụ",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                      )
                    }
                  }
                }

                // Birthday cycle progress bar
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Text(
                      text = if (result.isSolarBirthdayToday) {
                        "Chúc mừng sinh nhật hôm nay!"
                      } else {
                        "Tiến trình đến tuổi ${result.solarYears + 1}"
                      },
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                      text = "${(result.yearProgress * 100).toInt()}%",
                      style = MaterialTheme.typography.labelSmall,
                      fontWeight = FontWeight.SemiBold,
                      color = MaterialTheme.colorScheme.primary,
                    )
                  }
                  LinearProgressIndicator(
                    progress = { result.yearProgress },
                    modifier = Modifier
                      .fillMaxWidth()
                      .height(8.dp)
                      .clip(RoundedCornerShape(if (isMc) 0.dp else 50.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                    strokeCap = if (isMc) StrokeCap.Butt else StrokeCap.Round,
                  )
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f))

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  StatChip(
                    value = numberFormat.format(result.totalDaysLived),
                    label = "ngày đã sống",
                    isMc = isMc,
                    modifier = Modifier.weight(1f),
                  )
                  StatChip(
                    value = numberFormat.format(result.totalWeeksLived),
                    label = "tuần",
                    isMc = isMc,
                    modifier = Modifier.weight(1f),
                  )
                  StatChip(
                    value = numberFormat.format(result.totalMonthsLived),
                    label = "tháng",
                    isMc = isMc,
                    modifier = Modifier.weight(1f),
                  )
                }
              }

              Button(
                onClick = { onOpenOnToday(result.birthSolar) },
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("age_open_birth_day_button"),
                shape = RoundedCornerShape(if (isMc) 2.dp else 14.dp),
              ) {
                Text("Xem ngày sinh trên Lịch ngày")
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

        // Birthday countdown section
        if (!result.isFutureBirth) {
          item {
            SectionHeader(
              title = "Sinh nhật tiếp theo",
              subtitle = "Tự động quy đổi cả ngày Dương và Âm lịch",
            )
          }

          item {
            EditorialCard(modifier = Modifier.fillMaxWidth()) {
              Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                BirthdayRow(
                  title = "Dương lịch",
                  subtitle = "${result.nextSolarBirthday.dayOfWeekVietnamese}, ${result.nextSolarBirthday.formatted()}",
                  daysLeft = result.daysUntilSolarBirthday,
                  isToday = result.isSolarBirthdayToday,
                  isMc = isMc,
                )
                HorizontalDivider(color = LunarTheme.extended.hairline)
                BirthdayRow(
                  title = "Âm lịch (${result.nextLunarBirthdayLabel})",
                  subtitle = result.nextLunarBirthdaySolar?.let {
                    "${it.dayOfWeekVietnamese}, ${it.formatted()}"
                  } ?: "Không xác định",
                  daysLeft = result.daysUntilLunarBirthday ?: 0,
                  isToday = result.isLunarBirthdayToday,
                  isMc = isMc,
                )
              }
            }
          }
        }

        // Can Chi, Nap Am & Traditional Info
        item {
          SectionHeader(
            title = "Thông tin Can Chi & Mệnh",
            subtitle = "Tính theo năm Âm lịch ${result.referenceLunar.year} (${LunarCalendar.getYearCanChi(result.referenceLunar.year)})",
          )
        }

        item {
          EditorialCard(modifier = Modifier.fillMaxWidth()) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              InfoLine(
                label = "Ngày sinh Dương lịch",
                value = "${result.birthSolar.dayOfWeekVietnamese}, ${result.birthSolar.formatted()}",
              )
              InfoLine(
                label = "Ngày sinh Âm lịch",
                value = result.birthLunar.fullLabel,
              )
              HorizontalDivider(color = LunarTheme.extended.hairline)
              InfoLine(
                label = "Năm Can Chi · Con giáp",
                value = "${result.birthYearCanChi} · Con ${result.birthZodiac}",
              )
              InfoLine(
                label = "Tháng · Ngày sinh",
                value = "Tháng ${result.birthMonthCanChi} · Ngày ${result.birthDayCanChi}",
              )
              InfoLine(
                label = "Mệnh Ngũ hành (Nạp Âm)",
                value = "${result.napAm} (hành ${result.element})",
              )
              InfoLine(
                label = "Cung Hoàng Đạo",
                value = result.westernZodiac,
              )
              HorizontalDivider(color = LunarTheme.extended.hairline)
              StatusInfoRow(
                title = "Tam Tai năm ${LunarCalendar.getYearCanChi(result.referenceLunar.year)}",
                detail = result.tamTaiLabel,
                isWarning = result.isTamTai,
                isMc = isMc,
              )
              StatusInfoRow(
                title = "Kim Lâu (tuổi mụ ${result.tuoiMu})",
                detail = result.kimLauLabel,
                isWarning = result.isKimLau,
                isMc = isMc,
              )
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(16.dp)) }
    }
  }

  editingField?.let { field ->
    val currentVal = when (field) {
      DateFieldType.DAY -> state.day
      DateFieldType.MONTH -> state.month
      DateFieldType.YEAR -> state.year
    }
    val effectiveMax = if (field == DateFieldType.DAY) state.maxDay else field.max
    NumberInputDialog(
      title = "Nhập ${field.label.lowercase()}",
      initialValue = currentVal,
      range = field.min..effectiveMax,
      onDismiss = { editingField = null },
      onConfirm = { newVal ->
        when (field) {
          DateFieldType.DAY -> onUpdateBirthDate(newVal, null, null, null)
          DateFieldType.MONTH -> onUpdateBirthDate(null, newVal, null, null)
          DateFieldType.YEAR -> onUpdateBirthDate(null, null, newVal, null)
        }
        editingField = null
      },
    )
  }
}

@Composable
private fun AgeDateStepper(
  label: String,
  value: String,
  isMc: Boolean,
  onTapValue: () -> Unit,
  onDecrement: () -> Unit,
  onIncrement: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(if (isMc) 2.dp else 16.dp),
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
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .heightIn(min = 48.dp)
          .clickable(onClick = onTapValue)
          .padding(vertical = 4.dp),
        contentAlignment = Alignment.Center,
      ) {
        Text(
          text = value,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onSurface,
          textAlign = TextAlign.Center,
        )
      }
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

@Composable
private fun StatChip(
  value: String,
  label: String,
  isMc: Boolean,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(if (isMc) 2.dp else 12.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.85f),
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Text(
        text = value,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
      )
    }
  }
}

@Composable
private fun BirthdayRow(
  title: String,
  subtitle: String,
  daysLeft: Int,
  isToday: Boolean,
  isMc: Boolean,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Surface(
      shape = RoundedCornerShape(if (isMc) 2.dp else 12.dp),
      color = if (isToday) {
        MaterialTheme.colorScheme.primary
      } else {
        MaterialTheme.colorScheme.secondaryContainer
      },
      modifier = Modifier.size(44.dp),
    ) {
      Box(contentAlignment = Alignment.Center) {
        Icon(
          imageVector = if (isToday) Icons.Rounded.AutoAwesome else Icons.Rounded.CalendarMonth,
          contentDescription = null,
          tint = if (isToday) {
            MaterialTheme.colorScheme.onPrimary
          } else {
            MaterialTheme.colorScheme.onSecondaryContainer
          },
          modifier = Modifier.size(22.dp),
        )
      }
    }
    Spacer(modifier = Modifier.width(12.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
    Spacer(modifier = Modifier.width(8.dp))
    Surface(
      shape = RoundedCornerShape(if (isMc) 2.dp else 50.dp),
      color = if (isToday || daysLeft <= 14) {
        MaterialTheme.colorScheme.primary
      } else {
        MaterialTheme.colorScheme.surfaceVariant
      },
    ) {
      Text(
        text = if (isToday) "Hôm nay!" else "$daysLeft ngày",
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.SemiBold,
        color = if (isToday || daysLeft <= 14) {
          MaterialTheme.colorScheme.onPrimary
        } else {
          MaterialTheme.colorScheme.onSurfaceVariant
        },
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
      )
    }
  }
}

@Composable
private fun InfoLine(
  label: String,
  value: String,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.Top,
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      modifier = Modifier.weight(0.9f),
    )
    Spacer(modifier = Modifier.width(12.dp))
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium,
      fontWeight = FontWeight.Medium,
      color = MaterialTheme.colorScheme.onSurface,
      textAlign = TextAlign.End,
      modifier = Modifier.weight(1.1f),
    )
  }
}

@Composable
private fun StatusInfoRow(
  title: String,
  detail: String,
  isWarning: Boolean,
  isMc: Boolean,
) {
  Surface(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(if (isMc) 2.dp else 12.dp),
    color = if (isWarning) {
      MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
    } else {
      MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)
    },
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Icon(
        imageVector = if (isWarning) Icons.Rounded.Info else Icons.Rounded.CheckCircle,
        contentDescription = null,
        tint = if (isWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.size(20.dp),
      )
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = detail,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}

@Composable
private fun NumberInputDialog(
  title: String,
  initialValue: Int,
  range: IntRange,
  onDismiss: () -> Unit,
  onConfirm: (Int) -> Unit,
) {
  var text by remember(initialValue) { mutableStateOf(initialValue.toString()) }
  val parsed = text.toIntOrNull()
  val isValid = parsed != null && parsed in range

  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text(title) },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        OutlinedTextField(
          value = text,
          onValueChange = { input -> text = input.filter { it.isDigit() }.take(4) },
          singleLine = true,
          isError = text.isNotEmpty() && !isValid,
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          supportingText = { Text("Khoảng hợp lệ: ${range.first} – ${range.last}") },
          modifier = Modifier
            .fillMaxWidth()
            .testTag("age_number_input"),
        )
      }
    },
    confirmButton = {
      Button(
        onClick = { if (parsed != null) onConfirm(parsed.coerceIn(range)) },
        enabled = isValid,
      ) {
        Text("Xác nhận")
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Hủy")
      }
    },
  )
}
