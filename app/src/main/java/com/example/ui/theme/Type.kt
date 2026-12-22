package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val PlayfairDisplayFontFamily = FontFamily(
  Font(R.font.playfair_display, FontWeight.Normal),
  Font(R.font.playfair_display, FontWeight.Medium),
  Font(R.font.playfair_display, FontWeight.SemiBold),
  Font(R.font.playfair_display, FontWeight.Bold),
)

val BeVietnamProFontFamily = FontFamily(
  Font(R.font.be_vietnam_pro, FontWeight.Normal),
  Font(R.font.be_vietnam_pro, FontWeight.Medium),
  Font(R.font.be_vietnam_pro, FontWeight.SemiBold),
  Font(R.font.be_vietnam_pro, FontWeight.Bold),
)

val Vt323FontFamily = FontFamily(
  Font(R.font.vt323, FontWeight.Normal),
)

val AppTypography = Typography(
  displayLarge = TextStyle(
    fontFamily = PlayfairDisplayFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 84.sp,
    lineHeight = 88.sp,
    letterSpacing = (-2.0).sp,
  ),
  displayMedium = TextStyle(
    fontFamily = PlayfairDisplayFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 44.sp,
    lineHeight = 48.sp,
    letterSpacing = (-0.5).sp,
  ),
  displaySmall = TextStyle(
    fontFamily = PlayfairDisplayFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 32.sp,
    lineHeight = 38.sp,
  ),
  headlineMedium = TextStyle(
    fontFamily = PlayfairDisplayFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 24.sp,
    lineHeight = 30.sp,
  ),
  headlineSmall = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 20.sp,
    lineHeight = 26.sp,
  ),
  titleLarge = TextStyle(
    fontFamily = PlayfairDisplayFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 20.sp,
    lineHeight = 26.sp,
  ),
  titleMedium = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 16.sp,
    lineHeight = 22.sp,
    letterSpacing = 0.1.sp,
  ),
  titleSmall = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Medium,
    fontSize = 14.sp,
    lineHeight = 20.sp,
    letterSpacing = 0.1.sp,
  ),
  bodyLarge = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 15.sp,
    lineHeight = 22.sp,
  ),
  bodyMedium = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 13.sp,
    lineHeight = 19.sp,
  ),
  bodySmall = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 12.sp,
    lineHeight = 16.sp,
  ),
  labelLarge = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 13.sp,
    lineHeight = 18.sp,
    letterSpacing = 0.2.sp,
  ),
  labelMedium = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Medium,
    fontSize = 12.sp,
    lineHeight = 16.sp,
    letterSpacing = 0.3.sp,
  ),
  labelSmall = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Medium,
    fontSize = 10.sp,
    lineHeight = 14.sp,
    letterSpacing = 0.4.sp,
  ),
)

// Chunky pixel display numbers/headings paired with Be Vietnam Pro for crisp Vietnamese diacritics
val MinecraftTypography = Typography(
  displayLarge = TextStyle(
    fontFamily = Vt323FontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 104.sp,
    lineHeight = 90.sp,
    letterSpacing = 2.sp,
  ),
  displayMedium = TextStyle(
    fontFamily = Vt323FontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 58.sp,
    lineHeight = 52.sp,
    letterSpacing = 1.sp,
  ),
  displaySmall = TextStyle(
    fontFamily = Vt323FontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 40.sp,
    lineHeight = 40.sp,
    letterSpacing = 1.sp,
  ),
  headlineMedium = TextStyle(
    fontFamily = Vt323FontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 32.sp,
    lineHeight = 32.sp,
    letterSpacing = 0.8.sp,
  ),
  headlineSmall = TextStyle(
    fontFamily = Vt323FontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 26.sp,
    lineHeight = 28.sp,
    letterSpacing = 0.5.sp,
  ),
  titleLarge = TextStyle(
    fontFamily = Vt323FontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 26.sp,
    lineHeight = 28.sp,
    letterSpacing = 0.6.sp,
  ),
  titleMedium = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 15.sp,
    lineHeight = 21.sp,
  ),
  titleSmall = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 14.sp,
    lineHeight = 19.sp,
  ),
  bodyLarge = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 14.sp,
    lineHeight = 21.sp,
  ),
  bodyMedium = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 13.sp,
    lineHeight = 18.sp,
  ),
  bodySmall = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 12.sp,
    lineHeight = 16.sp,
  ),
  labelLarge = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 12.sp,
    lineHeight = 17.sp,
    letterSpacing = 0.4.sp,
  ),
  labelMedium = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 11.sp,
    lineHeight = 15.sp,
    letterSpacing = 0.3.sp,
  ),
  labelSmall = TextStyle(
    fontFamily = BeVietnamProFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 10.sp,
    lineHeight = 13.sp,
    letterSpacing = 0.4.sp,
  ),
)
