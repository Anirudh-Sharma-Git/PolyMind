package com.polymind.learner.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val PolyMindSerif = FontFamily.Serif
private val PolyMindSans = FontFamily.SansSerif

val Typography = Typography(

    // Large page headings
    displaySmall = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 38.sp
    ),

    // Screen titles
    headlineMedium = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp
    ),

    headlineSmall = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 23.sp,
        lineHeight = 29.sp
    ),

    // Card headings
    titleLarge = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 25.sp
    ),

    titleMedium = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 21.sp
    ),

    titleSmall = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 19.sp
    ),

    bodyLarge = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSans,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),

    bodyMedium = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSans,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp
    ),

    bodySmall = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSans,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp
    ),

    labelLarge = androidx.compose.ui.text.TextStyle(
        fontFamily = PolyMindSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
)