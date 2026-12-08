package com.example.ui.theme

import androidx.annotation.DrawableRes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.data.preferences.AppThemeStyle

data class SkoolzzExtendedColors(
    val glassSurface: Color,
    val neonBorder: Color,
    val accentViolet: Color,
    val accentPink: Color,
    val accentAmber: Color,
    val accentTeal: Color,
    val overdue: Color,
    val success: Color,
    val isDark: Boolean,
    val themeStyle: AppThemeStyle = AppThemeStyle.ORIGINAL,
    val primaryGradientStart: Color = CobaltContainer,
    val primaryGradientEnd: Color = CobaltPrimary,
    val primaryDeepBorder: Color = CobaltDeep,
    val backdropTop: Color = Color(0xFFEDF3FF),
    val backdropMid: Color = Color(0xFFE3EEFC),
    val backdropBottom: Color = Color(0xFFE6F7F4),
    val orbPrimary: Color = Color(0xFF3B82F6),
    val orbSecondary: Color = Color(0xFF14B8A6),
    val orbTertiary: Color = Color(0xFFF59E0B),
    val gridDotColor: Color = Color(0xFF0058BE).copy(alpha = 0.08f),
    val wellTop: Color = Color(0xFFF2F6FD),
    val wellBottom: Color = Color(0xFFE2E9F6),
    val cardTintBottom: Color = Color(0xFFF7FAFF),
    val cardShadowTint: Color = Color(0xFF0F3073),
    val underglowPrimary: Color = Color(0xFF2170E4),
    val underglowSecondary: Color = Color(0xFF0EA5E9),
    val underglowTertiary: Color = Color(0xFF0D9488),
    val subtleText: Color = LightTextSecondary,
    val designIndex: Int = 1,
    val characterName: String = "Pflege-Stern",
    val designSubtitle: String = "Tageslicht-Glas",
    @DrawableRes val characterDrawableRes: Int = R.drawable.img_char_original
)

val LocalSkoolzzColors = staticCompositionLocalOf {
    SkoolzzExtendedColors(
        glassSurface = LightSurface,
        neonBorder = CobaltPrimary,
        accentViolet = CobaltContainer,
        accentPink = PinkAccent,
        accentAmber = AmberTertiary,
        accentTeal = TurquoiseNeon,
        overdue = OverdueRed,
        success = SuccessMint,
        isDark = false
    )
}

private val SkoolzzShapes = com.aistudio.skoolzzhs.shared.design.SkoolzzSharedShapes

data class DesignVisualSpec(
    val style: AppThemeStyle,
    val index: Int,
    val primary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tertiary: Color,
    val background: Color,
    val onSurface: Color,
    val subtleText: Color,
    val wellTop: Color,
    val wellBottom: Color,
    val cardTintBottom: Color,
    val cardShadowTint: Color,
    val backdropTop: Color,
    val backdropMid: Color,
    val backdropBottom: Color,
    val orbPrimary: Color,
    val orbSecondary: Color,
    val orbTertiary: Color,
    val gridDotColor: Color,
    val underglowPrimary: Color,
    val underglowSecondary: Color,
    val underglowTertiary: Color,
    val ctaStart: Color,
    val ctaEnd: Color,
    val ctaBorder: Color,
    @DrawableRes val characterDrawable: Int
)

