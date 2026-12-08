package com.aistudio.skoolzzhs.shared.design

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.size

/**
 * Gemeinsame Marken-Typografie für alle drei Module (:app, :apps:scanner-app, :apps:smartwatch-app):
 * - Display/Headlines: Sora (markant, geometrisch, modern)
 * - Body/UI/Labels: Plus Jakarta Sans (klar, warm-geometrisch, auch auf kleinen Screens extrem lesbar)
 * - Mono (nur für Uhrzeiten, Timer & Gerätecodes): JetBrains Mono
 */
val SkoolzzDisplayFamily = FontFamily(
    Font(R.font.sora, FontWeight.Normal),
    Font(R.font.sora, FontWeight.Medium),
    Font(R.font.sora, FontWeight.SemiBold),
    Font(R.font.sora, FontWeight.Bold)
)

val SkoolzzBodyFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val SkoolzzMonoFamily = FontFamily(
    Font(R.font.jetbrains_mono, FontWeight.Normal),
    Font(R.font.jetbrains_mono, FontWeight.Medium),
    Font(R.font.jetbrains_mono, FontWeight.SemiBold),
    Font(R.font.jetbrains_mono, FontWeight.Bold)
)

val SkoolzzSyneFamily = FontFamily(
    Font(R.font.syne, FontWeight.Bold),
    Font(R.font.syne, FontWeight.ExtraBold)
)

val SkoolzzSharedShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

fun buildSkoolzzSharedTypography(scale: Float = 1.0f): Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = SkoolzzDisplayFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (40f * scale).sp,
        lineHeight = (46f * scale).sp,
        letterSpacing = (-0.8).sp
    ),
    headlineLarge = TextStyle(
        fontFamily = SkoolzzDisplayFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (28f * scale).sp,
        lineHeight = (34f * scale).sp,
        letterSpacing = (-0.45).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = SkoolzzDisplayFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (22f * scale).sp,
        lineHeight = (28f * scale).sp,
        letterSpacing = (-0.3).sp
    ),
    headlineSmall = TextStyle(
        fontFamily = SkoolzzDisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (18.5f * scale).sp,
        lineHeight = (24f * scale).sp,
        letterSpacing = (-0.2).sp
    ),
    titleLarge = TextStyle(
        fontFamily = SkoolzzDisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (19f * scale).sp,
        lineHeight = (25f * scale).sp,
        letterSpacing = (-0.2).sp
    ),
    titleMedium = TextStyle(
        fontFamily = SkoolzzDisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (15.5f * scale).sp,
        lineHeight = (21f * scale).sp,
        letterSpacing = (-0.1).sp
    ),
    titleSmall = TextStyle(
        fontFamily = SkoolzzBodyFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (14f * scale).sp,
        lineHeight = (19f * scale).sp
    ),
    bodyLarge = TextStyle(
        fontFamily = SkoolzzBodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = (15f * scale).sp,
        lineHeight = (22f * scale).sp
    ),
    bodyMedium = TextStyle(
        fontFamily = SkoolzzBodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = (13.5f * scale).sp,
        lineHeight = (20f * scale).sp
    ),
    bodySmall = TextStyle(
        fontFamily = SkoolzzBodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = (12f * scale).sp,
        lineHeight = (17.5f * scale).sp
    ),
    labelLarge = TextStyle(
        fontFamily = SkoolzzDisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (14f * scale).sp,
        lineHeight = (18f * scale).sp,
        letterSpacing = 0.1.sp
    ),
    labelMedium = TextStyle(
        fontFamily = SkoolzzBodyFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (12f * scale).sp,
        lineHeight = (16f * scale).sp,
        letterSpacing = 0.15.sp
    ),
    labelSmall = TextStyle(
        fontFamily = SkoolzzBodyFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (11f * scale).sp,
        lineHeight = (15f * scale).sp,
        letterSpacing = 0.2.sp
    )
)

/**
 * Ebene 0: Gemeinsamer Ebenen-/Tiefen-Daylight-Glas-Hintergrund mit sanften Farblichtern & Punktmatrix.
 */
