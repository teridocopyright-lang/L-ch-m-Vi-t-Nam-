package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddToHomeScreen
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.lunar.DayDetail
import com.example.ui.components.EditorialCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LunarTheme
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.Vt323FontFamily
import com.example.widget.AppThemeMode
import com.example.widget.AppVisualStyle
import com.example.widget.WidgetSettings
import com.example.widget.WidgetThemeStyle

private data class PreviewColors(
  val bgBrush: Brush,
  val border: Color,
  val pill: Color,
  val primary: Color,
  val secondary: Color,
  val accent: Color,
  val good: Color,
  val divider: Color,
  val isMinecraft: Boolean = false,
)

private fun previewColorsFor(style: WidgetThemeStyle): PreviewColors = when (style) {
  WidgetThemeStyle.GIAY_DO -> PreviewColors(
    bgBrush = Brush.verticalGradient(listOf(Color(0xFFFAF6F0), Color(0xFFF6EFE5))),
    border = Color(0xFFE0D4C4),
    pill = Color(0xFFEFE4D6),
    primary = Color(0xFF201A16),
    secondary = Color(0xFF6B5E54),
    accent = Color(0xFFB52626),
    good = Color(0xFF28664A),
    divider = Color(0xFFE0D4C4),
  )
  WidgetThemeStyle.SON_MAI -> PreviewColors(
    bgBrush = Brush.verticalGradient(listOf(Color(0xFF1F1A16), Color(0xFF16120F))),
    border = Color(0xFF3E332A),
    pill = Color(0xFF2F2721),
    primary = Color(0xFFF4EDE2),
    secondary = Color(0xFFBFB1A3),
    accent = Color(0xFFE7C26E),
    good = Color(0xFF72C29B),
    divider = Color(0xFF3B3129),
  )
  WidgetThemeStyle.CHU_SA -> PreviewColors(
    bgBrush = Brush.linearGradient(listOf(Color(0xFFB92A26), Color(0xFF861816))),
    border = Color(0xFFC98A54),
    pill = Color(0x33FFFFFF),
    primary = Color(0xFFFFFDF9),
    secondary = Color(0xFFF2D9D2),
    accent = Color(0xFFF3D289),
    good = Color(0xFFF3D289),
    divider = Color(0x55FFFFFF),
  )
  WidgetThemeStyle.MIEN_BAC -> PreviewColors(
    bgBrush = Brush.verticalGradient(listOf(Color(0xFFF1F7F4), Color(0xFFE4EFEA))),
    border = Color(0xFFA7C8BF),
    pill = Color(0xFFDAEBE5),
    primary = Color(0xFF1A2522),
    secondary = Color(0xFF526661),
    accent = Color(0xFFC44965),
    good = Color(0xFF1E6A5F),
    divider = Color(0xFFB6CEC7),
  )
  WidgetThemeStyle.MIEN_TRUNG -> PreviewColors(
    bgBrush = Brush.linearGradient(listOf(Color(0xFF5E2F82), Color(0xFF36184F))),
    border = Color(0xFFD6A856),
    pill = Color(0x2EFFFFFF),
    primary = Color(0xFFFDF8FF),
    secondary = Color(0xFFDECFEA),
    accent = Color(0xFFF5C45E),
    good = Color(0xFFF5C45E),
    divider = Color(0x66E8C788),
  )
  WidgetThemeStyle.MIEN_NAM -> PreviewColors(
    bgBrush = Brush.verticalGradient(listOf(Color(0xFFFFF9E6), Color(0xFFFBEEC8))),
    border = Color(0xFFE5C15C),
    pill = Color(0xFFF2E2B1),
    primary = Color(0xFF2A2112),
    secondary = Color(0xFF6D6046),
    accent = Color(0xFFB57900),
    good = Color(0xFF1B6D8A),
    divider = Color(0xFFE3C87B),
  )
  WidgetThemeStyle.MINECRAFT -> PreviewColors(
    bgBrush = Brush.verticalGradient(listOf(Color(0xFF342D27), Color(0xFF24201C))),
    border = Color(0xFF191C16),
    pill = Color(0xFF1C211C),
    primary = Color(0xFFF5F7EE),
    secondary = Color(0xFFC2C9BA),
    accent = Color(0xFFF4C84B),
    good = Color(0xFF5AE8E4),
    divider = Color(0xFF6B5A45),
    isMinecraft = true,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WidgetStudioScreen(
  todayDetail: DayDetail,
  settings: WidgetSettings,
  onSelectTheme: (WidgetThemeStyle) -> Unit,
  onToggleHours: (Boolean) -> Unit,
  onToggleSolarTerm: (Boolean) -> Unit,
  onPinWidget: (isWide: Boolean) -> Unit,
  onRefreshAllWidgets: () -> Unit,
  onSelectAppTheme: (AppThemeMode) -> Unit,
  onSelectVisualStyle: (AppVisualStyle) -> Unit,
  modifier: Modifier = Modifier,
) {
  val palette = previewColorsFor(settings.themeStyle)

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
            text = "MÀN HÌNH CHÍNH & GIAO DIỆN",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = "Studio Widget Lịch Âm",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = "Mọi thay đổi được đồng bộ ngay tới widget trên màn hình chính.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      // Live Wallpaper Showcase with 2x2 & 4x2 Widget Previews
      item {
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = if (LunarTheme.extended.isMinecraft) RoundedCornerShape(4.dp) else RoundedCornerShape(26.dp),
          border = BorderStroke(
            width = if (LunarTheme.extended.isMinecraft) 2.dp else 1.dp,
            color = if (LunarTheme.extended.isMinecraft) Color(0xFF191C16) else LunarTheme.extended.hairline,
          ),
          shadowElevation = 2.dp,
        ) {
          Box(modifier = Modifier.fillMaxWidth()) {
            Image(
              painter = painterResource(
                id = if (settings.themeStyle == WidgetThemeStyle.MINECRAFT) {
                  R.drawable.img_hero_minecraft_1797910753768
                } else {
                  R.drawable.img_widget_backdrop_wide_1797910225948
                }
              ),
              contentDescription = stringResource(R.string.cd_widget_backdrop),
              contentScale = ContentScale.Crop,
              modifier = Modifier.matchParentSize(),
            )
            Box(
              modifier = Modifier
                .matchParentSize()
                .background(Color.Black.copy(alpha = 0.08f)),
            )

            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(14.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
            ) {
              // 4x2 Wide Preview
              Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Text(
                  text = "Xem trước 4×2 (Chi tiết)",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier
                    .clip(RoundedCornerShape(if (palette.isMinecraft) 2.dp else 50.dp))
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
                    .padding(horizontal = 10.dp, vertical = 3.dp),
                )
                WideWidgetPreview(
                  detail = todayDetail,
                  palette = palette,
                  showSolarTerm = settings.showSolarTerm,
                  showHours = settings.showAuspiciousHours,
                )
              }

              // 2x2 Compact Preview
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                CompactWidgetPreview(
                  detail = todayDetail,
                  palette = palette,
                  showSolarTerm = settings.showSolarTerm,
                  modifier = Modifier.width(152.dp),
                )
                Column(
                  modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(if (palette.isMinecraft) 2.dp else 16.dp))
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
                    .padding(12.dp),
                  verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Text(
                    text = if (palette.isMinecraft) "Khối lịch 2×2" else "Widget 2×2 gọn nhẹ",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "Vừa vặn như một tờ lịch bloc nhỏ. Tự động đổi ngày lúc nửa đêm.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      }

      // Pin Actions Row
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Button(
            onClick = { onPinWidget(false) },
            modifier = Modifier
              .weight(1f)
              .testTag("pin_day_widget_button"),
            shape = if (LunarTheme.extended.isMinecraft) RoundedCornerShape(2.dp) else RoundedCornerShape(14.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.AddToHomeScreen,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("Ghim 2×2", maxLines = 1)
          }
          Button(
            onClick = { onPinWidget(true) },
            modifier = Modifier
              .weight(1f)
              .testTag("pin_wide_widget_button"),
            shape = if (LunarTheme.extended.isMinecraft) RoundedCornerShape(2.dp) else RoundedCornerShape(14.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.AddToHomeScreen,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("Ghim 4×2", maxLines = 1)
          }
        }
      }

      // Theme Swatch Selector (2x2 Grid for 4 themes including Minecraft!)
      item {
        EditorialCard(modifier = Modifier.fillMaxWidth()) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Palette,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
              )
              Text(
                text = "Giao diện Widget",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              WidgetThemeStyle.entries.chunked(2).forEach { pair ->
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  pair.forEach { style ->
                    WidgetStyleSwatch(
                      style = style,
                      selected = settings.themeStyle == style,
                      onClick = { onSelectTheme(style) },
                      modifier = Modifier.weight(1f),
                    )
                  }
                  if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                  }
                }
              }
            }

            HorizontalDivider(color = LunarTheme.extended.hairline)

            // Display Toggles
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Schedule,
                  contentDescription = null,
                  tint = LunarTheme.extended.goldAccent,
                  modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                  Text(
                    text = "Hiển thị giờ Hoàng Đạo",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "Dòng giờ tốt trên widget 4×2",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
              Switch(
                checked = settings.showAuspiciousHours,
                onCheckedChange = onToggleHours,
                modifier = Modifier.testTag("toggle_widget_hours"),
              )
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f),
              ) {
                Icon(
                  imageVector = Icons.Rounded.WbSunny,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                  Text(
                    text = "Hiển thị Tiết khí & Trực",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "Hiện thêm tiết khí trên cả 2 widget",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
              Switch(
                checked = settings.showSolarTerm,
                onCheckedChange = onToggleSolarTerm,
                modifier = Modifier.testTag("toggle_widget_solar_term"),
              )
            }

            OutlinedButton(
              onClick = onRefreshAllWidgets,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("refresh_widgets_button"),
              shape = if (LunarTheme.extended.isMinecraft) RoundedCornerShape(2.dp) else RoundedCornerShape(14.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text("Làm mới Widget ngay")
            }
          }
        }
      }

      // App Visual Style + Light/Dark Mode
      item {
        EditorialCard(modifier = Modifier.fillMaxWidth()) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Style,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
              )
              Text(
                text = "Phong cách ứng dụng",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
            FlowRow(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              AppVisualStyle.entries.forEach { visualStyle ->
                val selected = settings.appVisualStyle == visualStyle
                Surface(
                  modifier = Modifier
                    .testTag("app_visual_${visualStyle.id}")
                    .clip(RoundedCornerShape(if (LunarTheme.extended.isMinecraft) 2.dp else 50.dp))
                    .clickable { onSelectVisualStyle(visualStyle) },
                  shape = RoundedCornerShape(if (LunarTheme.extended.isMinecraft) 2.dp else 50.dp),
                  color = if (selected) {
                    MaterialTheme.colorScheme.primary
                  } else {
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                  },
                  border = if (!selected) BorderStroke(1.dp, LunarTheme.extended.hairline) else null,
                ) {
                  Text(
                    text = visualStyle.label,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (selected) {
                      MaterialTheme.colorScheme.onPrimary
                    } else {
                      MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    maxLines = 1,
                  )
                }
              }
            }

            HorizontalDivider(color = LunarTheme.extended.hairline)

            Text(
              text = "Chế độ sáng / tối",
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
              AppThemeMode.entries.forEachIndexed { index, mode ->
                SegmentedButton(
                  selected = settings.appThemeMode == mode,
                  onClick = { onSelectAppTheme(mode) },
                  shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = AppThemeMode.entries.size,
                  ),
                ) {
                  Text(mode.label, maxLines = 1)
                }
              }
            }
          }
        }
      }

      // Manual Guide Card
      item {
        SectionHeader(title = "Hướng dẫn thêm thủ công")
        Spacer(modifier = Modifier.height(8.dp))
        EditorialCard(modifier = Modifier.fillMaxWidth()) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            GuideStep("1", "Nhấn giữ vào vùng trống trên màn hình chính điện thoại.")
            GuideStep("2", "Chọn mục Widget (Tiện ích) trong menu hiện ra.")
            GuideStep("3", "Tìm \"Lịch Âm\", sau đó kéo Widget 2×2 hoặc 4×2 ra màn hình chính.")
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(top = 4.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = LunarTheme.extended.goldAccent,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Chạm trực tiếp vào widget để mở chi tiết ngày hôm nay.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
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
private fun WidgetStyleSwatch(
  style: WidgetThemeStyle,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val isMcSwatch = style == WidgetThemeStyle.MINECRAFT
  val swatchColor = when (style) {
    WidgetThemeStyle.GIAY_DO -> Color(0xFFFAF6F0)
    WidgetThemeStyle.SON_MAI -> Color(0xFF1C1714)
    WidgetThemeStyle.CHU_SA -> Color(0xFFB52626)
    WidgetThemeStyle.MIEN_BAC -> Color(0xFF1E6A5F)
    WidgetThemeStyle.MIEN_TRUNG -> Color(0xFF5E2F82)
    WidgetThemeStyle.MIEN_NAM -> Color(0xFFF6C84C)
    WidgetThemeStyle.MINECRAFT -> Color(0xFF7D5434)
  }
  val dotColor = when (style) {
    WidgetThemeStyle.GIAY_DO -> Color(0xFFB52626)
    WidgetThemeStyle.SON_MAI -> Color(0xFFE7C26E)
    WidgetThemeStyle.CHU_SA -> Color(0xFFF3D289)
    WidgetThemeStyle.MIEN_BAC -> Color(0xFFF18BA1)
    WidgetThemeStyle.MIEN_TRUNG -> Color(0xFFF3BA51)
    WidgetThemeStyle.MIEN_NAM -> Color(0xFF1B6D8A)
    WidgetThemeStyle.MINECRAFT -> Color(0xFF5AE8E4)
  }

  Surface(
    modifier = modifier
      .testTag("widget_theme_${style.id}")
      .clip(RoundedCornerShape(if (isMcSwatch || LunarTheme.extended.isMinecraft) 4.dp else 16.dp))
      .clickable(onClick = onClick),
    shape = RoundedCornerShape(if (isMcSwatch || LunarTheme.extended.isMinecraft) 4.dp else 16.dp),
    color = if (selected) {
      MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
    } else {
      MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
    },
    border = BorderStroke(
      width = if (selected) 2.dp else 1.dp,
      color = if (selected) MaterialTheme.colorScheme.primary else LunarTheme.extended.hairline,
    ),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      if (isMcSwatch) {
        // Mini Minecraft grass block icon!
        Box(
          modifier = Modifier
            .size(34.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(swatchColor),
        ) {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(10.dp)
              .background(Color(0xFF5B9E38))
              .align(Alignment.TopCenter),
          )
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(3.dp)
              .background(Color(0xFF82C655))
              .align(Alignment.TopCenter),
          )
          if (selected) {
            Icon(
              imageVector = Icons.Rounded.CheckCircle,
              contentDescription = null,
              tint = Color(0xFFFFE57F),
              modifier = Modifier
                .size(16.dp)
                .align(Alignment.BottomEnd)
                .padding(2.dp),
            )
          } else {
            Box(
              modifier = Modifier
                .size(8.dp)
                .padding(2.dp)
                .background(dotColor)
                .align(Alignment.BottomEnd),
            )
          }
        }
      } else {
        Box(
          modifier = Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(swatchColor),
          contentAlignment = Alignment.Center,
        ) {
          if (selected) {
            Icon(
              imageVector = Icons.Rounded.CheckCircle,
              contentDescription = null,
              tint = dotColor,
              modifier = Modifier.size(18.dp),
            )
          } else {
            Box(
              modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(dotColor),
            )
          }
        }
      }

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = style.label,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
        )
        Text(
          text = style.subtitle,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
        )
      }
    }
  }
}

