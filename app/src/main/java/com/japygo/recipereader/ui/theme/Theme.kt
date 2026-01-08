package com.japygo.recipereader.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.japygo.recipereader.ui.AppColors

private val DarkColorScheme = darkColorScheme(
    primary = AppColors.Primary80,
    secondary = AppColors.Secondary80,
    tertiary = AppColors.Primary60,
    background = AppColors.BackgroundDark,
    surface = AppColors.SurfaceDark,
    onPrimary = AppColors.Black,
    onSecondary = AppColors.Black,
    onBackground = AppColors.White,
    onSurface = AppColors.White,
)

private val LightColorScheme = lightColorScheme(
    primary = AppColors.Primary100,
    secondary = AppColors.Secondary100,
    tertiary = AppColors.Primary40,
    background = AppColors.White,
    surface = AppColors.SurfaceLight,
    onPrimary = AppColors.White,
    onSecondary = AppColors.Black,
    onBackground = AppColors.Black,
    onSurface = AppColors.Gray1,
)

@Composable
fun RecipeReaderTheme(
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