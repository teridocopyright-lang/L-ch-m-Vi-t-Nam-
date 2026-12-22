package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.widget.AppVisualStyle

@Immutable
data class LunarExtendedColors(
  val auspicious: Color,
  val auspiciousContainer: Color,
  val inauspicious: Color,
  val inauspiciousContainer: Color,
  val goldAccent: Color,
  val goldContainer: Color,
  val hairline: Color,
  val isDark: Boolean,
  val visualStyle: AppVisualStyle = AppVisualStyle.CLASSIC,
  val isMinecraft: Boolean = false,
  val bevelHighlight: Color = Color.Transparent,
  val bevelShadow: Color = Color.Transparent,
)

val LocalLunarColors = staticCompositionLocalOf {
  LunarExtendedColors(
    auspicious = JadeTertiary,
    auspiciousContainer = JadeContainer,
    inauspicious = DangerDarkRed,
    inauspiciousContainer = ParchmentVariant,
    goldAccent = AntiqueGold,
    goldContainer = AntiqueGoldContainer,
    hairline = ParchmentHairline,
    isDark = false,
    visualStyle = AppVisualStyle.CLASSIC,
    isMinecraft = false,
  )
}

private val LightColorScheme = lightColorScheme(
  primary = VermilionPrimary,
  onPrimary = VermilionOnPrimary,
  primaryContainer = VermilionContainer,
  onPrimaryContainer = VermilionOnContainer,
  secondary = AntiqueGold,
  onSecondary = AntiqueGoldOn,
  secondaryContainer = AntiqueGoldContainer,
  onSecondaryContainer = AntiqueGoldOnContainer,
  tertiary = JadeTertiary,
  onTertiary = JadeOnTertiary,
  tertiaryContainer = JadeContainer,
  onTertiaryContainer = JadeOnContainer,
  background = ParchmentBg,
  onBackground = DeepInk,
  surface = ParchmentSurface,
  onSurface = DeepInk,
  surfaceVariant = ParchmentVariant,
  onSurfaceVariant = MutedSepia,
  surfaceContainerLowest = ParchmentCard,
  surfaceContainerLow = Color(0xFFF7F2EB),
  surfaceContainer = ParchmentVariant,
  surfaceContainerHigh = ParchmentContainerHigh,
  surfaceContainerHighest = Color(0xFFE2D6C7),
  outline = ParchmentOutline,
  outlineVariant = ParchmentHairline,
)

private val DarkColorScheme = darkColorScheme(
  primary = DarkVermilion,
  onPrimary = DarkVermilionOn,
  primaryContainer = DarkVermilionContainer,
  onPrimaryContainer = DarkVermilionOnContainer,
  secondary = DarkGold,
  onSecondary = DarkGoldOn,
  secondaryContainer = DarkGoldContainer,
  onSecondaryContainer = DarkGoldOnContainer,
  tertiary = DarkJade,
  onTertiary = DarkJadeOn,
  tertiaryContainer = DarkJadeContainer,
  onTertiaryContainer = DarkJadeOnContainer,
  background = NightLacquerBg,
  onBackground = WarmIvory,
  surface = NightLacquerBg,
  onSurface = WarmIvory,
  surfaceVariant = NightLacquerVariant,
  onSurfaceVariant = WarmMuted,
  surfaceContainerLowest = NightLacquerCard,
  surfaceContainerLow = Color(0xFF1D1814),
  surfaceContainer = NightLacquerVariant,
  surfaceContainerHigh = NightLacquerHigh,
  surfaceContainerHighest = Color(0xFF42372F),
  outline = NightOutline,
  outlineVariant = NightHairline,
)