@Composable
private fun CompactWidgetPreview(
  detail: DayDetail,
  palette: PreviewColors,
  showSolarTerm: Boolean,
  modifier: Modifier = Modifier,
) {
  val isMc = palette.isMinecraft
  val corner = if (isMc) 2.dp else 22.dp
  val numFont = if (isMc) Vt323FontFamily else PlayfairDisplayFontFamily

  Box(
    modifier = modifier
      .clip(RoundedCornerShape(corner))
      .background(palette.bgBrush)
      .height(152.dp),
  ) {
    if (isMc) {
      Column(modifier = Modifier.fillMaxWidth().align(Alignment.TopCenter)) {
        Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(Color(0xFF82C655)))
        Box(modifier = Modifier.fillMaxWidth().height(7.dp).background(Color(0xFF5B9E38)))
      }
    }

    Surface(
      modifier = Modifier.fillMaxSize(),
      shape = RoundedCornerShape(corner),
      color = Color.Transparent,
      border = BorderStroke(if (isMc) 2.dp else 1.dp, palette.border),
    ) {
      Column(
        modifier = Modifier
          .fillMaxSize()
          .padding(start = 13.dp, end = 13.dp, bottom = 11.dp, top = if (isMc) 15.dp else 11.dp),
        verticalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "THÁNG ${detail.solar.month} · ${detail.solar.year}",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = palette.accent,
            maxLines = 1,
          )
          Box(
            modifier = Modifier
              .size(7.dp)
              .clip(if (isMc) RectangleShape else CircleShape)
              .background(
                if (detail.isHoangDaoDay) palette.good
                else if (isMc) Color(0xFFE24E42)
                else palette.secondary
              ),
          )
        }

        Column {
          Text(
            text = "%02d".format(detail.solar.day),
            fontFamily = numFont,
            fontWeight = if (isMc) FontWeight.Normal else FontWeight.Bold,
            fontSize = if (isMc) 52.sp else 40.sp,
            lineHeight = if (isMc) 46.sp else 42.sp,
            color = palette.primary,
          )
          Text(
            text = detail.solar.dayOfWeekVietnamese,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = palette.secondary,
          )
        }

        Column(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(if (isMc) 0.dp else 10.dp))
            .background(palette.pill)
            .padding(horizontal = 8.dp, vertical = 5.dp),
        ) {
          Text(
            text = "${detail.lunar.dayMonthLabel} ÂL",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = palette.accent,
            maxLines = 1,
          )
          Text(
            text = if (showSolarTerm) "${detail.dayCanChi} · ${detail.solarTerm}" else "Ngày ${detail.dayCanChi}",
            fontSize = 9.5.sp,
            color = palette.secondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }
  }
}

