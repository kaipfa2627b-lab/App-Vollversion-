package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.BatteryStd
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Watch
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.ui.text.style.TextAlign
import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.util.AiAttachmentHelper
import com.example.util.AiAttachmentItem
import java.io.File
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.LearningMaterialEntity
import com.example.data.local.SyncQueueEntity
import com.example.ui.AppSection
import com.example.ui.SystemStatusInfo
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.KoolzzBrandEmerald
import com.example.ui.theme.KoolzzBrandPurple
import com.example.ui.theme.KoolzzBrandPurpleBorder
import com.example.ui.theme.KoolzzBrandPurpleDeep
import com.example.ui.theme.KoolzzStageDark
import com.example.ui.theme.LocalSkoolzzColors
import com.example.ui.theme.OverdueRed
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.SkyCyan
import com.example.ui.theme.SourceCodeProFamily
import com.example.ui.theme.SyneFamily
import com.example.ui.theme.TurquoiseGlow
import com.example.ui.theme.WarningAmber
import java.util.Calendar
import kotlin.math.roundToInt

/**
 * Stitch signature `$koolZZ.HS` Team-Icon badge (#090414 frame + #C084FC border + $ corner pip).
 */
@Composable
fun KoolzzTeamIconBadge(
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
    cornerRadius: Dp = 10.dp
) {
    val shape = RoundedCornerShape(cornerRadius)
    Box(modifier = modifier.size(size)) {
        Surface(
            shape = shape,
            color = KoolzzStageDark,
            border = BorderStroke(1.5.dp, KoolzzBrandPurpleBorder),
            modifier = Modifier
                .fillMaxSize()
                .shadow(
                    elevation = 5.dp,
                    shape = shape,
                    ambientColor = KoolzzBrandPurple,
                    spotColor = KoolzzBrandPurpleDeep
                )
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_skoolzz_app_icon),
                contentDescription = "\$koolZZ.HS Team Icon",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Surface(
            shape = RoundedCornerShape(4.dp),
            color = KoolzzStageDark,
            border = BorderStroke(1.dp, KoolzzBrandPurple),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 2.dp, y = 2.dp)
        ) {
            Text(
                text = "$",
                fontFamily = SyneFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 8.sp,
                color = KoolzzBrandPurple,
                modifier = Modifier.padding(horizontal = 3.dp, vertical = 0.dp)
            )
        }
    }
}

/**
 * Stitch `$koolZZ.HS` signature brand wordmark rendered in Syne ExtraBold.
 */
@Composable
fun KoolzzBrandWordmark(
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 16.sp,
    centerColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$",
            fontFamily = SyneFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = fontSize,
            color = KoolzzBrandPurple,
            maxLines = 1
        )
        Text(
            text = "koolZZ",
            fontFamily = SyneFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = fontSize,
            color = centerColor,
            maxLines = 1
        )
        Text(
            text = ".HS",
            fontFamily = SyneFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = fontSize,
            color = KoolzzBrandEmerald,
            maxLines = 1
        )
    }
}

/**
 * Draws a soft colored radial underglow beneath cards, pedestals, docks, and sheets,
 * compatible with minSdk = 24.
 */
fun Modifier.skoolzzUnderglow(
    glowColor: Color,
    alpha: Float = 0.28f,
    verticalOffsetDp: Dp = 8.dp
): Modifier = this.drawBehind {
    val offsetPx = verticalOffsetDp.toPx()
    val radius = (size.maxDimension * 0.64f).coerceAtLeast(32f)
    val center = Offset(size.width / 2f, size.height - radius * 0.22f + offsetPx)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                glowColor.copy(alpha = alpha),
                glowColor.copy(alpha = alpha * 0.45f),
                Color.Transparent
            ),
            center = center,
            radius = radius
        ),
        center = center,
        radius = radius
    )
}

@Composable
fun SmokeAtmosphereBackground(
    dimLevel: Float,
    aodDimActive: Boolean = false,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val ext = LocalSkoolzzColors.current
    Box(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        if (ext.isDark) {
            Image(
                painter = painterResource(id = R.drawable.img_smoke_bg_1796644911253),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alpha = (1f - dimLevel).coerceIn(0.18f, 0.75f)
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                MaterialTheme.colorScheme.background.copy(alpha = 0.35f),
                                MaterialTheme.colorScheme.background.copy(alpha = 0.55f)
                            )
                        )
                    )
            )
        } else {
            // Stitch Ebene 0: Design-specific Daylight Multi-Radial Backdrop + Spatial Dot Grid
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            listOf(
                                ext.backdropTop,
                                ext.backdropMid,
                                ext.backdropBottom
                            )
                        )
                    )
            )
            val dotColor = ext.gridDotColor
            Canvas(modifier = Modifier.fillMaxSize()) {
                // Soft ambient radial color orbs
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ext.orbPrimary.copy(alpha = 0.28f), Color.Transparent),
                        center = Offset(size.width * 0.12f, size.height * 0.10f),
                        radius = size.maxDimension * 0.58f
                    ),
                    center = Offset(size.width * 0.12f, size.height * 0.10f),
                    radius = size.maxDimension * 0.58f
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ext.orbSecondary.copy(alpha = 0.26f), Color.Transparent),
                        center = Offset(size.width * 0.88f, size.height * 0.14f),
                        radius = size.maxDimension * 0.54f
                    ),
                    center = Offset(size.width * 0.88f, size.height * 0.14f),
                    radius = size.maxDimension * 0.54f
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ext.orbTertiary.copy(alpha = 0.20f), Color.Transparent),
                        center = Offset(size.width * 0.52f, size.height * 0.94f),
                        radius = size.maxDimension * 0.55f
                    ),
                    center = Offset(size.width * 0.52f, size.height * 0.94f),
                    radius = size.maxDimension * 0.55f
                )
                // Spatial Grid Dot Matrix (Ebene 0 micro-depth)
                val step = 24.dp.toPx()
                var x = step * 0.5f
                while (x < size.width) {
                    var y = step * 0.5f
                    while (y < size.height) {
                        val fadeAlpha = (1f - (y / size.height.coerceAtLeast(1f))).coerceIn(0.15f, 1f)
                        drawCircle(color = dotColor.copy(alpha = dotColor.alpha * fadeAlpha * 1.15f), radius = 1.25f, center = Offset(x, y))
                        y += step
                    }
                    x += step
                }
            }
        }
        if (aodDimActive) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xB8020617))
            )
        }
        content()
    }
}

/**
 * Stitch Ebene 1 Recessed Optical Well (softly recessed sub-container inside elevated Ebene 2/3 cards).
 */