private val BacLightColorScheme = lightColorScheme(
  primary = BacPrimary,
  onPrimary = Color.White,
  primaryContainer = BacPrimaryContainer,
  onPrimaryContainer = BacOnPrimaryContainer,
  secondary = BacPeach,
  onSecondary = Color.White,
  secondaryContainer = BacPeachContainer,
  onSecondaryContainer = BacPeachOnContainer,
  tertiary = BacGold,
  onTertiary = Color.White,
  tertiaryContainer = Color(0xFFF5ECD4),
  onTertiaryContainer = Color(0xFF3E2D0A),
  background = BacBgLight,
  onBackground = BacInkLight,
  surface = BacBgLight,
  onSurface = BacInkLight,
  surfaceVariant = BacVariantLight,
  onSurfaceVariant = BacMutedLight,
  surfaceContainerLowest = BacCardLight,
  surfaceContainerLow = Color(0xFFF0F5F2),
  surfaceContainer = BacVariantLight,
  surfaceContainerHigh = Color(0xFFDFE9E4),
  surfaceContainerHighest = Color(0xFFD2E0DA),
  outline = Color(0xFFB3C7BF),
  outlineVariant = BacHairlineLight,
)

private val BacDarkColorScheme = darkColorScheme(
  primary = BacDarkPrimary,
  onPrimary = Color(0xFF06322B),
  primaryContainer = BacDarkPrimaryContainer,
  onPrimaryContainer = Color(0xFFC2F2E8),
  secondary = BacDarkPeach,
  onSecondary = Color(0xFF4D1022),
  secondaryContainer = BacDarkPeachContainer,
  onSecondaryContainer = Color(0xFFFFDAE2),
  tertiary = BacDarkGold,
  onTertiary = Color(0xFF3F2E05),
  tertiaryContainer = Color(0xFF543F12),
  onTertiaryContainer = Color(0xFFFBE7B8),
  background = BacBgDark,
  onBackground = BacInkDark,
  surface = BacBgDark,
  onSurface = BacInkDark,
  surfaceVariant = BacVariantDark,
  onSurfaceVariant = BacMutedDark,
  surfaceContainerLowest = BacCardDark,
  surfaceContainerLow = Color(0xFF151F1C),
  surfaceContainer = BacVariantDark,
  surfaceContainerHigh = Color(0xFF2B3D38),
  surfaceContainerHighest = Color(0xFF354A44),
  outline = Color(0xFF435B55),
  outlineVariant = BacHairlineDark,
)

private val TrungLightColorScheme = lightColorScheme(
  primary = TrungPrimary,
  onPrimary = Color.White,
  primaryContainer = TrungPrimaryContainer,
  onPrimaryContainer = TrungOnPrimaryContainer,
  secondary = TrungAmber,
  onSecondary = Color.White,
  secondaryContainer = TrungAmberContainer,
  onSecondaryContainer = TrungAmberOnContainer,
  tertiary = TrungLotus,
  onTertiary = Color.White,
  tertiaryContainer = Color(0xFFF7DBE2),
  onTertiaryContainer = Color(0xFF4D1121),
  background = TrungBgLight,
  onBackground = TrungInkLight,
  surface = TrungBgLight,
  onSurface = TrungInkLight,
  surfaceVariant = TrungVariantLight,
  onSurfaceVariant = TrungMutedLight,
  surfaceContainerLowest = TrungCardLight,
  surfaceContainerLow = Color(0xFFF6F0F5),
  surfaceContainer = TrungVariantLight,
  surfaceContainerHigh = Color(0xFFE8DCEB),
  surfaceContainerHighest = Color(0xFFDCCDE2),
  outline = Color(0xFFC9B7D1),
  outlineVariant = TrungHairlineLight,
)

private val TrungDarkColorScheme = darkColorScheme(
  primary = TrungDarkPrimary,
  onPrimary = Color(0xFF340C52),
  primaryContainer = TrungDarkPrimaryContainer,
  onPrimaryContainer = Color(0xFFF1E2FC),
  secondary = TrungDarkAmber,
  onSecondary = Color(0xFF402600),
  secondaryContainer = TrungDarkAmberContainer,
  onSecondaryContainer = Color(0xFFFFE6B8),
  tertiary = TrungDarkLotus,
  onTertiary = Color(0xFF4E1022),
  tertiaryContainer = Color(0xFF632135),
  onTertiaryContainer = Color(0xFFFFD8E2),
  background = TrungBgDark,
  onBackground = TrungInkDark,
  surface = TrungBgDark,
  onSurface = TrungInkDark,
  surfaceVariant = TrungVariantDark,
  onSurfaceVariant = TrungMutedDark,
  surfaceContainerLowest = TrungCardDark,
  surfaceContainerLow = Color(0xFF1D1624),
  surfaceContainer = TrungVariantDark,
  surfaceContainerHigh = Color(0xFF382C45),
  surfaceContainerHighest = Color(0xFF443652),
  outline = Color(0xFF564666),
  outlineVariant = TrungHairlineDark,
)