@Composable
private fun WideWidgetPreview(
  detail: DayDetail,
  palette: PreviewColors,
  showSolarTerm: Boolean,
  showHours: Boolean,
) {
  val isMc = palette.isMinecraft
  val corner = if (isMc) 2.dp else 22.dp
  val numFont = if (isMc) Vt323FontFamily else PlayfairDisplayFontFamily

  Box(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(corner))
      .background(palette.bgBrush),
  ) {
    if (isMc) {
      Column(modifier = Modifier.fillMaxWidth().align(Alignment.TopCenter)) {
        Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(Color(0xFF82C655)))
        Box(modifier = Modifier.fillMaxWidth().height(7.dp).background(Color(0xFF5B9E38)))
      }
    }

    Surface(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(corner),
      color = Color.Transparent,
      border = BorderStroke(if (isMc) 2.dp else 1.dp, palette.border),
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 16.dp, end = 16.dp, bottom = 14.dp, top = if (isMc) 19.dp else 14.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(
          modifier = Modifier.width(84.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Text(
            text = "THÁNG ${detail.solar.month}",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = palette.accent,
          )
          Text(
            text = "%02d".format(detail.solar.day),
            fontFamily = numFont,
            fontWeight = if (isMc) FontWeight.Normal else FontWeight.Bold,
            fontSize = if (isMc) 56.sp else 44.sp,
            lineHeight = if (isMc) 48.sp else 46.sp,
            color = palette.primary,
          )
          Text(
            text = detail.solar.dayOfWeekVietnamese,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = palette.secondary,
          )
        }

        Box(
          modifier = Modifier
            .padding(horizontal = 12.dp)
            .width(if (isMc) 2.dp else 1.dp)
            .height(92.dp)
            .background(palette.divider),
        )

        Column(
          modifier = Modifier.weight(1f),
          verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(6.dp)
                .clip(if (isMc) RectangleShape else CircleShape)
                .background(
                  if (detail.isHoangDaoDay) palette.good
                  else if (isMc) Color(0xFFE24E42)
                  else palette.secondary
                ),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "${if (detail.isHoangDaoDay) "Hoàng Đạo" else "Hắc Đạo"} · ${detail.dayStarName}",
              fontSize = 10.5.sp,
              fontWeight = FontWeight.SemiBold,
              color = if (detail.isHoangDaoDay) palette.good else palette.secondary,
              maxLines = 1,
            )
          }

          Text(
            text = "${detail.lunar.day} Tháng ${detail.lunar.month}${if (detail.lunar.isLeap) " nhuận" else ""} ÂL",
            fontFamily = numFont,
            fontWeight = if (isMc) FontWeight.Normal else FontWeight.Bold,
            fontSize = if (isMc) 22.sp else 16.sp,
            color = palette.accent,
            maxLines = 1,
          )

          Text(
            text = "${detail.dayCanChi} · Năm ${detail.yearCanChi}",
            fontSize = 11.5.sp,
            color = palette.primary,
            maxLines = 1,
          )

          if (showSolarTerm) {
            Text(
              text = "Tiết khí: ${detail.solarTerm} · Trực ${detail.guidance.trucName}",
              fontSize = 10.5.sp,
              color = palette.secondary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }

          if (showHours) {
            Box(
              modifier = Modifier
                .padding(top = 4.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(if (isMc) 0.dp else 8.dp))
                .background(palette.pill)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            ) {
              Text(
                text = "Giờ tốt: ${detail.auspiciousHoursCompact}",
                fontSize = 9.5.sp,
                fontWeight = FontWeight.Bold,
                color = palette.accent,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun GuideStep(number: String, text: String) {
  val isMc = LunarTheme.extended.isMinecraft
  Row(verticalAlignment = Alignment.Top) {
    Surface(
      shape = if (isMc) RoundedCornerShape(2.dp) else CircleShape,
      color = MaterialTheme.colorScheme.primaryContainer,
      modifier = Modifier.size(24.dp),
    ) {
      Box(contentAlignment = Alignment.Center) {
        Text(
          text = number,
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
      }
    }
    Spacer(modifier = Modifier.width(10.dp))
    Text(
      text = text,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurface,
      modifier = Modifier.weight(1f),
    )
  }
}
