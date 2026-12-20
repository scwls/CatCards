package com.example.myapplication.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private fun heading(size: Int) = TextStyle(
    fontSize = size.sp,
    lineHeight = (size + 6).sp,
    fontWeight = FontWeight.ExtraBold,
    letterSpacing = (-0.5).sp
)

val Typography = Typography(
    headlineLarge = heading(30),
    headlineMedium = heading(25),
    headlineSmall = heading(21),
    titleLarge = heading(19),
    titleMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 16.sp, lineHeight = 22.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 14.sp, lineHeight = 20.sp),
    bodyLarge = TextStyle(fontFamily = FontFamily.Default, fontSize = 16.sp, lineHeight = 24.sp)
)