fun visualSpecForStyle(style: AppThemeStyle): DesignVisualSpec = when (style) {
    AppThemeStyle.ORIGINAL -> DesignVisualSpec(
        style = style,
        index = 1,
        primary = CobaltPrimary,
        primaryContainer = CobaltContainer,
        onPrimaryContainer = Color.White,
        secondary = TurquoiseNeon,
        secondaryContainer = TurquoiseContainer,
        onSecondaryContainer = TurquoiseDim,
        tertiary = AmberTertiary,
        background = LightBackground,
        onSurface = LightTextPrimary,
        subtleText = LightTextSecondary,
        wellTop = Color(0xFFF2F6FD),
        wellBottom = Color(0xFFE2E9F6),
        cardTintBottom = Color(0xFFF7FAFF),
        cardShadowTint = Color(0xFF0F3073),
        backdropTop = Color(0xFFEDF3FF),
        backdropMid = Color(0xFFE3EEFC),
        backdropBottom = Color(0xFFE6F7F4),
        orbPrimary = Color(0xFF3B82F6),
        orbSecondary = Color(0xFF14B8A6),
        orbTertiary = Color(0xFFF59E0B),
        gridDotColor = Color(0xFF0058BE).copy(alpha = 0.08f),
        underglowPrimary = Color(0xFF2170E4),
        underglowSecondary = Color(0xFF0EA5E9),
        underglowTertiary = Color(0xFF0D9488),
        ctaStart = Color(0xFF2170E4),
        ctaEnd = Color(0xFF0058BE),
        ctaBorder = Color(0xFF003B84),
        characterDrawable = R.drawable.img_char_original
    )
    AppThemeStyle.FEUERZEUG -> DesignVisualSpec(
        style = style,
        index = 2,
        primary = FeuerzeugPrimary,
        primaryContainer = FeuerzeugContainer,
        onPrimaryContainer = Color(0xFF082F49),
        secondary = FeuerzeugSecondary,
        secondaryContainer = FeuerzeugSecondaryContainer,
        onSecondaryContainer = FeuerzeugOnSecondaryContainer,
        tertiary = FeuerzeugTertiary,
        background = Color(0xFFEFF8FF),
        onSurface = Color(0xFF0F172A),
        subtleText = Color(0xFF334155),
        wellTop = Color(0xFFF0F9FF),
        wellBottom = Color(0xFFE0F2FE),
        cardTintBottom = Color(0xFFF0F9FF),
        cardShadowTint = Color(0xFF0284C7),
        backdropTop = Color(0xFFE8F6FF),
        backdropMid = Color(0xFFDDF0FF),
        backdropBottom = Color(0xFFFFF4E6),
        orbPrimary = Color(0xFF38BDF8),
        orbSecondary = Color(0xFFF97316),
        orbTertiary = Color(0xFFF59E0B),
        gridDotColor = Color(0xFF0284C7).copy(alpha = 0.10f),
        underglowPrimary = Color(0xFF0284C7),
        underglowSecondary = Color(0xFF0EA5E9),
        underglowTertiary = Color(0xFFEA580C),
        ctaStart = Color(0xFF0369A1),
        ctaEnd = Color(0xFFC2410C),
        ctaBorder = Color(0xFF075985),
        characterDrawable = R.drawable.img_char_feuerzeug
    )
    AppThemeStyle.BUD -> DesignVisualSpec(
        style = style,
        index = 3,
        primary = BudPrimary,
        primaryContainer = BudContainer,
        onPrimaryContainer = Color.White,
        secondary = BudSecondary,
        secondaryContainer = BudSecondaryContainer,
        onSecondaryContainer = BudOnSecondaryContainer,
        tertiary = BudTertiary,
        background = Color(0xFFF0FDF4),
        onSurface = Color(0xFF14281D),
        subtleText = Color(0xFF3B5A48),
        wellTop = Color(0xFFF0FDF4),
        wellBottom = Color(0xFFDCFCE7),
        cardTintBottom = Color(0xFFF0FDF4),
        cardShadowTint = Color(0xFF15803D),
        backdropTop = Color(0xFFECFDF5),
        backdropMid = Color(0xFFE2FBE9),
        backdropBottom = Color(0xFFF0FDF4),
        orbPrimary = Color(0xFF22C55E),
        orbSecondary = Color(0xFF10B981),
        orbTertiary = Color(0xFF84CC16),
        gridDotColor = Color(0xFF15803D).copy(alpha = 0.10f),
        underglowPrimary = Color(0xFF15803D),
        underglowSecondary = Color(0xFF059669),
        underglowTertiary = Color(0xFF16A34A),
        ctaStart = Color(0xFF15803D),
        ctaEnd = Color(0xFF065F46),
        ctaBorder = Color(0xFF064E3B),
        characterDrawable = R.drawable.img_char_bud
    )
    AppThemeStyle.CONE -> DesignVisualSpec(
        style = style,
        index = 4,
        primary = ConePrimary,
        primaryContainer = ConeContainer,
        onPrimaryContainer = Color.White,
        secondary = ConeSecondary,
        secondaryContainer = ConeSecondaryContainer,
        onSecondaryContainer = ConeOnSecondaryContainer,
        tertiary = ConeTertiary,
        background = Color(0xFFFFFBEB),
        onSurface = Color(0xFF292018),
        subtleText = Color(0xFF5C4B3B),
        wellTop = Color(0xFFFFFBEB),
        wellBottom = Color(0xFFFEF3C7),
        cardTintBottom = Color(0xFFFFFBEB),
        cardShadowTint = Color(0xFFB45309),
        backdropTop = Color(0xFFFFFDF5),
        backdropMid = Color(0xFFFEF7DF),
        backdropBottom = Color(0xFFF0F9FF),
        orbPrimary = Color(0xFF0EA5E9),
        orbSecondary = Color(0xFFF59E0B),
        orbTertiary = Color(0xFFC2410C),
        gridDotColor = Color(0xFFB45309).copy(alpha = 0.10f),
        underglowPrimary = Color(0xFF0369A1),
        underglowSecondary = Color(0xFF0EA5E9),
        underglowTertiary = Color(0xFFD97706),
        ctaStart = Color(0xFF0369A1),
        ctaEnd = Color(0xFF9A3412),
        ctaBorder = Color(0xFF7C2D12),
        characterDrawable = R.drawable.img_char_cone
    )
    AppThemeStyle.WEST_COAST -> DesignVisualSpec(
        style = style,
        index = 5,
        primary = WestCoastPrimary,
        primaryContainer = WestCoastContainer,
        onPrimaryContainer = Color(0xFF7F1D1D),
        secondary = WestCoastSecondary,
        secondaryContainer = WestCoastSecondaryContainer,
        onSecondaryContainer = WestCoastOnSecondaryContainer,
        tertiary = WestCoastTertiary,
        background = Color(0xFFF8FAFC),
        onSurface = Color(0xFF0F172A),
        subtleText = Color(0xFF334155),
        wellTop = Color(0xFFF8FAFC),
        wellBottom = Color(0xFFF1F5F9),
        cardTintBottom = Color(0xFFF8FAFC),
        cardShadowTint = Color(0xFF0F172A),
        backdropTop = Color(0xFFF8FAFC),
        backdropMid = Color(0xFFFEF2F2),
        backdropBottom = Color(0xFFEFF6FF),
        orbPrimary = Color(0xFFDC2626),
        orbSecondary = Color(0xFF1E3A8A),
        orbTertiary = Color(0xFF65A30D),
        gridDotColor = Color(0xFF0F172A).copy(alpha = 0.08f),
        underglowPrimary = Color(0xFFB91C1C),
        underglowSecondary = Color(0xFF1E3A8A),
        underglowTertiary = Color(0xFF4D5D30),
        ctaStart = Color(0xFFB91C1C),
        ctaEnd = Color(0xFF1E3A8A),
        ctaBorder = Color(0xFF7F1D1D),
        characterDrawable = R.drawable.img_char_westcoast
    )
}