private val NamLightColorScheme = lightColorScheme(
  primary = NamPrimary,
  onPrimary = Color.White,
  primaryContainer = NamPrimaryContainer,
  onPrimaryContainer = NamOnPrimaryContainer,
  secondary = NamRiver,
  onSecondary = Color.White,
  secondaryContainer = NamRiverContainer,
  onSecondaryContainer = NamRiverOnContainer,
  tertiary = NamTerracotta,
  onTertiary = Color.White,
  tertiaryContainer = Color(0xFFF9DDD3),
  onTertiaryContainer = Color(0xFF4D190A),
  background = NamBgLight,
  onBackground = NamInkLight,
  surface = NamBgLight,
  onSurface = NamInkLight,
  surfaceVariant = NamVariantLight,
  onSurfaceVariant = NamMutedLight,
  surfaceContainerLowest = NamCardLight,
  surfaceContainerLow = Color(0xFFF9F4E5),
  surfaceContainer = NamVariantLight,
  surfaceContainerHigh = Color(0xFFEDE4C9),
  surfaceContainerHighest = Color(0xFFE3D7B6),
  outline = Color(0xFFCEC19D),
  outlineVariant = NamHairlineLight,
)

private val NamDarkColorScheme = darkColorScheme(
  primary = NamDarkPrimary,
  onPrimary = Color(0xFF3B2800),
  primaryContainer = NamDarkPrimaryContainer,
  onPrimaryContainer = Color(0xFFFFEAAD),
  secondary = NamDarkRiver,
  onSecondary = Color(0xFF003545),
  secondaryContainer = NamDarkRiverContainer,
  onSecondaryContainer = Color(0xFFC8F0FA),
  tertiary = NamDarkTerracotta,
  onTertiary = Color(0xFF4B1606),
  tertiaryContainer = Color(0xFF622614),
  onTertiaryContainer = Color(0xFFFFDCD2),
  background = NamBgDark,
  onBackground = NamInkDark,
  surface = NamBgDark,
  onSurface = NamInkDark,
  surfaceVariant = NamVariantDark,
  onSurfaceVariant = NamMutedDark,
  surfaceContainerLowest = NamCardDark,
  surfaceContainerLow = Color(0xFF1F1A12),
  surfaceContainer = NamVariantDark,
  surfaceContainerHigh = Color(0xFF3D3222),
  surfaceContainerHighest = Color(0xFF4A3D29),
  outline = Color(0xFF5C4E37),
  outlineVariant = NamHairlineDark,
)

private val McLightColorScheme = lightColorScheme(
  primary = McGrassGreen,
  onPrimary = Color.White,
  primaryContainer = McGrassContainer,
  onPrimaryContainer = McGrassOnContainer,
  secondary = McGoldIngot,
  onSecondary = Color.White,
  secondaryContainer = McGoldContainer,
  onSecondaryContainer = McGoldOnContainer,
  tertiary = McDiamond,
  onTertiary = Color.White,
  tertiaryContainer = McDiamondContainer,
  onTertiaryContainer = McDiamondOnContainer,
  background = McStoneLightBg,
  onBackground = McInkDark,
  surface = McStoneLightBg,
  onSurface = McInkDark,
  surfaceVariant = McStoneLightVariant,
  onSurfaceVariant = McMutedDark,
  surfaceContainerLowest = McStoneLightCard,
  surfaceContainerLow = Color(0xFFEBEEE6),
  surfaceContainer = McStoneLightVariant,
  surfaceContainerHigh = McStoneLightHigh,
  surfaceContainerHighest = Color(0xFFB5BCAC),
  outline = McPixelBorderLight,
  outlineVariant = Color(0xFF9EA595),
)

