package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.lunar.AuspiciousHour
import com.example.lunar.DayDetail
import com.example.lunar.HolidayItem
import com.example.lunar.SimpleDate
import com.example.ui.components.EditorialCard
import com.example.ui.components.HoangDaoBadge
import com.example.ui.components.MoonPhaseDisc
import com.example.ui.components.RegionalHeroArtwork
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LunarTheme
import com.example.widget.AppThemeMode
import com.example.widget.AppVisualStyle

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TodayScreen(
  detail: DayDetail,
  today: SimpleDate,
  currentHour: Int,
  upcomingHolidays: List<Pair<HolidayItem, Int>>,
  appThemeMode: AppThemeMode,
  onPrevDay: () -> Unit,
  onNextDay: () -> Unit,
  onJumpToday: () -> Unit,
  onOpenHolidayDate: (SimpleDate) -> Unit,
  onOpenAgeTab: () -> Unit,
  onOpenWidgetTab: () -> Unit,
  onSelectVisualStyle: (AppVisualStyle) -> Unit,
  onSelectAppTheme: (AppThemeMode) -> Unit,
  modifier: Modifier = Modifier,
) {
  val isToday = detail.solar == today
  val ext = LunarTheme.extended
  val currentStyle = ext.visualStyle
  val isDark = ext.isDark
  var onlyAuspiciousHours by remember { mutableStateOf(false) }
  var showStyleDialog by remember { mutableStateOf(false) }
  var dragAccumulator by remember { mutableFloatStateOf(0f) }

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
      // Spacious Top Header Row (never crowds on 360dp phones)
      item {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "THÁNG ${detail.solar.month} · ${detail.solar.year}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
              )
              Text(
                text = "Lịch Âm",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
              )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
              // Quick Light / Dark mode toggle
              IconButton(
                onClick = {
                  val nextMode = if (isDark) AppThemeMode.LIGHT else AppThemeMode.DARK
                  onSelectAppTheme(nextMode)
                },
                modifier = Modifier.testTag("toggle_dark_mode_button"),
              ) {
                Icon(
                  imageVector = if (isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                  contentDescription = if (isDark) "Chuyển chế độ Sáng" else "Chuyển chế độ Tối",
                  tint = LunarTheme.extended.goldAccent,
                )
              }

              // Style picker dialog button (5 styles + Light/Dark/System)
              IconButton(
                onClick = { showStyleDialog = true },
                modifier = Modifier.testTag("open_style_picker_button"),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Palette,
                  contentDescription = "Chọn phong cách giao diện",
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
            }
          }

          // Compact Day Navigation Row with generous 48.dp touch targets
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            IconButton(
              onClick = onPrevDay,
              modifier = Modifier.testTag("prev_day_button"),
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                contentDescription = stringResource(R.string.cd_prev_day),
                tint = MaterialTheme.colorScheme.onBackground,
              )
            }

            Surface(
              modifier = Modifier
                .testTag("jump_today_button")
                .clip(RoundedCornerShape(if (ext.isMinecraft) 2.dp else 50.dp))
                .clickable(enabled = !isToday, onClick = onJumpToday),
              shape = RoundedCornerShape(if (ext.isMinecraft) 2.dp else 50.dp),
              color = if (isToday) {
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
              } else {
                MaterialTheme.colorScheme.primaryContainer
              },
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.Rounded.Today,
                  contentDescription = null,
                  tint = if (isToday) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                  } else {
                    MaterialTheme.colorScheme.onPrimaryContainer
                  },
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (isToday) "Hôm nay · ${detail.solar.formatted()}" else "Về hôm nay",
                  style = MaterialTheme.typography.labelLarge,
                  color = if (isToday) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                  } else {
                    MaterialTheme.colorScheme.onPrimaryContainer
                  },
                )
              }
            }

            IconButton(
              onClick = onNextDay,
              modifier = Modifier.testTag("next_day_button"),
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = stringResource(R.string.cd_next_day),
                tint = MaterialTheme.colorScheme.onBackground,
              )
            }
          }
        }
      }

      // Hero Tear-off Block Card with Ink-Wash Dawn Artwork
      item {
        AnimatedContent(
          targetState = detail,
          transitionSpec = {
            if (targetState.solar > initialState.solar) {
              (slideInHorizontally { it / 4 } + fadeIn()) togetherWith
                (slideOutHorizontally { -it / 4 } + fadeOut())
            } else {
              (slideInHorizontally { -it / 4 } + fadeIn()) togetherWith
                (slideOutHorizontally { it / 4 } + fadeOut())
            }
          },
          label = "day_hero_transition",
          modifier = Modifier
            .fillMaxWidth()
            .pointerInput(detail.solar) {
              detectHorizontalDragGestures(
                onDragStart = { dragAccumulator = 0f },
                onHorizontalDrag = { _, dragAmount -> dragAccumulator += dragAmount },
                onDragEnd = {
                  if (dragAccumulator > 90f) {
                    onPrevDay()
                  } else if (dragAccumulator < -90f) {
                    onNextDay()
                  }
                  dragAccumulator = 0f
                },
              )
            },
        ) { day ->
          HeroDailyTearOffCard(
            detail = day,
            isToday = day.solar == today,
          )
        }
      }

      // Holiday Banner (if date has holiday or Mùng 1/Rằm)
      if (detail.holidays.isNotEmpty()) {
        item {
          Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Box(
                modifier = Modifier
                  .size(38.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Rounded.AutoAwesome,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.onPrimary,
                  modifier = Modifier.size(20.dp),
                )
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = detail.holidays.joinToString(" · ") { it.name },
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Text(
                  text = detail.holidays.first().description,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
                )
              }
            }
          }
        }
      }

      // Can Chi & Tiết Khí Grid
      item {
        EditorialCard(modifier = Modifier.fillMaxWidth()) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
              MetaCell(
                label = "Năm Âm lịch",
                value = detail.yearCanChi,
                sub = "Tuổi ${detail.yearZodiac}",
                modifier = Modifier.weight(1f),
              )
              Box(
                modifier = Modifier
                  .width(1.dp)
                  .height(48.dp)
                  .background(LunarTheme.extended.hairline),
              )
              MetaCell(
                label = "Tháng Âm lịch",
                value = detail.monthCanChi,
                sub = "Tháng ${detail.lunar.month}${if (detail.lunar.isLeap) " nhuận" else ""}",
                modifier = Modifier.weight(1f),
                padStart = true,
              )
            }
            HorizontalDivider(
              modifier = Modifier.padding(vertical = 12.dp),
              color = LunarTheme.extended.hairline,
            )
            Row(modifier = Modifier.fillMaxWidth()) {
              MetaCell(
                label = "Ngày Can Chi",
                value = detail.dayCanChi,
                sub = "Trực ${detail.guidance.trucName}",
                modifier = Modifier.weight(1f),
              )
              Box(
                modifier = Modifier
                  .width(1.dp)
                  .height(48.dp)
                  .background(LunarTheme.extended.hairline),
              )
              MetaCell(
                label = "Tiết khí",
                value = detail.solarTerm,
                sub = detail.moonPhaseName,
                modifier = Modifier.weight(1f),
                padStart = true,
              )
            }
          }
        }
      }

      // 12 Giờ Trong Ngày Section
      item {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          SectionHeader(
            title = "Giờ trong ngày",
            subtitle = "6 khung giờ Hoàng Đạo cát lành",
            trailing = {
              FilterChip(
                selected = onlyAuspiciousHours,
                onClick = { onlyAuspiciousHours = !onlyAuspiciousHours },
                label = {
                  Text(
                    text = if (onlyAuspiciousHours) "Hoàng đạo" else "Tất cả 12",
                    style = MaterialTheme.typography.labelMedium,
                  )
                },
                modifier = Modifier.testTag("filter_hours_chip"),
              )
            },
          )

          val visibleHours = if (onlyAuspiciousHours) {
            detail.hours.filter { it.isAuspicious }
          } else {
            detail.hours
          }

          FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            maxItemsInEachRow = 3,
          ) {
            visibleHours.forEach { hour ->
              HourPillCard(
                hour = hour,
                isCurrentHour = isToday && hour.containsHour(currentHour),
                modifier = Modifier.weight(1f),
              )
            }
          }
        }
      }

      // Xuất Hành & Nên Làm / Kiêng Kỵ Card
      item {
        EditorialCard(modifier = Modifier.fillMaxWidth()) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Explore,
                contentDescription = null,
                tint = LunarTheme.extended.goldAccent,
                modifier = Modifier.size(20.dp),
              )
              Text(
                text = "Trực ${detail.guidance.trucName} & Hướng xuất hành",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
            Text(
              text = detail.guidance.trucMeaning,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              DirectionBox(
                label = "Hỷ Thần",
                direction = detail.guidance.hyThanDirection,
                modifier = Modifier.weight(1f),
              )
              DirectionBox(
                label = "Tài Thần",
                direction = detail.guidance.taiThanDirection,
                modifier = Modifier.weight(1f),
              )
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Rounded.CheckCircleOutline,
                  contentDescription = null,
                  tint = LunarTheme.extended.auspicious,
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = "Nên làm",
                  style = MaterialTheme.typography.labelLarge,
                  color = LunarTheme.extended.auspicious,
                )
              }
              FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                detail.guidance.shouldDo.forEach { item ->
                  TagPill(
                    text = item,
                    bg = LunarTheme.extended.auspiciousContainer,
                    fg = LunarTheme.extended.auspicious,
                  )
                }
              }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Rounded.Block,
                  contentDescription = null,
                  tint = LunarTheme.extended.inauspicious,
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = "Kiêng kỵ",
                  style = MaterialTheme.typography.labelLarge,
                  color = LunarTheme.extended.inauspicious,
                )
              }
              FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                detail.guidance.shouldAvoid.forEach { item ->
                  TagPill(
                    text = item,
                    bg = LunarTheme.extended.inauspiciousContainer,
                    fg = LunarTheme.extended.inauspicious,
                  )
                }
              }
            }
          }
        }
      }

      // Age Calculator Shortcut Banner
      item {
        val isMc = LunarTheme.extended.isMinecraft
        Surface(
          modifier = Modifier
            .fillMaxWidth()
            .testTag("open_age_promo_card")
            .clickable(onClick = onOpenAgeTab),
          shape = RoundedCornerShape(if (isMc) 4.dp else 20.dp),
          color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
          border = BorderStroke(if (isMc) 2.dp else 1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)),
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Box(
              modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(if (isMc) 2.dp else 14.dp))
                .background(MaterialTheme.colorScheme.primary),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Rounded.Cake,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary,
              )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "Tính tuổi Âm & Dương",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
              )
              Text(
                text = "Tuổi mụ · Can Chi · Nạp Âm · Sinh nhật",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
              )
            }
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onPrimaryContainer,
            )
          }
        }
      }

      // Widget Promo Shortcut Banner
      item {
        val isMc = LunarTheme.extended.isMinecraft
        Surface(
          modifier = Modifier
            .fillMaxWidth()
            .testTag("open_widget_promo_card")
            .clickable(onClick = onOpenWidgetTab),
          shape = RoundedCornerShape(if (isMc) 4.dp else 20.dp),
          color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
          border = BorderStroke(if (isMc) 2.dp else 1.dp, LunarTheme.extended.goldAccent.copy(alpha = 0.3f)),
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Box(
              modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(if (isMc) 2.dp else 14.dp))
                .background(MaterialTheme.colorScheme.primary),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Rounded.Widgets,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary,
              )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "Đưa Lịch Âm ra màn hình chính",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
              )
              Text(
                text = "Cổ điển · Miền Bắc · Miền Trung · Miền Nam · Minecraft",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f),
              )
            }
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSecondaryContainer,
            )
          }
        }
      }

      // Upcoming Holidays Strip
      item {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          SectionHeader(
            title = "Ngày lễ sắp tới",
            subtitle = "Chạm để xem chi tiết trên lịch",
          )
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            items(upcomingHolidays.take(6)) { (holiday, daysLeft) ->
              Surface(
                modifier = Modifier
                  .width(188.dp)
                  .clickable { holiday.solarDate?.let(onOpenHolidayDate) },
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, LunarTheme.extended.hairline),
              ) {
                Column(modifier = Modifier.padding(14.dp)) {
                  val countdown = if (daysLeft == 0) "Hôm nay" else "Còn $daysLeft ngày"
                  Text(
                    text = countdown,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (daysLeft <= 14) {
                      MaterialTheme.colorScheme.primary
                    } else {
                      LunarTheme.extended.goldAccent
                    },
                  )
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = holiday.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                  Spacer(modifier = Modifier.height(2.dp))
                  Text(
                    text = "${holiday.day}/${holiday.month} ${if (holiday.isLunar) "ÂL" else "DL"} · ${holiday.solarDate?.formatted().orEmpty()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                  )
                }
              }
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(16.dp)) }
    }
  }

  if (showStyleDialog) {
    StylePickerDialog(
      currentStyle = currentStyle,
      appThemeMode = appThemeMode,
      onSelectAppTheme = onSelectAppTheme,
      onDismiss = { showStyleDialog = false },
      onSelect = { style ->
        onSelectVisualStyle(style)
        showStyleDialog = false
      },
    )
  }
}

