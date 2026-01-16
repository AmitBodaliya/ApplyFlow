package com.abapp.applyflow.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import org.zydenlabs.islam313.ui.theme.backgroundDark
import org.zydenlabs.islam313.ui.theme.backgroundLight
import org.zydenlabs.islam313.ui.theme.errorContainerDark
import org.zydenlabs.islam313.ui.theme.errorContainerLight
import org.zydenlabs.islam313.ui.theme.errorDark
import org.zydenlabs.islam313.ui.theme.errorLight
import org.zydenlabs.islam313.ui.theme.inverseOnSurfaceDark
import org.zydenlabs.islam313.ui.theme.inverseOnSurfaceLight
import org.zydenlabs.islam313.ui.theme.inversePrimaryDark
import org.zydenlabs.islam313.ui.theme.inversePrimaryLight
import org.zydenlabs.islam313.ui.theme.inverseSurfaceDark
import org.zydenlabs.islam313.ui.theme.inverseSurfaceLight
import org.zydenlabs.islam313.ui.theme.onBackgroundDark
import org.zydenlabs.islam313.ui.theme.onBackgroundLight
import org.zydenlabs.islam313.ui.theme.onErrorContainerDark
import org.zydenlabs.islam313.ui.theme.onErrorContainerLight
import org.zydenlabs.islam313.ui.theme.onErrorDark
import org.zydenlabs.islam313.ui.theme.onErrorLight
import org.zydenlabs.islam313.ui.theme.onPrimaryContainerDark
import org.zydenlabs.islam313.ui.theme.onPrimaryContainerLight
import org.zydenlabs.islam313.ui.theme.onPrimaryDark
import org.zydenlabs.islam313.ui.theme.onPrimaryLight
import org.zydenlabs.islam313.ui.theme.onSecondaryContainerDark
import org.zydenlabs.islam313.ui.theme.onSecondaryContainerLight
import org.zydenlabs.islam313.ui.theme.onSecondaryDark
import org.zydenlabs.islam313.ui.theme.onSecondaryLight
import org.zydenlabs.islam313.ui.theme.onSurfaceDark
import org.zydenlabs.islam313.ui.theme.onSurfaceLight
import org.zydenlabs.islam313.ui.theme.onSurfaceVariantDark
import org.zydenlabs.islam313.ui.theme.onSurfaceVariantLight
import org.zydenlabs.islam313.ui.theme.onTertiaryContainerDark
import org.zydenlabs.islam313.ui.theme.onTertiaryContainerLight
import org.zydenlabs.islam313.ui.theme.onTertiaryDark
import org.zydenlabs.islam313.ui.theme.onTertiaryLight
import org.zydenlabs.islam313.ui.theme.outlineDark
import org.zydenlabs.islam313.ui.theme.outlineLight
import org.zydenlabs.islam313.ui.theme.outlineVariantDark
import org.zydenlabs.islam313.ui.theme.outlineVariantLight
import org.zydenlabs.islam313.ui.theme.primaryContainerDark
import org.zydenlabs.islam313.ui.theme.primaryContainerLight
import org.zydenlabs.islam313.ui.theme.primaryDark
import org.zydenlabs.islam313.ui.theme.primaryLight
import org.zydenlabs.islam313.ui.theme.scrimDark
import org.zydenlabs.islam313.ui.theme.scrimLight
import org.zydenlabs.islam313.ui.theme.secondaryContainerDark
import org.zydenlabs.islam313.ui.theme.secondaryContainerLight
import org.zydenlabs.islam313.ui.theme.secondaryDark
import org.zydenlabs.islam313.ui.theme.secondaryLight
import org.zydenlabs.islam313.ui.theme.surfaceBrightDark
import org.zydenlabs.islam313.ui.theme.surfaceBrightLight
import org.zydenlabs.islam313.ui.theme.surfaceContainerDark
import org.zydenlabs.islam313.ui.theme.surfaceContainerHighDark
import org.zydenlabs.islam313.ui.theme.surfaceContainerHighLight
import org.zydenlabs.islam313.ui.theme.surfaceContainerHighestDark
import org.zydenlabs.islam313.ui.theme.surfaceContainerHighestLight
import org.zydenlabs.islam313.ui.theme.surfaceContainerLight
import org.zydenlabs.islam313.ui.theme.surfaceContainerLowDark
import org.zydenlabs.islam313.ui.theme.surfaceContainerLowLight
import org.zydenlabs.islam313.ui.theme.surfaceContainerLowestDark
import org.zydenlabs.islam313.ui.theme.surfaceContainerLowestLight
import org.zydenlabs.islam313.ui.theme.surfaceDark
import org.zydenlabs.islam313.ui.theme.surfaceDimDark
import org.zydenlabs.islam313.ui.theme.surfaceDimLight
import org.zydenlabs.islam313.ui.theme.surfaceLight
import org.zydenlabs.islam313.ui.theme.surfaceVariantDark
import org.zydenlabs.islam313.ui.theme.surfaceVariantLight
import org.zydenlabs.islam313.ui.theme.tertiaryContainerDark
import org.zydenlabs.islam313.ui.theme.tertiaryContainerLight
import org.zydenlabs.islam313.ui.theme.tertiaryDark
import org.zydenlabs.islam313.ui.theme.tertiaryLight

// -----------------------------
// 🎨 Color Definitions
// -----------------------------

private val lightScheme =
  lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
  )

private val darkScheme =
  darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
  )





// -----------------------------
// 🌈 Custom App Colors
// -----------------------------
@Immutable
data class CustomColors(
  val success: Color = Color(0xFF4CAF50),
  val warning: Color = Color(0xFFFFC107),
  val info: Color = Color(0xFF2196F3),
  val danger: Color = Color(0xFFF44336),
)

val LocalCustomColors = staticCompositionLocalOf { CustomColors() }

val lightCustomColors = CustomColors(
  success = Color(0xFF4CAF50),
  warning = Color(0xFFFFC107),
  info = Color(0xFF3174F1),
  danger = Color(0xFFE53935)
)

val darkCustomColors = CustomColors(
  success = Color(0xFF66BB6A),
  warning = Color(0xFFFFD54F),
  info = Color(0xFF90CAF9),
  danger = Color(0xFFEF5350)
)




// -----------------------------
// ✍️ Typography (you can extend later)
// -----------------------------
val AppTypography = Typography()






// -----------------------------
// 🎭 Theme Composable
// -----------------------------
@Composable
fun AppFlowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) darkScheme else lightScheme
  val customColors = if (darkTheme) darkCustomColors else lightCustomColors


  CompositionLocalProvider(LocalCustomColors provides customColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = AppTypography,
      content = content
    )
  }
}




// -----------------------------
// 🌍 Accessor for custom colors
// -----------------------------
val MaterialTheme.customColors: CustomColors
  @Composable
  @ReadOnlyComposable
  get() = LocalCustomColors.current





@Composable
internal expect fun SystemAppearance(isDark: Boolean)
