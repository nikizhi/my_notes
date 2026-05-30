package com.example.mynotes.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,

    // МЕНЯЕМ ЗНАЧЕНИЯ ЗДЕСЬ ДЛЯ СВЕТЛОЙ ТЕМЫ:
    tertiary = CustomButtonColor,         // Задание 4.1 (Цвет кнопки)
    surface = CustomBackgroundColor,      // Задание 4.2 (Цвет фона)
    surfaceVariant = CustomCardColor      // Задание 4.3 (Цвет карточки)
)

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,

    // ДЛЯ ТЕМНОЙ ТЕМЫ МОЖНО ПРИМЕНИТЬ ТЕ ЖЕ ИЛИ ДРУГИЕ ОТТЕНКИ:
    tertiary = Pink80,
    surface = Color(0xFF1C1B1F),
    surfaceVariant = PurpleGrey40
)


@Composable
fun MyNotesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}