@Composable
private fun StylePickerDialog(
  currentStyle: AppVisualStyle,
  appThemeMode: AppThemeMode,
  onSelectAppTheme: (AppThemeMode) -> Unit,
  onDismiss: () -> Unit,
  onSelect: (AppVisualStyle) -> Unit,
) {
  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text("Giao diện & Chế độ") },
    text = {
      Column(
        modifier = Modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = "Chế độ sáng / tối",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
          AppThemeMode.entries.forEachIndexed { index, mode ->
            SegmentedButton(
              selected = appThemeMode == mode,
              onClick = { onSelectAppTheme(mode) },
              shape = SegmentedButtonDefaults.itemShape(
                index = index,
                count = AppThemeMode.entries.size,
              ),
              modifier = Modifier.testTag("dialog_theme_${mode.id}"),
            ) {
              Text(mode.label, maxLines = 1)
            }
          }
        }
        HorizontalDivider(color = LunarTheme.extended.hairline)
        Text(
          text = "Phong cách hiển thị",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        AppVisualStyle.entries.forEach { style ->
          val selected = style == currentStyle
          val swatchPrimary = when (style) {
            AppVisualStyle.CLASSIC -> Color(0xFFB52626)
            AppVisualStyle.MIEN_BAC -> Color(0xFF1E6A5F)
            AppVisualStyle.MIEN_TRUNG -> Color(0xFF5E2F82)
            AppVisualStyle.MIEN_NAM -> Color(0xFFB57900)
            AppVisualStyle.MINECRAFT -> Color(0xFF5B9E38)
          }
          val swatchAccent = when (style) {
            AppVisualStyle.CLASSIC -> Color(0xFFFAF6F0)
            AppVisualStyle.MIEN_BAC -> Color(0xFFD8607C)
            AppVisualStyle.MIEN_TRUNG -> Color(0xFFF3BA51)
            AppVisualStyle.MIEN_NAM -> Color(0xFF1B6D8A)
            AppVisualStyle.MINECRAFT -> Color(0xFF5AE8E4)
          }
          Surface(
            modifier = Modifier
              .fillMaxWidth()
              .testTag("style_option_${style.id}")
              .clip(RoundedCornerShape(14.dp))
              .clickable { onSelect(style) },
            shape = RoundedCornerShape(14.dp),
            color = if (selected) {
              MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
            } else {
              MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
            },
            border = BorderStroke(
              width = if (selected) 2.dp else 1.dp,
              color = if (selected) MaterialTheme.colorScheme.primary else LunarTheme.extended.hairline,
            ),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Box(
                modifier = Modifier
                  .size(34.dp)
                  .clip(if (style == AppVisualStyle.MINECRAFT) RoundedCornerShape(3.dp) else CircleShape)
                  .background(swatchPrimary),
                contentAlignment = Alignment.Center,
              ) {
                Box(
                  modifier = Modifier
                    .size(12.dp)
                    .clip(if (style == AppVisualStyle.MINECRAFT) RoundedCornerShape(1.dp) else CircleShape)
                    .background(swatchAccent),
                )
              }
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = style.label,
                  style = MaterialTheme.typography.titleSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = style.subtitle,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
              if (selected) {
                Icon(
                  imageVector = Icons.Rounded.CheckCircle,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
            }
          }
        }
      }
    },
    confirmButton = {
      TextButton(onClick = onDismiss) {
        Text("Đóng")
      }
    },
  )
}