@Composable
fun DepthWellSurface(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 14.dp,
    contentPadding: PaddingValues = PaddingValues(12.dp),
    borderColor: Color? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val shape = RoundedCornerShape(cornerRadius)
    val resolvedBorder = borderColor ?: if (ext.isDark) {
        ext.neonBorder.copy(alpha = 0.35f)
    } else {
        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
    }
    Surface(
        modifier = modifier,
        shape = shape,
        color = Color.Transparent,
        border = BorderStroke(1.2.dp, resolvedBorder),
        shadowElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (ext.isDark) {
                        Brush.verticalGradient(listOf(Color(0xFF0E131D), Color(0xFF151C29)))
                    } else {
                        Brush.verticalGradient(listOf(ext.wellBottom, ext.wellTop))
                    }
                )
                .drawBehind {
                    drawLine(
                        color = if (ext.isDark) Color.Black.copy(alpha = 0.35f) else ext.cardShadowTint.copy(alpha = 0.16f),
                        start = Offset(4f, 1.5f),
                        end = Offset(size.width - 4f, 1.5f),
                        strokeWidth = 2.5f
                    )
                    drawLine(
                        color = Color.White.copy(alpha = if (ext.isDark) 0.08f else 0.88f),
                        start = Offset(4f, size.height - 1.5f),
                        end = Offset(size.width - 4f, size.height - 1.5f),
                        strokeWidth = 1.8f
                    )
                }
        ) {
            Column(
                modifier = Modifier.padding(contentPadding),
                content = content
            )
        }
    }
}

/**
 * 3D elevated glassmorphic card with indirect colored radial underglow, crisp 1.8dp bevel border,
 * top specular edge gloss, and deep colored shadow.
 */
@Composable
fun Skoolzz3DUnderglowCard(
    modifier: Modifier = Modifier,
    glowColor: Color = LocalSkoolzzColors.current.underglowPrimary,
    containerColor: Color = LocalSkoolzzColors.current.glassSurface,
    cornerRadius: Dp = 20.dp,
    elevation: Dp = 14.dp,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val shape = RoundedCornerShape(cornerRadius)
    val borderColor = if (ext.isDark) glowColor.copy(alpha = 0.65f) else Color.White
    val baseMod = modifier
        .then(if (!ext.isDark) Modifier.skoolzzUnderglow(glowColor = glowColor, alpha = 0.26f) else Modifier)
        .shadow(
            elevation = if (ext.isDark) 6.dp else elevation,
            shape = shape,
            ambientColor = glowColor,
            spotColor = ext.cardShadowTint
        )
        .clip(shape)
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)

    Surface(
        modifier = baseMod,
        shape = shape,
        color = containerColor,
        border = BorderStroke(if (ext.isDark) 1.4.dp else 1.8.dp, borderColor),
        shadowElevation = 0.dp,
        tonalElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (ext.isDark) {
                        Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.04f), Color.Transparent))
                    } else {
                        Brush.verticalGradient(
                            listOf(
                                Color.White.copy(alpha = 0.88f),
                                Color.White.copy(alpha = 0.36f),
                                ext.cardTintBottom.copy(alpha = 0.45f)
                            )
                        )
                    }
                )
        ) {
            Column(
                modifier = Modifier.padding(contentPadding),
                content = content
            )
        }
    }
}

@Composable
fun NeonGlassCard(
    modifier: Modifier = Modifier,
    accentColor: Color = LocalSkoolzzColors.current.underglowPrimary,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val ext = LocalSkoolzzColors.current
    Skoolzz3DUnderglowCard(
        modifier = modifier,
        glowColor = accentColor,
        containerColor = if (ext.isDark) ext.glassSurface else Color(0xECFFFFFF),
        cornerRadius = 18.dp,
        elevation = 12.dp,
        onClick = onClick,
        content = content
    )
}

/**
 * Tactile 3D Cobalt Primary Button matching HTML rounded-md (12.dp) buttons with specular top edge,
 * darker cobalt bottom 3D bevel border, and deep blue drop shadow.
 */