private val McDarkColorScheme = darkColorScheme(
  primary = McDarkEmerald,
  onPrimary = McDarkEmeraldOn,
  primaryContainer = McDarkEmeraldContainer,
  onPrimaryContainer = McDarkEmeraldOnContainer,
  secondary = McDarkGold,
  onSecondary = McDarkGoldOn,
  secondaryContainer = McDarkGoldContainer,
  onSecondaryContainer = McDarkGoldOnContainer,
  tertiary = McDarkDiamond,
  onTertiary = McDarkDiamondOn,
  tertiaryContainer = McDarkDiamondContainer,
  onTertiaryContainer = McDarkDiamondOnContainer,
  background = McDeepslateBg,
  onBackground = McIvory,
  surface = McDeepslateBg,
  onSurface = McIvory,
  surfaceVariant = McDeepslateVariant,
  onSurfaceVariant = McMutedLight,
  surfaceContainerLowest = McDeepslateCard,
  surfaceContainerLow = Color(0xFF20252C),
  surfaceContainer = McDeepslateVariant,
  surfaceContainerHigh = McDeepslateHigh,
  surfaceContainerHighest = Color(0xFF474F5E),
  outline = McPixelBorderDark,
  outlineVariant = Color(0xFF3E4754),
)

val AppShapes = Shapes(
  small = RoundedCornerShape(10.dp),
  medium = RoundedCornerShape(16.dp),
  large = RoundedCornerShape(24.dp),
  extraLarge = RoundedCornerShape(28.dp),
)