@Composable
private fun HeroDailyTearOffCard(
  detail: DayDetail,
  isToday: Boolean,
) {
  val ext = LunarTheme.extended
  val isDark = ext.isDark
  val isMc = ext.isMinecraft
  val isRegional = ext.visualStyle == AppVisualStyle.MIEN_BAC ||
    ext.visualStyle == AppVisualStyle.MIEN_TRUNG ||
    ext.visualStyle == AppVisualStyle.MIEN_NAM

  val topScrim = when {
    isRegional -> Color.Transparent
    isMc && isDark -> Color(0xBB19202B)
    isMc -> Color(0x66EAF4FC)
    isDark -> Color(0xCC241D18)
    else -> Color(0x66FAF6F0)
  }
  val bottomScrim = when {
    isRegional -> Color.Transparent
    isMc && isDark -> Color(0xEC161B23)
    isMc -> Color(0xB8F0F5EC)
    isDark -> Color(0xEE1E1814)
    else -> Color(0xC8FAF6F0)
  }

  Surface(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("hero_daily_card"),
    shape = if (isMc) RoundedCornerShape(4.dp) else RoundedCornerShape(28.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    border = BorderStroke(
      width = if (isMc) 2.5.dp else 1.dp,
      color = if (isMc) Color(0xFF191C16) else ext.hairline,
    ),
    shadowElevation = 2.dp,
  ) {
    Box(modifier = Modifier.fillMaxWidth()) {
      if (isRegional) {
        RegionalHeroArtwork(
          style = ext.visualStyle,
          isDark = isDark,
          modifier = Modifier.matchParentSize(),
        )
      } else {
        Image(
          painter = painterResource(
            id = if (isMc) R.drawable.img_hero_minecraft_1797910753768 else R.drawable.img_hero_dawn_1797910209116
          ),
          contentDescription = stringResource(R.string.cd_hero_art),
          contentScale = ContentScale.Crop,
          modifier = Modifier
            .matchParentSize()
            .alpha(if (isDark) (if (isMc) 0.42f else 0.16f) else (if (isMc) 0.85f else 0.72f)),
        )
        Box(
          modifier = Modifier
            .matchParentSize()
            .background(
              Brush.verticalGradient(listOf(topScrim, bottomScrim))
            ),
        )
      }
      if (isMc) {
        Column(modifier = Modifier.fillMaxWidth().align(Alignment.TopCenter)) {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(4.dp)
              .background(Color(0xFF82C655)),
          )
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(6.dp)
              .background(Color(0xFF5B9E38)),
          )
        }
      }

      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 22.dp, vertical = 22.dp),
      ) {
        // Top row: Weekday + Today badge + Moon Phase Disc
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = detail.solar.dayOfWeekVietnamese,
              style = MaterialTheme.typography.titleLarge,
              color = if (detail.solar.dayOfWeekIndex == 0) {
                MaterialTheme.colorScheme.primary
              } else {
                MaterialTheme.colorScheme.onBackground
              },
            )
            if (isToday) {
              Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.primary,
              ) {
                Text(
                  text = "Hôm nay",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onPrimary,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                )
              }
            }
          }

          MoonPhaseDisc(
            phaseRatio = detail.moonPhaseRatio,
            contentDescription = "${stringResource(R.string.cd_moon_phase)}: ${detail.moonPhaseName}",
            size = 40.dp,
          )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Giant Solar Day + Lunar Block Side-by-Side
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.Bottom,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = "%02d".format(detail.solar.day),
            style = MaterialTheme.typography.displayLarge,
            color = if (detail.solar.dayOfWeekIndex == 0) {
              MaterialTheme.colorScheme.primary
            } else {
              MaterialTheme.colorScheme.onBackground
            },
          )

          Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier.padding(bottom = 10.dp),
          ) {
            Text(
              text = "ÂM LỊCH",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text = "%02d".format(detail.lunar.day),
              style = MaterialTheme.typography.displayMedium,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = "Tháng ${detail.lunar.month}${if (detail.lunar.isLeap) " nhuận" else ""}",
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
              text = "Năm ${detail.yearCanChi}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = LunarTheme.extended.hairline)
        Spacer(modifier = Modifier.height(12.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          HoangDaoBadge(
            isHoangDao = detail.isHoangDaoDay,
            starName = detail.dayStarName,
          )
          Text(
            text = "Vuốt để đổi ngày",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f),
          )
        }
      }
    }
  }
}