@Composable
fun Skoolzz3DPrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = LocalSkoolzzColors.current.primaryGradientEnd,
    topHighlightColor: Color = LocalSkoolzzColors.current.primaryGradientStart,
    bottomBevelColor: Color = LocalSkoolzzColors.current.primaryDeepBorder,
    contentPadding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 9.dp),
    content: @Composable RowScope.() -> Unit
) {
    val shape = RoundedCornerShape(12.dp)
    val bgBrush = if (enabled) {
        Brush.verticalGradient(listOf(topHighlightColor, containerColor))
    } else {
        Brush.verticalGradient(listOf(Color(0xFFCBD5E1), Color(0xFF94A3B8)))
    }
    val border = if (enabled) {
        BorderStroke(1.5.dp, bottomBevelColor)
    } else {
        BorderStroke(1.2.dp, Color(0xFF94A3B8))
    }

    Surface(
        modifier = modifier
            .defaultMinSize(minHeight = 40.dp)
            .shadow(
                elevation = if (enabled) 9.dp else 2.dp,
                shape = shape,
                ambientColor = containerColor,
                spotColor = containerColor
            )
            .clip(shape)
            .clickable(enabled = enabled, onClick = onClick),
        shape = shape,
        color = Color.Transparent,
        border = border,
        shadowElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .background(bgBrush)
                .drawBehind {
                    drawLine(
                        color = Color.White.copy(alpha = if (enabled) 0.48f else 0.25f),
                        start = Offset(4f, 1.5f),
                        end = Offset(size.width - 4f, 1.5f),
                        strokeWidth = 2.2f
                    )
                    drawLine(
                        color = bottomBevelColor.copy(alpha = 0.55f),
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

/**
 * Tactile 3D Secondary/White Button matching HTML white bordered buttons with crisp 1.6.dp border,
 * raised top highlight, subtle slate bottom lip, and elevated 3D shadow.
 */
@Composable
fun Skoolzz3DSecondaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant,
    glowColor: Color = LocalSkoolzzColors.current.underglowPrimary,
    contentPadding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 9.dp),
    content: @Composable RowScope.() -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val shape = RoundedCornerShape(12.dp)
    val bgBrush = if (ext.isDark) {
        Brush.verticalGradient(listOf(Color(0xFF232C3C), Color(0xFF19202D)))
    } else {
        Brush.verticalGradient(listOf(Color.White, ext.cardTintBottom, ext.wellBottom))
    }
    Surface(
        modifier = modifier
            .defaultMinSize(minHeight = 40.dp)
            .shadow(
                elevation = if (enabled) 6.dp else 1.dp,
                shape = shape,
                ambientColor = glowColor.copy(alpha = 0.45f),
                spotColor = ext.cardShadowTint.copy(alpha = 0.35f)
            )
            .clip(shape)
            .clickable(enabled = enabled, onClick = onClick),
        shape = shape,
        color = Color.Transparent,
        border = BorderStroke(
            width = 1.6.dp,
            color = if (ext.isDark) glowColor.copy(alpha = 0.55f) else borderColor.copy(alpha = 0.85f)
        ),
        shadowElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .background(bgBrush)
                .drawBehind {
                    drawLine(
                        color = Color.White.copy(alpha = if (ext.isDark) 0.16f else 0.95f),
                        start = Offset(4f, 1.5f),
                        end = Offset(size.width - 4f, 1.5f),
                        strokeWidth = 2.2f
                    )
                    drawLine(
                        color = ext.cardShadowTint.copy(alpha = if (ext.isDark) 0.25f else 0.16f),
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
 * Raised 3D square icon tile pedestal (used in Card headers, Left Split Panes, Sidebar items, Dock, and Desktop Icons).
 */
@Composable
fun Skoolzz3DIconBadgeTile(
    icon: ImageVector,
    iconTint: Color,
    glowColor: Color,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    cornerRadius: Dp = 14.dp,
    iconSize: Dp = 22.dp,
    selected: Boolean = false,
    badgeText: String? = null,
    contentDescription: String? = null
) {
    val ext = LocalSkoolzzColors.current
    val shape = RoundedCornerShape(cornerRadius)
    Box(modifier = modifier) {
        Surface(
            modifier = Modifier
                .size(size)
                .shadow(
                    elevation = if (selected) 10.dp else 8.dp,
                    shape = shape,
                    ambientColor = glowColor,
                    spotColor = ext.cardShadowTint
                ),
            shape = shape,
            color = Color.Transparent,
            border = BorderStroke(
                width = 1.6.dp,
                color = when {
                    selected -> ext.primaryDeepBorder
                    ext.isDark -> glowColor.copy(alpha = 0.65f)
                    else -> Color.White
                }
            ),
            shadowElevation = 0.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        when {
                            selected -> Brush.verticalGradient(listOf(ext.primaryGradientStart, ext.primaryGradientEnd, ext.primaryDeepBorder))
                            ext.isDark -> Brush.verticalGradient(listOf(Color(0xFF263042), Color(0xFF1A2230)))
                            else -> Brush.verticalGradient(listOf(Color.White, ext.cardTintBottom, ext.wellTop))
                        }
                    )
                    .drawBehind {
                        drawLine(
                            color = Color.White.copy(alpha = if (selected) 0.35f else 0.92f),
                            start = Offset(3f, 1.5f),
                            end = Offset(this.size.width - 3f, 1.5f),
                            strokeWidth = 2f
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = contentDescription,
                    tint = if (selected) Color.White else iconTint,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
        if (!badgeText.isNullOrBlank()) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                border = BorderStroke(1.5.dp, Color.White),
                shadowElevation = 5.dp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 5.dp, y = (-5).dp)
                    .size(22.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = badgeText,
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

/**
 * 3D elevated theme-matched badge pill matching HTML `rounded-full bg-light-secondary-container text-light-on-secondary-container`.
 */
@Composable
fun Skoolzz3DBadgePill(
    text: String,
    modifier: Modifier = Modifier
) {
    val ext = LocalSkoolzzColors.current
    Surface(
        modifier = modifier.shadow(
            elevation = 4.dp,
            shape = CircleShape,
            ambientColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f),
            spotColor = MaterialTheme.colorScheme.secondary
        ),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.secondaryContainer,
        border = BorderStroke(1.2.dp, if (ext.isDark) MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f) else Color.White)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

/**
 * Styled 3D TextField matching Stitch `.depth-input` recessed glass well.
 */
@Composable
fun Skoolzz3DTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    singleLine: Boolean = true,
    minLines: Int = 1,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    leadingIcon: @Composable (() -> Unit)? = null
) {
    val ext = LocalSkoolzzColors.current
    val shape = RoundedCornerShape(12.dp)
    Surface(
        modifier = modifier.shadow(
            elevation = 3.dp,
            shape = shape,
            ambientColor = ext.cardShadowTint.copy(alpha = 0.16f),
            spotColor = ext.cardShadowTint.copy(alpha = 0.14f)
        ),
        shape = shape,
        color = if (ext.isDark) MaterialTheme.colorScheme.surfaceVariant else ext.wellTop.copy(alpha = 0.94f),
        border = BorderStroke(
            1.3.dp,
            if (ext.isDark) ext.neonBorder.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.72f)
        )
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = label?.let { { Text(it) } },
            placeholder = placeholder?.let { { Text(it) } },
            singleLine = singleLine,
            minLines = minLines,
            visualTransformation = visualTransformation,
            leadingIcon = leadingIcon,
            shape = shape,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = Color.Transparent,
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun PillSegmentedTabs(
    tabs: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEachIndexed { index, label ->
                val selected = index == selectedIndex
                if (selected) {
                    Skoolzz3DPrimaryButton(
                        onClick = { onSelect(index) },
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                } else {
                    Skoolzz3DSecondaryButton(
                        onClick = { onSelect(index) },
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(4.dp))
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.48f)
        )
    }
}

@Composable
fun SubpageGlassSheet(
    modifier: Modifier = Modifier,
    glowColor: Color = LocalSkoolzzColors.current.underglowPrimary,
    content: @Composable ColumnScope.() -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val shape = RoundedCornerShape(24.dp)
    Surface(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 10.dp, end = 14.dp, top = 8.dp, bottom = 10.dp)
            .then(if (!ext.isDark) Modifier.skoolzzUnderglow(glowColor = glowColor, alpha = 0.24f) else Modifier)
            .shadow(
                elevation = if (ext.isDark) 6.dp else 16.dp,
                shape = shape,
                ambientColor = glowColor,
                spotColor = ext.cardShadowTint
            ),
        shape = shape,
        color = if (ext.isDark) MaterialTheme.colorScheme.surface.copy(alpha = 0.90f) else Color(0xE8FFFFFF),
        border = BorderStroke(
            width = if (ext.isDark) 1.4.dp else 2.dp,
            color = if (ext.isDark) glowColor.copy(alpha = 0.55f) else Color.White
        ),
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    if (ext.isDark) {
                        Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
                    } else {
                        Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.45f), ext.cardTintBottom.copy(alpha = 0.35f)))
                    }
                ),
            content = content
        )
    }
}

@Composable
fun SkoolzzStatusBar(
    status: SystemStatusInfo,
    syncQueue: List<SyncQueueEntity>,
    visible: Boolean,
    expanded: Boolean,
    isDashboard: Boolean = true,
    onToggleExpanded: () -> Unit,
    onOpenMenu: (() -> Unit)? = null,
    onPlayIntro: (() -> Unit)? = null
) {
    val ext = LocalSkoolzzColors.current
    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut()
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = if (ext.isDark) 4.dp else 8.dp,
                    ambientColor = ext.underglowPrimary.copy(alpha = 0.30f),
                    spotColor = ext.cardShadowTint.copy(alpha = 0.22f)
                )
                .testTag("skoolzz_status_bar")
                .clickable { onToggleExpanded() },
            color = if (ext.isDark) MaterialTheme.colorScheme.surface.copy(alpha = 0.92f) else Color(0xDCFFFFFF),
            border = BorderStroke(1.2.dp, if (ext.isDark) ext.neonBorder.copy(alpha = 0.4f) else Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                BoxWithConstraints {
                    val isWideHeader = maxWidth >= 560.dp
                    val isCompactHeader = maxWidth < 400.dp
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            if (onOpenMenu != null) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (ext.isDark) MaterialTheme.colorScheme.surfaceVariant else Color.White,
                                    border = BorderStroke(
                                        1.5.dp,
                                        if (ext.isDark) ext.neonBorder.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)
                                    ),
                                    modifier = Modifier
                                        .shadow(
                                            elevation = 6.dp,
                                            shape = RoundedCornerShape(12.dp),
                                            ambientColor = ext.underglowPrimary,
                                            spotColor = ext.cardShadowTint
                                        )
                                ) {
                                    IconButton(
                                        onClick = onOpenMenu,
                                        modifier = Modifier
                                            .size(36.dp)
                                            .testTag("menu_button")
                                    ) {
                                        Icon(
                                            imageVector = if (isDashboard) Icons.Default.Menu else Icons.Default.GridView,
                                            contentDescription = "Menü öffnen",
                                            tint = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                KoolzzTeamIconBadge(
                                    size = if (isCompactHeader) 28.dp else 32.dp,
                                    cornerRadius = 9.dp
                                )
                            }
                            if (isWideHeader) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    KoolzzBrandWordmark(fontSize = 16.sp)
                                    Text(
                                        text = "${status.clockText}  •  ${status.dateNoYearText}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontFamily = SourceCodeProFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.secondaryContainer,
                                        border = BorderStroke(1.dp, Color.White)
                                    ) {
                                        Text(
                                            text = "Design ${ext.designIndex}/5: ${ext.themeStyle.label}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            } else {
                                Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                                    KoolzzBrandWordmark(
                                        fontSize = if (isCompactHeader) 13.sp else 15.sp
                                    )
                                    Text(
                                        text = "${status.clockText} • ${status.dateNoYearText}",
                                        fontSize = 10.sp,
                                        fontFamily = SourceCodeProFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (isWideHeader) {
                                Text(
                                    text = if (isDashboard) "PFA 26.27b • Lernwerkbank" else "${ext.characterName} • Fokus",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1
                                )
                            }
                            if (onPlayIntro != null && isDashboard) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (ext.isDark) MaterialTheme.colorScheme.surfaceVariant else Color.White,
                                    border = BorderStroke(1.2.dp, KoolzzBrandPurple.copy(alpha = 0.55f)),
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable(onClick = onPlayIntro)
                                        .testTag("play_intro_pill")
                                ) {
                                    Text(
                                        text = if (isCompactHeader) "▶" else "▶ Intro",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = KoolzzBrandPurpleDeep,
                                        modifier = Modifier.padding(horizontal = if (isCompactHeader) 8.dp else 9.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Surface(
                                shape = CircleShape,
                                color = if (ext.isDark) MaterialTheme.colorScheme.surfaceVariant else Color.White,
                                border = BorderStroke(
                                    1.5.dp,
                                    if (ext.isDark) ext.neonBorder.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)
                                ),
                                modifier = Modifier.shadow(
                                    elevation = 5.dp,
                                    shape = CircleShape,
                                    ambientColor = ext.underglowPrimary,
                                    spotColor = ext.cardShadowTint
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = if (isCompactHeader) 8.dp else 11.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(if (isCompactHeader) 5.dp else 7.dp)
                                ) {
                                    Icon(
                                        imageVector = if (status.isWifi) Icons.Default.Wifi else Icons.Default.WifiOff,
                                        contentDescription = if (status.isWifi) "WLAN aktiv" else "Kein WLAN",
                                        tint = if (status.isWifi) MaterialTheme.colorScheme.onSurface else ext.overdue,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    val syncIcon = when {
                                        !status.isOnline -> Icons.Default.CloudOff
                                        status.isSyncing -> Icons.Default.CloudSync
                                        else -> Icons.Default.CloudDone
                                    }
                                    val syncTint = when {
                                        !status.isOnline -> ext.overdue
                                        status.isSyncing -> PinkAccent
                                        else -> ext.success
                                    }
                                    Icon(
                                        imageVector = syncIcon,
                                        contentDescription = "Sync-Status",
                                        tint = syncTint,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "${status.batteryPercent}%",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontFamily = SourceCodeProFamily,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(Modifier.width(2.dp))
                                        Icon(
                                            imageVector = if (status.isCharging) Icons.Default.BatteryChargingFull else Icons.Default.BatteryStd,
                                            contentDescription = "Akkustand",
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                if (expanded) {
                    Spacer(Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (ext.isDark) ext.glassSurface else Color.White,
                        border = BorderStroke(1.4.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                        shadowElevation = 4.dp
                    ) {
                        val pendingCount = syncQueue.count { it.status != "SYNCED" }
                        Text(
                            text = "Verbindung: ${if (status.isOnline) "Online (${if (status.isWifi) "WLAN" else "Mobilfunk — Große Dateien pausiert"})" else "Offline"} • Sync: ${status.lastSyncLabel} • Warteschlange: $pendingCount offen",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SkoolzzPermanentSidebar(
    currentSection: AppSection,
    dateText: String,
    onSelectSection: (AppSection) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalSkoolzzColors.current
    val shape = RoundedCornerShape(24.dp)
    Surface(
        modifier = modifier
            .width(234.dp)
            .fillMaxHeight()
            .padding(start = 14.dp, top = 8.dp, bottom = 10.dp)
            .then(if (!ext.isDark) Modifier.skoolzzUnderglow(glowColor = ext.underglowPrimary, alpha = 0.24f) else Modifier)
            .shadow(
                elevation = if (ext.isDark) 6.dp else 16.dp,
                shape = shape,
                ambientColor = ext.underglowPrimary,
                spotColor = ext.cardShadowTint
            ),
        color = if (ext.isDark) MaterialTheme.colorScheme.surface.copy(alpha = 0.95f) else Color(0xDEFFFFFF),
        border = BorderStroke(
            width = if (ext.isDark) 1.4.dp else 1.8.dp,
            color = if (ext.isDark) ext.neonBorder.copy(alpha = 0.55f) else Color.White
        ),
        shape = shape,
        shadowElevation = 0.dp
    ) {
        SidebarNavigationList(
            currentSection = currentSection,
            dateText = dateText,
            showCloseButton = false,
            onSelectSection = onSelectSection,
            onClose = {}
        )
    }
}

@Composable
fun SkoolzzLeftDrawer(
    isOpen: Boolean,
    currentSection: AppSection,
    dateText: String,
    onSelectSection: (AppSection) -> Unit,
    onClose: () -> Unit
) {
    val ext = LocalSkoolzzColors.current
    Box(modifier = Modifier.fillMaxSize()) {
        AnimatedVisibility(
            visible = isOpen,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.42f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onClose
                    )
            )
        }

        AnimatedVisibility(
            visible = isOpen,
            enter = slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
            ),
            exit = slideOutHorizontally(targetOffsetX = { -it })
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.76f)
                    .widthIn(min = 250.dp, max = 330.dp)
                    .shadow(
                        elevation = 20.dp,
                        shape = RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp),
                        ambientColor = ext.underglowPrimary,
                        spotColor = ext.cardShadowTint
                    )
                    .testTag("left_navigation_drawer"),
                color = if (ext.isDark) MaterialTheme.colorScheme.surface.copy(alpha = 0.98f) else Color(0xF5FFFFFF),
                border = BorderStroke(
                    width = 1.8.dp,
                    color = if (ext.isDark) ext.neonBorder.copy(alpha = 0.55f) else Color.White
                ),
                shape = RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp),
                shadowElevation = 0.dp
            ) {
                Box(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
                    SidebarNavigationList(
                        currentSection = currentSection,
                        dateText = dateText,
                        showCloseButton = true,
                        onSelectSection = {
                            onSelectSection(it)
                            onClose()
                        },
                        onClose = onClose
                    )
                }
            }
        }
    }
}

@Composable
private fun SidebarNavigationList(
    currentSection: AppSection,
    dateText: String,
    showCloseButton: Boolean,
    onSelectSection: (AppSection) -> Unit,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                KoolzzTeamIconBadge(size = 34.dp, cornerRadius = 10.dp)
                Column {
                    KoolzzBrandWordmark(fontSize = 17.sp)
                    Text(
                        text = dateText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            if (showCloseButton) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("drawer_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Menü schließen",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
        Spacer(Modifier.height(10.dp))

        val mainItems = listOf(
            Triple(AppSection.DASHBOARD, Icons.Default.Dashboard, MaterialTheme.colorScheme.primary),
            Triple(AppSection.CE_LERNORDNER, Icons.Default.FolderSpecial, WarningAmber),
            Triple(AppSection.FACHBUCH, Icons.AutoMirrored.Filled.MenuBook, MaterialTheme.colorScheme.primary),
            Triple(AppSection.DOCS_BLOCK, Icons.Default.EditNote, MaterialTheme.colorScheme.secondary),
            Triple(AppSection.HAUSAUFGABEN, Icons.Default.Assignment, WarningAmber),
            Triple(AppSection.LERNKARTEN, Icons.Default.Style, PinkAccent),
            Triple(AppSection.SCANNER, Icons.Default.DocumentScanner, EmeraldAccent),
            Triple(AppSection.STUNDENPLAN, Icons.Default.Schedule, SkyCyan),
            Triple(AppSection.PRESENTATIONS, Icons.Default.Slideshow, MaterialTheme.colorScheme.secondary),
            Triple(AppSection.GMAIL_ABGABE, Icons.Default.Email, OverdueRed),
            Triple(AppSection.WHATSAPP_FOKUS, Icons.Default.Chat, EmeraldAccent),
            Triple(AppSection.SCHULMODUS, Icons.Default.Lock, MaterialTheme.colorScheme.tertiary)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            mainItems.forEach { (section, icon, iconTint) ->
                DrawerNavItem(
                    label = section.label,
                    icon = icon,
                    iconTint = iconTint,
                    selected = currentSection == section,
                    onClick = { onSelectSection(section) }
                )
            }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
        Spacer(Modifier.height(8.dp))

        DrawerNavItem(
            label = "Geräteübersicht & Sync",
            icon = Icons.Default.Devices,
            iconTint = MaterialTheme.colorScheme.secondary,
            selected = currentSection == AppSection.GERAETE_SYNC,
            onClick = { onSelectSection(AppSection.GERAETE_SYNC) }
        )
        Spacer(Modifier.height(4.dp))
        DrawerNavItem(
            label = "Einstellungen & Design",
            icon = Icons.Default.Settings,
            iconTint = MaterialTheme.colorScheme.onSurfaceVariant,
            selected = currentSection == AppSection.EINSTELLUNGEN,
            onClick = { onSelectSection(AppSection.EINSTELLUNGEN) }
        )
    }
}

@Composable
private fun DrawerNavItem(
    label: String,
    icon: ImageVector,
    iconTint: Color,
    selected: Boolean,
    onClick: () -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val rowShape = RoundedCornerShape(12.dp)
    val rowBrush = if (selected) {
        Brush.verticalGradient(listOf(ext.primaryGradientStart, ext.primaryGradientEnd))
    } else {
        Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .then(
                if (selected) {
                    Modifier.shadow(
                        elevation = 8.dp,
                        shape = rowShape,
                        ambientColor = ext.underglowPrimary,
                        spotColor = ext.cardShadowTint
                    )
                } else Modifier
            )
            .clip(rowShape)
            .clickable(onClick = onClick),
        color = Color.Transparent,
        border = if (selected) BorderStroke(1.4.dp, ext.primaryDeepBorder) else null,
        shape = rowShape
    ) {
        Row(
            modifier = Modifier
                .background(rowBrush)
                .padding(horizontal = 10.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (selected) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color.White.copy(alpha = 0.22f),
                    border = BorderStroke(1.2.dp, Color.White.copy(alpha = 0.40f)),
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            } else {
                Skoolzz3DIconBadgeTile(
                    icon = icon,
                    iconTint = iconTint,
                    glowColor = iconTint,
                    size = 32.dp,
                    cornerRadius = 10.dp,
                    iconSize = 18.dp,
                    contentDescription = label
                )
            }
            Spacer(Modifier.width(10.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun SkoolzzOsAppIcon(
    icon: ImageVector,
    topColor: Color,
    bottomColor: Color,
    glowColor: Color,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    cornerRadius: Dp = 17.dp,
    iconSize: Dp = 28.dp,
    iconTint: Color = Color.White,
    selected: Boolean = false,
    badgeText: String? = null
) {
    val tileShape = RoundedCornerShape(cornerRadius)
    Box(modifier = modifier.size(size)) {
        Surface(
            shape = tileShape,
            color = Color.Transparent,
            border = BorderStroke(
                width = if (selected) 2.2.dp else 1.5.dp,
                color = if (selected) Color.White else Color.White.copy(alpha = 0.72f)
            ),
            modifier = Modifier
                .fillMaxSize()
                .shadow(
                    elevation = if (selected) 14.dp else 9.dp,
                    shape = tileShape,
                    ambientColor = glowColor.copy(alpha = 0.65f),
                    spotColor = bottomColor.copy(alpha = 0.85f)
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(topColor, bottomColor))),
                contentAlignment = Alignment.Center
            ) {
                // Glossy top specular lip like modern tablet OS app icons
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(size * 0.44f)
                        .align(Alignment.TopCenter)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = 0.30f), Color.Transparent)
                            )
                        )
                )
                Icon(
                    imageVector = icon,
                    contentDescription = contentDescription,
                    tint = iconTint,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
        if (!badgeText.isNullOrBlank()) {
            Surface(
                shape = CircleShape,
                color = PinkAccent,
                border = BorderStroke(1.5.dp, Color.White),
                shadowElevation = 4.dp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 4.dp, y = (-4).dp)
                    .size(20.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

data class OsAppLaunchEntry(
    val title: String,
    val subtitle: String,
    val section: AppSection,
    val icon: ImageVector,
    val topColor: Color,
    val bottomColor: Color,
    val glowColor: Color,
    val badge: String? = null,
    val specialKey: String? = null
)

val SkoolzzOsAppsList: List<OsAppLaunchEntry> = listOf(
    OsAppLaunchEntry(
        title = "Fachbuch",
        subtitle = "Reader & Lernseiten",
        section = AppSection.FACHBUCH,
        icon = Icons.AutoMirrored.Filled.MenuBook,
        topColor = Color(0xFF2563EB),
        bottomColor = Color(0xFF1D4ED8),
        glowColor = Color(0xFF3B82F6)
    ),
    OsAppLaunchEntry(
        title = "CE-Ordner",
        subtitle = "Lernfelder & Mappen",
        section = AppSection.CE_LERNORDNER,
        icon = Icons.Default.FolderSpecial,
        topColor = Color(0xFFF59E0B),
        bottomColor = Color(0xFFD97706),
        glowColor = WarningAmber
    ),
    OsAppLaunchEntry(
        title = "Collegeblock",
        subtitle = "Liniert • Stift & KI",
        section = AppSection.DOCS_BLOCK,
        icon = Icons.Default.EditNote,
        topColor = Color(0xFF14B8A6),
        bottomColor = Color(0xFF0F766E),
        glowColor = TurquoiseGlow
    ),
    OsAppLaunchEntry(
        title = "Hausaufgaben",
        subtitle = "Offen, Erledigt & Abgabe",
        section = AppSection.HAUSAUFGABEN,
        icon = Icons.Default.Assignment,
        topColor = Color(0xFFF97316),
        bottomColor = Color(0xFFEA580C),
        glowColor = WarningAmber
    ),
    OsAppLaunchEntry(
        title = "KI-Lernkarten",
        subtitle = "SRS Decks & Generator",
        section = AppSection.LERNKARTEN,
        icon = Icons.Default.Style,
        topColor = Color(0xFFA855F7),
        bottomColor = Color(0xFF7E22CE),
        glowColor = PinkAccent
    ),
    OsAppLaunchEntry(
        title = "Stundenplan",
        subtitle = "Schultag & KI-Import",
        section = AppSection.STUNDENPLAN,
        icon = Icons.Default.CalendarToday,
        topColor = Color(0xFF38BDF8),
        bottomColor = Color(0xFF0284C7),
        glowColor = SkyCyan
    ),
    OsAppLaunchEntry(
        title = "Scanner",
        subtitle = "Kamera, OCR & Vault",
        section = AppSection.SCANNER,
        icon = Icons.Default.DocumentScanner,
        topColor = Color(0xFF10B981),
        bottomColor = Color(0xFF047857),
        glowColor = TurquoiseGlow
    ),
    OsAppLaunchEntry(
        title = "KI-Folien",
        subtitle = "Gruppenpräsentation",
        section = AppSection.PRESENTATIONS,
        icon = Icons.Default.Slideshow,
        topColor = Color(0xFF06B6D4),
        bottomColor = Color(0xFF0E7490),
        glowColor = SkyCyan
    ),
    OsAppLaunchEntry(
        title = "Gmail & Abgabe",
        subtitle = "Postfach & Lehrer-Mail",
        section = AppSection.GMAIL_ABGABE,
        icon = Icons.Default.Email,
        topColor = Color(0xFFEF4444),
        bottomColor = Color(0xFFB91C1C),
        glowColor = Color(0xFFEF4444)
    ),
    OsAppLaunchEntry(
        title = "WhatsApp",
        subtitle = "Fokus: 2 feste Chats",
        section = AppSection.WHATSAPP_FOKUS,
        icon = Icons.Default.Chat,
        topColor = Color(0xFF22C55E),
        bottomColor = Color(0xFF15803D),
        glowColor = Color(0xFF22C55E)
    ),
    OsAppLaunchEntry(
        title = "Schulmodus",
        subtitle = "Kiosk-Sperre & System",
        section = AppSection.SCHULMODUS,
        icon = Icons.Default.Lock,
        topColor = Color(0xFFEC4899),
        bottomColor = Color(0xFFBE185D),
        glowColor = PinkAccent
    ),
    OsAppLaunchEntry(
        title = "PIN & Schutz",
        subtitle = "4-stellige Sperre",
        section = AppSection.EINSTELLUNGEN,
        icon = Icons.Default.Key,
        topColor = Color(0xFF3B82F6),
        bottomColor = Color(0xFF1D4ED8),
        glowColor = Color(0xFF3B82F6),
        badge = "1",
        specialKey = "pin_schutz"
    ),
    OsAppLaunchEntry(
        title = "Smartwatch",
        subtitle = "Wear OS Spicker & QR",
        section = AppSection.GERAETE_SYNC,
        icon = Icons.Default.Watch,
        topColor = Color(0xFF0D9488),
        bottomColor = Color(0xFF115E59),
        glowColor = TurquoiseGlow,
        specialKey = "smartwatch"
    ),
    OsAppLaunchEntry(
        title = "Geräte & Sync",
        subtitle = "Uhr-APK, LAN & Cloud",
        section = AppSection.GERAETE_SYNC,
        icon = Icons.Default.Devices,
        topColor = Color(0xFF6366F1),
        bottomColor = Color(0xFF4338CA),
        glowColor = Color(0xFF6366F1)
    ),
    OsAppLaunchEntry(
        title = "Einstellungen",
        subtitle = "5 Designs & Datenschutz",
        section = AppSection.EINSTELLUNGEN,
        icon = Icons.Default.Settings,
        topColor = Color(0xFF475569),
        bottomColor = Color(0xFF1E293B),
        glowColor = Color(0xFF64748B)
    )
)

@Composable
fun SkoolzzGlassBottomDock(
    currentSection: AppSection,
    nowMillis: Long,
    is3dBookOpen: Boolean = false,
    onToggle3dBook: () -> Unit = {},
    onNavigate: (AppSection) -> Unit,
    onOpenAllApps: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val ext = LocalSkoolzzColors.current
    val cal = remember(nowMillis) { Calendar.getInstance().apply { timeInMillis = nowMillis } }
    val dayShort = remember(nowMillis) {
        when (cal.get(Calendar.DAY_OF_WEEK)) {
            Calendar.MONDAY -> "Mo"
            Calendar.TUESDAY -> "Di"
            Calendar.WEDNESDAY -> "Mi"
            Calendar.THURSDAY -> "Do"
            Calendar.FRIDAY -> "Fr"
            Calendar.SATURDAY -> "Sa"
            else -> "So"
        }
    }
    val dayNumber = cal.get(Calendar.DAY_OF_MONTH).toString()

    val dockShape = RoundedCornerShape(26.dp)
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 10.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        val isCompactDock = maxWidth < 430.dp
        val iconTileSize = if (isCompactDock) 40.dp else 44.dp
        val iconTileCorner = if (isCompactDock) 12.dp else 14.dp
        val innerGlyphSize = if (isCompactDock) 19.dp else 21.dp
        val dockGap = if (isCompactDock) 5.dp else 8.dp
        val dockPadH = if (isCompactDock) 8.dp else 12.dp

        Surface(
            modifier = Modifier
                .then(if (!ext.isDark) Modifier.skoolzzUnderglow(glowColor = ext.underglowPrimary, alpha = 0.30f) else Modifier)
                .shadow(
                    elevation = if (ext.isDark) 8.dp else 18.dp,
                    shape = dockShape,
                    ambientColor = ext.underglowPrimary,
                    spotColor = ext.cardShadowTint
                ),
            shape = dockShape,
            color = if (ext.isDark) ext.glassSurface.copy(alpha = 0.88f) else Color(0xE0FFFFFF),
            border = BorderStroke(
                width = if (ext.isDark) 1.4.dp else 2.dp,
                color = if (ext.isDark) ext.neonBorder.copy(alpha = 0.55f) else Color.White
            ),
            shadowElevation = 0.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = dockPadH, vertical = 7.dp),
                horizontalArrangement = Arrangement.spacedBy(dockGap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SkoolzzOsAppIcon(
                    icon = Icons.AutoMirrored.Filled.MenuBook,
                    topColor = ext.primaryGradientStart,
                    bottomColor = ext.primaryGradientEnd,
                    glowColor = ext.underglowPrimary,
                    contentDescription = "Fachbuch",
                    size = iconTileSize,
                    cornerRadius = iconTileCorner,
                    iconSize = innerGlyphSize,
                    selected = currentSection == AppSection.FACHBUCH,
                    modifier = Modifier
                        .clip(RoundedCornerShape(iconTileCorner))
                        .clickable { onNavigate(AppSection.FACHBUCH) }
                )
                SkoolzzOsAppIcon(
                    icon = Icons.Default.FolderSpecial,
                    topColor = Color(0xFFF59E0B),
                    bottomColor = Color(0xFFD97706),
                    glowColor = WarningAmber,
                    contentDescription = "CE-Ordner",
                    size = iconTileSize,
                    cornerRadius = iconTileCorner,
                    iconSize = innerGlyphSize,
                    selected = currentSection == AppSection.CE_LERNORDNER,
                    modifier = Modifier
                        .clip(RoundedCornerShape(iconTileCorner))
                        .clickable { onNavigate(AppSection.CE_LERNORDNER) }
                )
                SkoolzzOsAppIcon(
                    icon = Icons.Default.EditNote,
                    topColor = Color(0xFF14B8A6),
                    bottomColor = Color(0xFF0F766E),
                    glowColor = TurquoiseGlow,
                    contentDescription = "Collegeblock",
                    size = iconTileSize,
                    cornerRadius = iconTileCorner,
                    iconSize = innerGlyphSize,
                    selected = currentSection == AppSection.DOCS_BLOCK,
                    modifier = Modifier
                        .clip(RoundedCornerShape(iconTileCorner))
                        .clickable { onNavigate(AppSection.DOCS_BLOCK) }
                )
                val calSelected = currentSection == AppSection.STUNDENPLAN
                val tileShape = RoundedCornerShape(iconTileCorner)
                Surface(
                    shape = tileShape,
                    color = Color.Transparent,
                    border = BorderStroke(
                        width = if (calSelected) 2.2.dp else 1.5.dp,
                        color = if (calSelected) MaterialTheme.colorScheme.primary else Color.White
                    ),
                    modifier = Modifier
                        .size(iconTileSize)
                        .shadow(
                            elevation = if (calSelected) 12.dp else 8.dp,
                            shape = tileShape,
                            ambientColor = SkyCyan,
                            spotColor = SkyCyan
                        )
                        .clip(tileShape)
                        .clickable { onNavigate(AppSection.STUNDENPLAN) }
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.White),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Brush.horizontalGradient(listOf(Color(0xFF38BDF8), Color(0xFF0284C7))))
                                .padding(vertical = if (isCompactDock) 1.dp else 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = dayShort,
                                fontSize = if (isCompactDock) 9.sp else 11.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = dayNumber,
                                fontSize = if (isCompactDock) 12.sp else 13.sp,
                                color = Color(0xFF0F172A),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                SkoolzzOsAppIcon(
                    icon = Icons.Default.AutoStories,
                    topColor = ext.primaryGradientStart,
                    bottomColor = ext.primaryGradientEnd,
                    glowColor = MaterialTheme.colorScheme.primaryContainer,
                    contentDescription = "3D-Fachbuch Widget umschalten",
                    size = iconTileSize,
                    cornerRadius = iconTileCorner,
                    iconSize = innerGlyphSize,
                    selected = is3dBookOpen,
                    modifier = Modifier
                        .clip(RoundedCornerShape(iconTileCorner))
                        .clickable(onClick = onToggle3dBook)
                        .testTag("dock_3d_book_toggle")
                )
                SkoolzzOsAppIcon(
                    icon = Icons.Default.DocumentScanner,
                    topColor = Color(0xFF10B981),
                    bottomColor = Color(0xFF047857),
                    glowColor = TurquoiseGlow,
                    contentDescription = "Scanner",
                    size = iconTileSize,
                    cornerRadius = iconTileCorner,
                    iconSize = innerGlyphSize,
                    selected = currentSection == AppSection.SCANNER,
                    modifier = Modifier
                        .clip(RoundedCornerShape(iconTileCorner))
                        .clickable { onNavigate(AppSection.SCANNER) }
                )
                Box(
                    modifier = Modifier
                        .width(1.5.dp)
                        .height(if (isCompactDock) 24.dp else 30.dp)
                        .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
                )
                SkoolzzOsAppIcon(
                    icon = Icons.Default.Apps,
                    topColor = Color(0xFF334155),
                    bottomColor = Color(0xFF0F172A),
                    glowColor = MaterialTheme.colorScheme.primaryContainer,
                    contentDescription = "Alle Apps öffnen",
                    size = iconTileSize,
                    cornerRadius = iconTileCorner,
                    iconSize = if (isCompactDock) 19.dp else 22.dp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(iconTileCorner))
                        .clickable(onClick = onOpenAllApps)
                        .testTag("dock_all_apps_button")
                )
            }
        }
    }
}

@Composable
fun AllAppsLauncherOverlay(
    isOpen: Boolean,
    onSelectSection: (AppSection) -> Unit,
    onSpecialShortcut: (String) -> Unit = {},
    onClose: () -> Unit
) {
    val ext = LocalSkoolzzColors.current
    AnimatedVisibility(
        visible = isOpen,
        enter = fadeIn() + scaleIn(initialScale = 0.94f),
        exit = fadeOut() + scaleOut(targetScale = 0.96f)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(if (ext.isDark) Color(0xCC0B111E) else Color(0xB8DCE7F7))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onClose
                ),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .widthIn(max = 780.dp)
                    .padding(16.dp)
                    .shadow(
                        elevation = 24.dp,
                        shape = RoundedCornerShape(28.dp),
                        ambientColor = MaterialTheme.colorScheme.primaryContainer,
                        spotColor = MaterialTheme.colorScheme.primary
                    )
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {}
                    ),
                shape = RoundedCornerShape(28.dp),
                color = if (ext.isDark) ext.glassSurface.copy(alpha = 0.95f) else Color(0xF5FFFFFF),
                border = BorderStroke(2.dp, if (ext.isDark) ext.neonBorder.copy(alpha = 0.65f) else Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "\$koolZZ OS • ALLE APPS (15)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Eigenständige Werkzeuge & Apps",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        IconButton(
                            onClick = onClose,
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "App-Übersicht schließen")
                        }
                    }

                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 104.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.height(380.dp)
                    ) {
                        items(SkoolzzOsAppsList) { app ->
                            Column(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable {
                                        if (app.specialKey != null) {
                                            onSpecialShortcut(app.specialKey)
                                        } else {
                                            onSelectSection(app.section)
                                        }
                                        onClose()
                                    }
                                    .padding(vertical = 6.dp, horizontal = 4.dp)
                                    .testTag("os_launcher_app_${app.title}"),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                SkoolzzOsAppIcon(
                                    icon = app.icon,
                                    topColor = app.topColor,
                                    bottomColor = app.bottomColor,
                                    glowColor = app.glowColor,
                                    contentDescription = app.title,
                                    size = 62.dp,
                                    cornerRadius = 18.dp,
                                    iconSize = 29.dp,
                                    badgeText = app.badge
                                )
                                Text(
                                    text = app.title,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = app.subtitle,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DraggableMiniWindow(
    material: LearningMaterialEntity?,
    onClose: () -> Unit
) {
    if (material == null) return
    val ext = LocalSkoolzzColors.current
    var offsetX by remember(material.id) { mutableFloatStateOf(40f) }
    var offsetY by remember(material.id) { mutableFloatStateOf(140f) }

    Box(modifier = Modifier.fillMaxSize()) {
        Surface(
            modifier = Modifier
                .offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
                .widthIn(min = 248.dp, max = 340.dp)
                .shadow(
                    elevation = 18.dp,
                    shape = RoundedCornerShape(22.dp),
                    ambientColor = ext.underglowPrimary,
                    spotColor = ext.cardShadowTint
                )
                .pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        offsetX += dragAmount.x
                        offsetY += dragAmount.y
                    }
                },
            shape = RoundedCornerShape(22.dp),
            color = if (ext.isDark) MaterialTheme.colorScheme.surface.copy(alpha = 0.96f) else Color(0xFFFDFBF7),
            border = BorderStroke(
                1.8.dp,
                if (ext.isDark) MaterialTheme.colorScheme.primary.copy(alpha = 0.7f) else Color(0xFFE5DCBF)
            ),
            shadowElevation = 0.dp
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                    ) {
                        Text(
                            text = "Mini-Fenster • ${material.ceCode}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Mini-Fenster schließen", tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(18.dp))
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    text = material.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                Spacer(Modifier.height(6.dp))
                Text(
                    text = material.originalContent,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 6,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiAttachmentBar(
    attachments: List<AiAttachmentItem>,
    onAddAttachment: (AiAttachmentItem) -> Unit,
    onRemoveAttachment: (String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Foto oder Datei anhängen (KI liest direkt aus)"
) {
    val context = LocalContext.current
    val ext = LocalSkoolzzColors.current
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            val name = AiAttachmentHelper.queryDisplayName(context, uri)
            val mime = AiAttachmentHelper.queryMimeType(context, uri, name)
            onAddAttachment(AiAttachmentItem(displayName = name, mimeType = mime, uri = uri))
        }
    }

    val documentPickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            val name = AiAttachmentHelper.queryDisplayName(context, uri)
            val mime = AiAttachmentHelper.queryMimeType(context, uri, name)
            onAddAttachment(AiAttachmentItem(displayName = name, mimeType = mime, uri = uri))
        }
    }

    val takePictureLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        val uri = pendingCameraUri
        if (success && uri != null) {
            val bmp = AiAttachmentHelper.decodeScaledBitmapFromUri(context, uri)
            if (bmp != null) {
                onAddAttachment(
                    AiAttachmentItem(
                        displayName = "Kamera-Foto",
                        mimeType = "image/jpeg",
                        bitmap = bmp
                    )
                )
            }
        }
        pendingCameraUri = null
    }

    fun launchCameraCapture() {
        val dir = File(context.cacheDir, "ai_attachments").apply { mkdirs() }
        val file = File(dir, "capture_${System.currentTimeMillis()}.jpg")
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        pendingCameraUri = uri
        takePictureLauncher.launch(uri)
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            launchCameraCapture()
        }
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 5.dp,
                shape = RoundedCornerShape(14.dp),
                ambientColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f),
                spotColor = ext.cardShadowTint.copy(alpha = 0.20f)
            )
            .testTag("ai_attachment_bar"),
        shape = RoundedCornerShape(14.dp),
        color = if (ext.isDark) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f) else ext.wellTop.copy(alpha = 0.94f),
        border = BorderStroke(
            1.4.dp,
            if (ext.isDark) MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Bold
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Skoolzz3DSecondaryButton(
                    onClick = {
                        photoPickerLauncher.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 7.dp),
                    modifier = Modifier.testTag("attach_photo_button")
                ) {
                    Icon(Icons.Default.PhotoLibrary, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Foto", fontWeight = FontWeight.SemiBold)
                }

                Skoolzz3DSecondaryButton(
                    onClick = {
                        val hasPerm = ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                        if (hasPerm) {
                            launchCameraCapture()
                        } else {
                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    },
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 7.dp),
                    modifier = Modifier.testTag("attach_camera_button")
                ) {
                    Icon(Icons.Default.AddAPhoto, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Kamera", fontWeight = FontWeight.SemiBold)
                }

                Skoolzz3DSecondaryButton(
                    onClick = {
                        documentPickerLauncher.launch(
                            arrayOf(
                                "application/pdf",
                                "image/*",
                                "text/*",
                                "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                                "*/*"
                            )
                        )
                    },
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 7.dp),
                    modifier = Modifier.testTag("attach_file_button")
                ) {
                    Icon(Icons.Default.AttachFile, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Datei / PDF", fontWeight = FontWeight.SemiBold)
                }
            }

            if (attachments.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    attachments.forEach { item ->
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            border = BorderStroke(1.3.dp, Color.White),
                            shadowElevation = 4.dp
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 10.dp, end = 6.dp, top = 4.dp, bottom = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = item.displayName,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.widthIn(max = 170.dp)
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.72f),
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(CircleShape)
                                        .clickable { onRemoveAttachment(item.id) }
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Anhang ${item.displayName} entfernen",
                                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.size(12.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