@Composable
fun SkoolzzSharedBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xFFEDF3FF),
                        Color(0xFFE3EEFC),
                        Color(0xFFE6F7F4)
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SkoolzzPalette.PrimaryContainerBlue.copy(alpha = 0.22f), Color.Transparent),
                    center = Offset(size.width * 0.14f, size.height * 0.12f),
                    radius = size.maxDimension * 0.55f
                ),
                center = Offset(size.width * 0.14f, size.height * 0.12f),
                radius = size.maxDimension * 0.55f
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SkoolzzPalette.TealContainer.copy(alpha = 0.28f), Color.Transparent),
                    center = Offset(size.width * 0.86f, size.height * 0.18f),
                    radius = size.maxDimension * 0.52f
                ),
                center = Offset(size.width * 0.86f, size.height * 0.18f),
                radius = size.maxDimension * 0.52f
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFFFFD8A8).copy(alpha = 0.18f), Color.Transparent),
                    center = Offset(size.width * 0.50f, size.height * 0.92f),
                    radius = size.maxDimension * 0.55f
                ),
                center = Offset(size.width * 0.50f, size.height * 0.92f),
                radius = size.maxDimension * 0.55f
            )
            val step = 22.dp.toPx()
            val dotColor = SkoolzzPalette.LightTextPrimary.copy(alpha = 0.06f)
            var x = step * 0.5f
            while (x < size.width) {
                var y = step * 0.5f
                while (y < size.height) {
                    drawCircle(color = dotColor, radius = 1.25f, center = Offset(x, y))
                    y += step
                }
                x += step
            }
        }
        content()
    }
}

/**
 * Ebene 1: Vertieft eingelassene Glas-Wanne für Infotexte & QR-/Scan-Bereiche.
 */
@Composable
fun SkoolzzSharedDepthWell(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 14.dp,
    contentPadding: PaddingValues = PaddingValues(12.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    Surface(
        modifier = modifier,
        shape = shape,
        color = Color.Transparent,
        border = BorderStroke(1.2.dp, SkoolzzPalette.LightOutlineVariant.copy(alpha = 0.55f)),
        shadowElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(listOf(Color(0xFFE2ECFA), Color(0xFFEDF3FD)))
                )
                .drawBehind {
                    drawLine(
                        color = Color(0xFFAEB8CE).copy(alpha = 0.38f),
                        start = Offset(4f, 1.5f),
                        end = Offset(size.width - 4f, 1.5f),
                        strokeWidth = 2.2f
                    )
                    drawLine(
                        color = Color.White.copy(alpha = 0.72f),
                        start = Offset(4f, size.height - 1.5f),
                        end = Offset(size.width - 4f, size.height - 1.5f),
                        strokeWidth = 1.6f
                    )
                }
        ) {
            Column(modifier = Modifier.padding(contentPadding), content = content)
        }
    }
}

/**
 * Ebene 2/3: Schwebende 3D-Glaskarte mit farbiger Bodenbeleuchtung und weißer Lichtkante.
 */
@Composable
fun SkoolzzShared3DCard(
    modifier: Modifier = Modifier,
    glowColor: Color = SkoolzzPalette.PrimaryContainerBlue,
    cornerRadius: Dp = 22.dp,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    Surface(
        modifier = modifier
            .shadow(
                elevation = 14.dp,
                shape = shape,
                ambientColor = glowColor,
                spotColor = glowColor
            ),
        shape = shape,
        color = SkoolzzPalette.LightSurface,
        border = BorderStroke(1.8.dp, Color.White),
        shadowElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.72f),
                            Color.White.copy(alpha = 0.16f),
                            Color(0xFFE3ECFA).copy(alpha = 0.25f)
                        )
                    )
                )
        ) {
            Column(modifier = Modifier.padding(contentPadding), content = content)
        }
    }
}

@Composable
fun SkoolzzShared3DBadge(
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.shadow(
            elevation = 4.dp,
            shape = CircleShape,
            ambientColor = SkoolzzPalette.TealSoft,
            spotColor = SkoolzzPalette.TealFriendly
        ),
        shape = CircleShape,
        color = SkoolzzPalette.TealContainer,
        border = BorderStroke(1.2.dp, Color.White)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = SkoolzzPalette.TealContainerText,
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
        )
    }
}

