package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class RiskColors(
    val safe: Color,
    val safeContainer: Color,
    val onSafeContainer: Color,
    val caution: Color,
    val cautionContainer: Color,
    val onCautionContainer: Color,
    val highRisk: Color,
    val highRiskContainer: Color,
    val onHighRiskContainer: Color,
    val sosBannerStart: Color,
    val sosBannerEnd: Color,
    val onSosBanner: Color,
    val brandOrange: Color,
    val brandPeach: Color,
    val brandSkin: Color
)

private val WarmLightRiskColors = RiskColors(
    safe = SafeEmerald,
    safeContainer = SafeEmeraldContainer,
    onSafeContainer = SafeEmeraldText,
    caution = CautionAmber,
    cautionContainer = CautionAmberContainer,
    onCautionContainer = CautionAmberText,
    highRisk = RiskCrimson,
    highRiskContainer = RiskCrimsonContainer,
    onHighRiskContainer = RiskCrimsonText,
    sosBannerStart = SosCrimson,
    sosBannerEnd = SosCrimsonEnd,
    onSosBanner = Color.White,
    brandOrange = SaffronOrange,
    brandPeach = SoftPeachContainer,
    brandSkin = SkinBlush
)

val LocalRiskColors = staticCompositionLocalOf { WarmLightRiskColors }

private val WarmLightColorScheme = lightColorScheme(
    primary = SaffronOrange,
    onPrimary = PureWhite,
    primaryContainer = SoftPeachContainer,
    onPrimaryContainer = Color(0xFF7C2D12),
    secondary = SunsetOrange,
    onSecondary = PureWhite,
    secondaryContainer = SkinBlush,
    onSecondaryContainer = Color(0xFF7C2D12),
    tertiary = TangerineLight,
    onTertiary = EspressoInk,
    background = WarmIvorySkin,
    onBackground = EspressoInk,
    surface = PureWhite,
    onSurface = EspressoInk,
    surfaceVariant = SoftSkinSurface,
    onSurfaceVariant = WarmTaupe,
    outline = WarmBorder,
    outlineVariant = WarmDivider,
    error = RiskCrimson,
    onError = PureWhite,
    errorContainer = RiskCrimsonContainer,
    onErrorContainer = RiskCrimsonText
)

val SafeCheckShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun SafeCheckTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalRiskColors provides WarmLightRiskColors) {
        MaterialTheme(
            colorScheme = WarmLightColorScheme,
            typography = Typography,
            shapes = SafeCheckShapes,
            content = content
        )
    }
}