@Composable
private fun MetaCell(
  label: String,
  value: String,
  sub: String,
  modifier: Modifier = Modifier,
  padStart: Boolean = false,
) {
  Column(
    modifier = modifier.padding(start = if (padStart) 14.dp else 0.dp, end = if (!padStart) 10.dp else 0.dp),
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Spacer(modifier = Modifier.height(2.dp))
    Text(
      text = value,
      style = MaterialTheme.typography.titleMedium,
      color = MaterialTheme.colorScheme.onSurface,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
    Text(
      text = sub,
      style = MaterialTheme.typography.bodySmall,
      color = LunarTheme.extended.goldAccent,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}

@Composable
private fun HourPillCard(
  hour: AuspiciousHour,
  isCurrentHour: Boolean,
  modifier: Modifier = Modifier,
) {
  val border = when {
    isCurrentHour -> BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
    hour.isAuspicious -> BorderStroke(1.dp, LunarTheme.extended.auspicious.copy(alpha = 0.35f))
    else -> BorderStroke(1.dp, LunarTheme.extended.hairline)
  }
  val bg = when {
    isCurrentHour -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
    hour.isAuspicious -> LunarTheme.extended.auspiciousContainer.copy(alpha = 0.45f)
    else -> MaterialTheme.colorScheme.surfaceContainerLowest
  }

  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(14.dp),
    color = bg,
    border = border,
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
      ) {
        Box(
          modifier = Modifier
            .size(6.dp)
            .clip(CircleShape)
            .background(
              if (hour.isAuspicious) LunarTheme.extended.auspicious
              else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
            ),
        )
        Text(
          text = hour.chiName,
          style = MaterialTheme.typography.labelLarge,
          color = if (isCurrentHour) {
            MaterialTheme.colorScheme.primary
          } else {
            MaterialTheme.colorScheme.onSurface
          },
          maxLines = 1,
        )
      }
      Text(
        text = hour.canChi,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
      )
      Text(
        text = hour.timeRange,
        style = MaterialTheme.typography.labelSmall,
        color = if (hour.isAuspicious) LunarTheme.extended.auspicious else MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
      )
    }
  }
}

@Composable
private fun DirectionBox(
  label: String,
  direction: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(14.dp),
    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
  ) {
    Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Text(
        text = direction,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSecondaryContainer,
      )
    }
  }
}

@Composable
private fun TagPill(
  text: String,
  bg: Color,
  fg: Color,
) {
  Surface(
    shape = RoundedCornerShape(50),
    color = bg,
  ) {
    Text(
      text = text,
      style = MaterialTheme.typography.labelMedium,
      color = fg,
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
    )
  }
}