@Composable
fun SkoolzzSharedPrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    topColor: Color = SkoolzzPalette.PrimaryContainerBlue,
    bottomColor: Color = SkoolzzPalette.PrimaryCobalt,
    deepBorderColor: Color = Color(0xFF003B84),
    contentPadding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
    content: @Composable RowScope.() -> Unit
) {
    val shape = RoundedCornerShape(12.dp)
    val bgBrush = if (enabled) {
        Brush.verticalGradient(listOf(topColor, bottomColor))
    } else {
        Brush.verticalGradient(listOf(Color(0xFFCBD5E1), Color(0xFF94A3B8)))
    }
    Surface(
        modifier = modifier
            .defaultMinSize(minHeight = 42.dp)
            .shadow(
                elevation = if (enabled) 9.dp else 2.dp,
                shape = shape,
                ambientColor = bottomColor,
                spotColor = bottomColor
            )
            .clip(shape)
            .clickable(enabled = enabled, onClick = onClick),
        shape = shape,
        color = Color.Transparent,
        border = BorderStroke(1.5.dp, if (enabled) deepBorderColor else Color(0xFF94A3B8)),
        shadowElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .background(bgBrush)
                .drawBehind {
                    drawLine(
                        color = Color.White.copy(alpha = if (enabled) 0.45f else 0.25f),
                        start = Offset(4f, 1.5f),
                        end = Offset(size.width - 4f, 1.5f),
                        strokeWidth = 2.2f
                    )
                    drawLine(
                        color = deepBorderColor.copy(alpha = 0.55f),
                        start = Offset(4f, size.height - 1.5f),
                        end = Offset(size.width - 4f, size.height - 1.5f),
                        strokeWidth = 3f
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.padding(contentPadding),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                content = content
            )
        }
    }
}

@Composable
fun SkoolzzSharedSecondaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
    content: @Composable RowScope.() -> Unit
) {
    val shape = RoundedCornerShape(12.dp)
    Surface(
        modifier = modifier
            .defaultMinSize(minHeight = 42.dp)
            .shadow(
                elevation = if (enabled) 6.dp else 1.dp,
                shape = shape,
                ambientColor = SkoolzzPalette.PrimaryContainerBlue.copy(alpha = 0.45f),
                spotColor = Color(0xFFAEB8CE)
            )
            .clip(shape)
            .clickable(enabled = enabled, onClick = onClick),
        shape = shape,
        color = Color.Transparent,
        border = BorderStroke(1.5.dp, SkoolzzPalette.LightOutlineVariant.copy(alpha = 0.90f)),
        shadowElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(listOf(Color.White, Color(0xFFF6F9FF), Color(0xFFE7EEF9)))
                )
                .drawBehind {
                    drawLine(
                        color = Color.White.copy(alpha = 0.95f),
                        start = Offset(4f, 1.5f),
                        end = Offset(size.width - 4f, 1.5f),
                        strokeWidth = 2.2f
                    )
                    drawLine(
                        color = Color(0xFFAEB8CE).copy(alpha = 0.55f),
                        start = Offset(4f, size.height - 1.5f),
                        end = Offset(size.width - 4f, size.height - 1.5f),
                        strokeWidth = 2.6f
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.padding(contentPadding),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                content = content
            )
        }
    }
}

/**
 * Gemeinsamer `$koolZZ.HS`-Schriftzug in Syne ExtraBold für Smartphone, Tablet, Scanner und Smartwatch.
 */
@Composable
fun SkoolzzSharedBrandWordmark(
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 15.sp,
    centerColor: Color = SkoolzzPalette.LightTextPrimary
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$",
            fontFamily = SkoolzzSyneFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = fontSize,
            color = SkoolzzPalette.KoolzzBrandPurple,
            maxLines = 1
        )
        Text(
            text = "koolZZ",
            fontFamily = SkoolzzSyneFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = fontSize,
            color = centerColor,
            maxLines = 1
        )
        Text(
            text = ".HS",
            fontFamily = SkoolzzSyneFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = fontSize,
            color = SkoolzzPalette.KoolzzBrandEmerald,
            maxLines = 1
        )
    }
}

/**
 * Kompaktes `$`-Emblem auf `#090414` Stage mit `#C084FC` Lichtrahmen.
 */
@Composable
fun SkoolzzSharedBrandCrest(
    modifier: Modifier = Modifier,
    size: Dp = 22.dp,
    cornerRadius: Dp = 7.dp
) {
    val shape = RoundedCornerShape(cornerRadius)
    Surface(
        modifier = modifier
            .size(size)
            .shadow(
                elevation = 4.dp,
                shape = shape,
                ambientColor = SkoolzzPalette.KoolzzBrandPurple,
                spotColor = SkoolzzPalette.KoolzzBrandPurpleDeep
            ),
        shape = shape,
        color = SkoolzzPalette.KoolzzStageDark,
        border = BorderStroke(1.3.dp, SkoolzzPalette.KoolzzBrandPurpleBorder)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = "$",
                fontFamily = SkoolzzSyneFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = (size.value * 0.56f).sp,
                color = SkoolzzPalette.KoolzzBrandPurple
            )
        }
    }
}