val MinecraftShapes = Shapes(
  small = RoundedCornerShape(2.dp),
  medium = RoundedCornerShape(2.dp),
  large = RoundedCornerShape(4.dp),
  extraLarge = RoundedCornerShape(4.dp),
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  visualStyle: AppVisualStyle = AppVisualStyle.CLASSIC,
  content: @Composable () -> Unit,
) {
  val isMinecraft = visualStyle == AppVisualStyle.MINECRAFT

  val colorScheme = when (visualStyle) {
    AppVisualStyle.CLASSIC -> if (darkTheme) DarkColorScheme else LightColorScheme
    AppVisualStyle.MIEN_BAC -> if (darkTheme) BacDarkColorScheme else BacLightColorScheme
    AppVisualStyle.MIEN_TRUNG -> if (darkTheme) TrungDarkColorScheme else TrungLightColorScheme
    AppVisualStyle.MIEN_NAM -> if (darkTheme) NamDarkColorScheme else NamLightColorScheme
    AppVisualStyle.MINECRAFT -> if (darkTheme) McDarkColorScheme else McLightColorScheme
  }

  val extendedColors = when (visualStyle) {
    AppVisualStyle.MINECRAFT -> if (darkTheme) {
      LunarExtendedColors(
        auspicious = McDarkDiamond,
        auspiciousContainer = McDarkDiamondContainer,
        inauspicious = Color(0xFFF07B73),
        inauspiciousContainer = Color(0xFF3C2626),
        goldAccent = McDarkGold,
        goldContainer = McDarkGoldContainer,
        hairline = McPixelBorderDark,
        isDark = true,
        visualStyle = visualStyle,
        isMinecraft = true,
        bevelHighlight = Color(0xFF566275),
        bevelShadow = Color(0xFF101318),
      )
    } else {
      LunarExtendedColors(
        auspicious = McDiamond,
        auspiciousContainer = McDiamondContainer,
        inauspicious = Color(0xFFB8342A),
        inauspiciousContainer = Color(0xFFF4D9D5),
        goldAccent = McGoldIngot,
        goldContainer = McGoldContainer,
        hairline = Color(0xFF8C9283),
        isDark = false,
        visualStyle = visualStyle,
        isMinecraft = true,
        bevelHighlight = Color(0xFFFFFFFF),
        bevelShadow = Color(0xFF6B7064),
      )
    }
    AppVisualStyle.MIEN_BAC -> if (darkTheme) {
      LunarExtendedColors(
        auspicious = BacDarkPrimary,
        auspiciousContainer = BacDarkPrimaryContainer,
        inauspicious = Color(0xFFE09AA8),
        inauspiciousContainer = BacVariantDark,
        goldAccent = BacDarkGold,
        goldContainer = Color(0xFF473714),
        hairline = BacHairlineDark,
        isDark = true,
        visualStyle = visualStyle,
      )
    } else {
      LunarExtendedColors(
        auspicious = BacPrimary,
        auspiciousContainer = BacPrimaryContainer,
        inauspicious = Color(0xFF8A3E52),
        inauspiciousContainer = BacVariantLight,
        goldAccent = BacGold,
        goldContainer = Color(0xFFF5ECD4),
        hairline = BacHairlineLight,
        isDark = false,
        visualStyle = visualStyle,
      )
    }
    AppVisualStyle.MIEN_TRUNG -> if (darkTheme) {
      LunarExtendedColors(
        auspicious = TrungDarkAmber,
        auspiciousContainer = TrungDarkAmberContainer,
        inauspicious = TrungDarkLotus,
        inauspiciousContainer = TrungVariantDark,
        goldAccent = TrungDarkAmber,
        goldContainer = TrungDarkAmberContainer,
        hairline = TrungHairlineDark,
        isDark = true,
        visualStyle = visualStyle,
      )
    } else {
      LunarExtendedColors(
        auspicious = Color(0xFF2B6B58),
        auspiciousContainer = Color(0xFFD9EDE6),
        inauspicious = TrungLotus,
        inauspiciousContainer = TrungVariantLight,
        goldAccent = TrungAmber,
        goldContainer = TrungAmberContainer,
        hairline = TrungHairlineLight,
        isDark = false,
        visualStyle = visualStyle,
      )
    }
    AppVisualStyle.MIEN_NAM -> if (darkTheme) {
      LunarExtendedColors(
        auspicious = NamDarkRiver,
        auspiciousContainer = NamDarkRiverContainer,
        inauspicious = NamDarkTerracotta,
        inauspiciousContainer = NamVariantDark,
        goldAccent = NamDarkPrimary,
        goldContainer = NamDarkPrimaryContainer,
        hairline = NamHairlineDark,
        isDark = true,
        visualStyle = visualStyle,
      )
    } else {
      LunarExtendedColors(
        auspicious = NamRiver,
        auspiciousContainer = NamRiverContainer,
        inauspicious = NamTerracotta,
        inauspiciousContainer = NamVariantLight,
        goldAccent = NamPrimary,
        goldContainer = NamPrimaryContainer,
        hairline = NamHairlineLight,
        isDark = false,
        visualStyle = visualStyle,
      )
    }
    AppVisualStyle.CLASSIC -> if (darkTheme) {
      LunarExtendedColors(
        auspicious = DarkJade,
        auspiciousContainer = DarkJadeContainer,
        inauspicious = Color(0xFFD98E8E),
        inauspiciousContainer = NightLacquerVariant,
        goldAccent = DarkGold,
        goldContainer = DarkGoldContainer,
        hairline = NightHairline,
        isDark = true,
        visualStyle = visualStyle,
      )
    } else {
      LunarExtendedColors(
        auspicious = JadeTertiary,
        auspiciousContainer = JadeContainer,
        inauspicious = DangerDarkRed,
        inauspiciousContainer = ParchmentVariant,
        goldAccent = AntiqueGold,
        goldContainer = AntiqueGoldContainer,
        hairline = ParchmentHairline,
        isDark = false,
        visualStyle = visualStyle,
      )
    }
  }

  CompositionLocalProvider(LocalLunarColors provides extendedColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = if (isMinecraft) MinecraftTypography else AppTypography,
      shapes = if (isMinecraft) MinecraftShapes else AppShapes,
      content = content,
    )
  }
}

object LunarTheme {
  val extended: LunarExtendedColors
    @Composable get() = LocalLunarColors.current
}
