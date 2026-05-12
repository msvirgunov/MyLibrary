package com.example.mylibrary.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Налаштовуємо темну тему (використовуємо наші сині кольори)
private val DarkColorScheme = darkColorScheme(
    primary = MainBlue,
    secondary = AccentBlue,
    tertiary = DarkBlue,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E)
)

// Налаштовуємо світлу тему
private val LightColorScheme = lightColorScheme(
    primary = MainBlue,
    secondary = AccentBlue,
    tertiary = DarkBlue,
    background = BackgroundGray, // Той самий сірий фон
    surface = Color.White
)

@Composable
fun MyLibraryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Вибираємо палітру залежно від теми системи
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Робимо статус-бар синім
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}