package com.jcoding.kwatch.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.jcoding.kwatch.R

// Define the Rubik font family
val Rubik = FontFamily(
    Font(R.font.rubik_light, FontWeight.Light),
    Font(R.font.rubik_black, FontWeight.Black),
    Font(R.font.rubik_bold, FontWeight.Bold),
    Font(R.font.rubik_regular),
    Font(R.font.rubik_medium, FontWeight.Medium),
    Font(R.font.rubik_extra_bold, FontWeight.ExtraBold),
    Font(R.font.rubik_semi_bold, FontWeight.SemiBold),
)

// Set of Material3 typography styles
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = Rubik,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    ),

    displayLarge = TextStyle(
        fontFamily = Rubik,
        fontSize = 48.sp,
        fontWeight = FontWeight.Bold
    ),

    displayMedium = TextStyle(
        fontFamily = Rubik,
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold
    ),

    displaySmall = TextStyle(
        fontFamily = Rubik,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold
    ),

    titleLarge = TextStyle(
        fontFamily = Rubik,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    ),

    titleMedium = TextStyle(
        fontFamily = Rubik,
        fontSize = 18.sp,
        fontWeight = FontWeight.Medium
    ),

    titleSmall = TextStyle(
        fontFamily = Rubik,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium
    ),

    bodyMedium = TextStyle(
        fontFamily = Rubik,
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal
    ),

    bodySmall = TextStyle(
        fontFamily = Rubik,
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal
    ),

    labelSmall = TextStyle(
        fontFamily = Rubik,
        fontSize = 10.sp
    ),

    labelMedium = TextStyle(
        fontFamily = Rubik,
        fontSize = 12.sp
    ),

    labelLarge = TextStyle(
        fontFamily = Rubik,
        fontSize = 14.sp
    )
)