@Composable
fun SkoolzzTheme(
    themeStyle: AppThemeStyle = AppThemeStyle.ORIGINAL,
    darkTheme: Boolean = false,
    highContrast: Boolean = false,
    fontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val spec = visualSpecForStyle(themeStyle)

    val colorScheme = if (darkTheme) {
        val darkPrimary = if (spec.style == AppThemeStyle.WEST_COAST) Color(0xFFF87171) else spec.primaryContainer
        darkColorScheme(
            primary = darkPrimary,
            onPrimary = AnthraciteDeep,
            primaryContainer = spec.primary,
            onPrimaryContainer = Color.White,
            secondary = spec.orbSecondary,
            onSecondary = AnthraciteDeep,
            secondaryContainer = spec.secondary,
            onSecondaryContainer = Color.White,
            tertiary = WarningAmber,
            onTertiary = Color.White,
            background = AnthraciteDeep,
            onBackground = DarkTextPrimary,
            surface = if (highContrast) AnthraciteCardHighContrast else AnthraciteSurface,
            onSurface = DarkTextPrimary,
            surfaceVariant = Color(0xFF1E2633),
            onSurfaceVariant = if (highContrast) DarkTextPrimary else DarkTextSecondary,
            outline = darkPrimary.copy(alpha = if (highContrast) 0.9f else 0.5f),
            outlineVariant = Color(0xFF334155),
            error = Color(0xFFF87171)
        )
    } else {
        lightColorScheme(
            primary = spec.primary,
            onPrimary = Color.White,
            primaryContainer = spec.primaryContainer,
            onPrimaryContainer = spec.onPrimaryContainer,
            secondary = spec.secondary,
            onSecondary = Color.White,
            secondaryContainer = spec.secondaryContainer,
            onSecondaryContainer = spec.onSecondaryContainer,
            tertiary = spec.tertiary,
            onTertiary = Color.White,
            background = spec.background,
            onBackground = spec.onSurface,
            surface = LightSurface,
            onSurface = spec.onSurface,
            surfaceVariant = spec.wellTop,
            onSurfaceVariant = if (highContrast) spec.onSurface else spec.subtleText,
            outline = LightOutline,
            outlineVariant = if (highContrast) spec.onSurface else LightOutlineVariant,
            error = OverdueRed,
            errorContainer = ErrorContainerLight
        )
    }

    val extended = SkoolzzExtendedColors(
        glassSurface = if (darkTheme) {
            if (highContrast) AnthraciteCardHighContrast else AnthraciteCard
        } else {
            if (highContrast) Color.White else LightSurface
        },
        neonBorder = if (darkTheme) {
            spec.primaryContainer.copy(alpha = if (highContrast) 0.9f else 0.6f)
        } else {
            if (highContrast) spec.primary.copy(alpha = 0.85f) else Color.White.copy(alpha = 0.98f)
        },
        accentViolet = spec.primary,
        accentPink = PinkAccent,
        accentAmber = spec.tertiary,
        accentTeal = spec.secondary,
        overdue = OverdueRed,
        success = SuccessMint,
        isDark = darkTheme,
        themeStyle = themeStyle,
        primaryGradientStart = spec.ctaStart,
        primaryGradientEnd = spec.ctaEnd,
        primaryDeepBorder = spec.ctaBorder,
        backdropTop = spec.backdropTop,
        backdropMid = spec.backdropMid,
        backdropBottom = spec.backdropBottom,
        orbPrimary = spec.orbPrimary,
        orbSecondary = spec.orbSecondary,
        orbTertiary = spec.orbTertiary,
        gridDotColor = spec.gridDotColor,
        wellTop = spec.wellTop,
        wellBottom = spec.wellBottom,
        cardTintBottom = spec.cardTintBottom,
        cardShadowTint = spec.cardShadowTint,
        underglowPrimary = spec.underglowPrimary,
        underglowSecondary = spec.underglowSecondary,
        underglowTertiary = spec.underglowTertiary,
        subtleText = if (darkTheme) DarkTextSecondary else spec.subtleText,
        designIndex = spec.index,
        characterName = themeStyle.characterName,
        designSubtitle = themeStyle.subtitle,
        characterDrawableRes = spec.characterDrawable
    )

    CompositionLocalProvider(LocalSkoolzzColors provides extended) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = buildSkoolzzTypography(fontScale),
            shapes = SkoolzzShapes,
            content = content
        )
    }
}
