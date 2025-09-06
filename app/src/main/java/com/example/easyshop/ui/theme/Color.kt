package com.example.easyshop.ui.theme

import android.graphics.Color.rgb
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)
//color Palette
val DeepNavy = Color(17, 63, 103)
val SteelBlue = Color(52, 105, 154)
val SkyBlue = Color(88, 160, 200)
val SoftYellow = Color(253, 245, 170)

// Light theme colors
val LightColors = lightColorScheme(
    primary = Color(0xFF2196F3),       // Sky Blue
    onPrimary = Color.White,
    background = Color(0xFFFDFDFD),
    surface = Color.White,
    surfaceVariant = Color(0xFFE3F2FD), // lighter card bg
    onSurface = Color.Black,
    secondaryContainer = Color(0xFFD1E3FF),
    onSecondaryContainer = Color.Black
)

// Dark theme colors
val DarkColors = darkColorScheme(
    primary = Color(0xFF90CAF9),
    onPrimary = Color.Black,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    surfaceVariant = Color(0xFF2C2C2C), // darker card bg
    onSurface = Color.White,
    secondaryContainer = Color(0xFF3A3D41),
    onSecondaryContainer = Color.White
)