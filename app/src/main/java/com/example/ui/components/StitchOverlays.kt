package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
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
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Watch
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.preferences.UserSettingsState
import com.example.ui.AppSection
import com.example.ui.FloatingBookState
import com.example.ui.KiCompanionUiState
import com.example.ui.PokeballStealthState
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.KoolzzBrandEmerald
import com.example.ui.theme.KoolzzBrandPurple
import com.example.ui.theme.KoolzzBrandPurpleDeep
import com.example.ui.theme.KoolzzIntroCyan
import com.example.ui.theme.KoolzzOverlayDark
import com.example.ui.theme.LocalSkoolzzColors
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.SourceCodeProFamily
import com.example.ui.theme.SyneFamily
import com.example.ui.theme.WarningAmber
import android.graphics.Bitmap
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.style.TextAlign
import com.example.data.local.CeFolderEntity
import com.example.util.InstalledTabletApp
import com.example.util.PdfReaderHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.util.Locale
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.random.Random

private data class AodSpriteSpec(
    val name: String,
    @DrawableRes val drawableRes: Int,
    val accent: Color,
    val initialX: Float,
    val initialY: Float
)

private val AodCrewSpecs = listOf(
    AodSpriteSpec("Pflege-Stern", R.drawable.img_char_original, Color(0xFF2170E4), 0.10f, 0.72f),
    AodSpriteSpec("Feuerzeug", R.drawable.img_char_feuerzeug, Color(0xFFC2410C), 0.28f, 0.78f),
    AodSpriteSpec("Bud", R.drawable.img_char_bud, Color(0xFF15803D), 0.48f, 0.74f),
    AodSpriteSpec("Cone", R.drawable.img_char_cone, Color(0xFF0369A1), 0.68f, 0.79f),
    AodSpriteSpec("West Coast", R.drawable.img_char_westcoast, Color(0xFFB91C1C), 0.84f, 0.70f)
)

private val AodCrewQuotes = listOf(
    "Hey! Kurz verschnaufen?",
    "PFA 26.27b läuft rund!",
    "Vitalzeichen im Blick?",
    "Nach 10 Min sind wir da!",
    "Doppeltippen beendet AOD"
)

/**
 * Always-on-Display 5-Character Wii Crew Overlay:
 * Autonomous roaming, Wii pedestal base, gentle chill sway, glowing ember,
 * interactive tap speech bubbles, optional dim scrim, and double-tap exit.
 */
@Composable
fun AodCrewOverlay(
    enabled: Boolean,
    dimMode: Boolean,
    isAutoActivated: Boolean = false,
    onDoubleTapExit: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    if (!enabled) return
    val infinite = rememberInfiniteTransition(label = "aod_crew")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Restart),
        label = "aod_phase"
    )
    val smokeProgress by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing), RepeatMode.Restart),
        label = "smoke_wisp"
    )

    var activeQuoteIndex by remember { mutableIntStateOf(-1) }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .then(
                if (dimMode && onDoubleTapExit != null) {
                    Modifier.pointerInput(onDoubleTapExit) {
                        detectTapGestures(onDoubleTap = { onDoubleTapExit() })
                    }
                } else Modifier
            )
    ) {
        if (dimMode) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xBF020617))
            )
        }

        val density = LocalDensity.current
        val maxW = with(density) { maxWidth.toPx() }.coerceAtLeast(320f)
        val maxH = with(density) { maxHeight.toPx() }.coerceAtLeast(480f)

        AodCrewSpecs.forEachIndexed { idx, spec ->
            var normX by remember { mutableFloatStateOf(spec.initialX) }
            var normY by remember { mutableFloatStateOf(spec.initialY) }
            var isChilling by remember { mutableStateOf(idx % 2 == 0) }
            var facingRight by remember { mutableStateOf(idx % 2 == 0) }

            LaunchedEffect(idx) {
                val rnd = Random(idx * 917 + 42)
                delay((idx * 650).toLong())
                while (true) {
                    isChilling = !isChilling
                    if (!isChilling) {
                        val nextX = (0.06f + rnd.nextFloat() * 0.84f).coerceIn(0.06f, 0.88f)
                        val nextY = (0.18f + rnd.nextFloat() * 0.68f).coerceIn(0.18f, 0.84f)
                        facingRight = nextX >= normX
                        normX = nextX
                        normY = nextY
                    }
                    delay(2600L + rnd.nextInt(2200))
                }
            }

            val animX by animateFloatAsState(
                targetValue = normX * (maxW - 140f),
                animationSpec = tween(2200, easing = LinearEasing),
                label = "x_$idx"
            )
            val animY by animateFloatAsState(
                targetValue = normY * (maxH - 180f),
                animationSpec = tween(2200, easing = LinearEasing),
                label = "y_$idx"
            )

            val swayDeg = if (isChilling) sin(phase + idx) * 5f else cos(phase * 2f + idx) * 2.5f
            val bobY = sin(phase * 1.5f + idx) * 4f

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .offset { IntOffset(animX.roundToInt(), (animY + bobY).roundToInt()) }
                    .pointerInput(idx) {
                        detectDragGestures { change, drag ->
                            change.consume()
                            normX = ((normX * maxW + drag.x) / maxW).coerceIn(0.04f, 0.90f)
                            normY = ((normY * maxH + drag.y) / maxH).coerceIn(0.10f, 0.86f)
                        }
                    }
                    .pointerInput(idx, onDoubleTapExit) {
                        detectTapGestures(
                            onTap = { activeQuoteIndex = if (activeQuoteIndex == idx) -1 else idx },
                            onDoubleTap = { onDoubleTapExit?.invoke() }
                        )
                    }
            ) {
                if (activeQuoteIndex == idx) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xEA0F172A),
                        border = BorderStroke(1.dp, spec.accent),
                        modifier = Modifier.padding(bottom = 4.dp)
                    ) {
                        Text(
                            text = AodCrewQuotes[idx % AodCrewQuotes.size],
                            fontSize = 10.sp,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                // Smoke wisps & ember glow while chilling
                Box(modifier = Modifier.size(56.dp), contentAlignment = Alignment.Center) {
                    if (isChilling) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            repeat(3) { wisp ->
                                val p = (smokeProgress + wisp * 0.33f) % 1f
                                val wy = size.height * (0.35f - p * 0.38f)
                                val wx = size.width * 0.72f + sin(p * 6f + wisp) * 5f
                                drawCircle(
                                    color = (if (dimMode) Color(0xFF94A3B8) else Color.White).copy(alpha = (1f - p) * 0.55f),
                                    radius = 4f + p * 5f,
                                    center = Offset(wx, wy)
                                )
                            }
                            drawCircle(
                                color = Color(0xFFF97316).copy(alpha = 0.7f + 0.3f * sin(phase * 3f)),
                                radius = 4.5f,
                                center = Offset(size.width * 0.78f, size.height * 0.42f)
                            )
                        }
                    }
                    Surface(
                        shape = CircleShape,
                        color = if (dimMode) Color(0xCC0F172A) else Color.White.copy(alpha = 0.90f),
                        border = BorderStroke(1.8.dp, spec.accent.copy(alpha = 0.90f)),
                        modifier = Modifier
                            .size(44.dp)
                            .shadow(6.dp, CircleShape, ambientColor = spec.accent, spotColor = spec.accent)
                            .graphicsLayer {
                                rotationZ = swayDeg
                                scaleX = if (facingRight) 1f else -1f
                            }
                    ) {
                        Image(
                            painter = painterResource(id = spec.drawableRes),
                            contentDescription = "AOD Begleiter ${spec.name}",
                            contentScale = ContentScale.Crop
                        )
                    }
                }
                // Wii Disc Pedestal Base (.aod-wii-base)
                Box(
                    modifier = Modifier
                        .offset(y = (-4).dp)
                        .width(46.dp)
                        .height(10.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFF475569), Color(0xFF1E293B), Color(0xFF0F172A))
                            )
                        )
                        .shadow(4.dp, CircleShape)
                )
                Surface(
                    shape = CircleShape,
                    color = if (dimMode) Color(0xE60F172A) else Color(0xECFFFFFF),
                    border = BorderStroke(0.9.dp, spec.accent.copy(alpha = 0.55f))
                ) {
                    Text(
                        text = if (isChilling) "${spec.name} • Chill" else "${spec.name} • Aktiv",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (dimMode) Color.White else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                    )
                }
            }
        }

        if (onDoubleTapExit != null) {
            Surface(
                shape = CircleShape,
                color = Color(0xDB0F172A),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 14.dp)
                    .shadow(8.dp, CircleShape)
                    .pointerInput(onDoubleTapExit) {
                        detectTapGestures(onDoubleTap = { onDoubleTapExit() })
                    }
                    .testTag("aod_exit_hint_pill")
            ) {
                Text(
                    text = if (isAutoActivated) {
                        "Wii-Crew aktiv (10 Min. Inaktivität) • Doppeltippen zum Beenden"
                    } else {
                        "Wii-Crew AOD aktiv • Doppeltippen zum Beenden"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                )
            }
        }
    }
}

/**
 * Floating Draggable, Collapsible, Pinnable & Pinch-Zoomable 3D-Fachbuch Widget (top-right).
 * Renders real Cornelsen Pflegias textbook spreads or imported PDF pages as crisp image bitmaps.
 */
@Composable
fun Floating3dBookWidget(
    state: FloatingBookState,
    fachbuchPdfPath: String = "",
    fachbuchTotalPages: Int = 688,
    onSetExpanded: (Boolean) -> Unit,
    onTogglePin: () -> Unit,
    onStepSpread: (Int) -> Unit,
    onSetScale: (Float) -> Unit,
    onOpenFullReader: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalSkoolzzColors.current
    var dragOffsetX by remember { mutableFloatStateOf(0f) }
    var dragOffsetY by remember { mutableFloatStateOf(0f) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 62.dp, end = 14.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        if (!state.isExpanded) {
            Skoolzz3DSecondaryButton(
                onClick = { onSetExpanded(true) },
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier
                    .offset { IntOffset(dragOffsetX.roundToInt(), dragOffsetY.roundToInt()) }
                    .testTag("floating_3d_book_pill")
            ) {
                Icon(
                    imageVector = Icons.Default.AutoStories,
                    contentDescription = "3D-Fachbuch aufklappen",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "3D-Fachbuch",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        } else {
            val hasPdf = fachbuchPdfPath.isNotBlank()
            val maxSpread = if (hasPdf) {
                ((fachbuchTotalPages + 1) / 2 - 1).coerceAtLeast(0)
            } else {
                2
            }
            val safeSpread = state.spreadIndex.coerceIn(0, maxSpread)
            val leftPageNum = safeSpread * 2 + 1
            val rightPageNum = (safeSpread * 2 + 2).coerceAtMost(fachbuchTotalPages)

            var leftPdfBmp by remember(fachbuchPdfPath, safeSpread) { mutableStateOf<Bitmap?>(null) }
            var rightPdfBmp by remember(fachbuchPdfPath, safeSpread) { mutableStateOf<Bitmap?>(null) }

            LaunchedEffect(fachbuchPdfPath, safeSpread) {
                if (hasPdf) {
                    leftPdfBmp = withContext(Dispatchers.IO) {
                        PdfReaderHelper.renderPdfPage(fachbuchPdfPath, leftPageNum - 1, maxWidth = 760)
                    }
                    rightPdfBmp = if (rightPageNum > leftPageNum) {
                        withContext(Dispatchers.IO) {
                            PdfReaderHelper.renderPdfPage(fachbuchPdfPath, rightPageNum - 1, maxWidth = 760)
                        }
                    } else null
                } else {
                    leftPdfBmp = null
                    rightPdfBmp = null
                }
            }

            val spreadHeaderLabel = if (hasPdf) {
                if (rightPageNum > leftPageNum) "S. $leftPageNum–$rightPageNum / $fachbuchTotalPages" else "S. $leftPageNum / $fachbuchTotalPages"
            } else {
                when (safeSpread) {
                    0 -> "Cover & Fachbuch-Aufbau"
                    1 -> "Pflegias • Arbeiten mit dem Buch"
                    else -> "Pflegefachassistenz • S. 1–$fachbuchTotalPages"
                }
            }
            val zoomPct = (state.scale * 100).roundToInt()

            Surface(
                modifier = Modifier
                    .offset { IntOffset(dragOffsetX.roundToInt(), dragOffsetY.roundToInt()) }
                    .widthIn(min = 320.dp, max = 420.dp)
                    .graphicsLayer {
                        scaleX = state.scale
                        scaleY = state.scale
                        cameraDistance = 16f * density
                        rotationX = 4f
                    }
                    .shadow(20.dp, RoundedCornerShape(20.dp), ambientColor = MaterialTheme.colorScheme.primary, spotColor = PinkAccent)
                    .pointerInput(state.isPinned) {
                        if (!state.isPinned) {
                            detectDragGestures { change, dragAmount ->
                                change.consume()
                                dragOffsetX += dragAmount.x
                                dragOffsetY += dragAmount.y
                            }
                        }
                    }
                    .pointerInput(Unit) {
                        detectTransformGestures { _, _, zoom, _ ->
                            if (zoom != 1f) {
                                onSetScale((state.scale * zoom).coerceIn(1.0f, 2.4f))
                            }
                        }
                    }
                    .pointerInput(state.scale) {
                        detectTapGestures(
                            onDoubleTap = {
                                onSetScale(if (state.scale > 1.25f) 1.0f else 1.55f)
                            }
                        )
                    }
                    .testTag("floating_3d_book_panel"),
                shape = RoundedCornerShape(20.dp),
                color = if (ext.isDark) Color(0xF5121826) else Color(0xFAFFFFFF),
                border = BorderStroke(1.8.dp, Color(0xFFE5DCBF))
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Header Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.MenuBook, contentDescription = null, tint = PinkAccent, modifier = Modifier.size(16.dp))
                            Text(
                                text = spreadHeaderLabel,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.secondaryContainer) {
                                Text(
                                    text = "$zoomPct%",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                                )
                            }
                        }
                        Row {
                            IconButton(onClick = { onSetScale(if (state.scale > 1.3f) 1.0f else 1.5f) }, modifier = Modifier.size(28.dp)) {
                                Icon(Icons.Default.ZoomIn, contentDescription = "Zoom umschalten", modifier = Modifier.size(16.dp))
                            }
                            IconButton(onClick = onTogglePin, modifier = Modifier.size(28.dp)) {
                                Icon(
                                    Icons.Default.PushPin,
                                    contentDescription = "Anpinnen",
                                    tint = if (state.isPinned) PinkAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            IconButton(onClick = onOpenFullReader, modifier = Modifier.size(28.dp)) {
                                Icon(Icons.Default.Fullscreen, contentDescription = "Vollbild-Reader", modifier = Modifier.size(16.dp))
                            }
                            IconButton(onClick = { onSetExpanded(false) }, modifier = Modifier.size(28.dp)) {
                                Icon(Icons.Default.Close, contentDescription = "Minimieren", modifier = Modifier.size(16.dp))
                            }
                        }
                    }

                    // 2-Page Paper Bound Spread (#FFFFFF + #E5DCBF Spine Gutter) rendering real PDF/Pflegias bitmaps
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        border = BorderStroke(1.4.dp, Color(0xFFE5DCBF))
                    ) {
                        if (hasPdf) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(212.dp)
                                    .background(Color.White)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .padding(4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (leftPdfBmp != null) {
                                        Image(
                                            bitmap = leftPdfBmp!!.asImageBitmap(),
                                            contentDescription = "Fachbuch PDF-Seite $leftPageNum",
                                            contentScale = ContentScale.Fit,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    } else {
                                        Text("Seite $leftPageNum…", fontSize = 10.sp, color = Color(0xFF475569))
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .width(10.dp)
                                        .fillMaxHeight()
                                        .background(
                                            Brush.horizontalGradient(
                                                listOf(Color(0x00E5DCBF), Color(0xFFE5DCBF), Color(0x00E5DCBF))
                                            )
                                        )
                                )
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .padding(4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (rightPdfBmp != null) {
                                        Image(
                                            bitmap = rightPdfBmp!!.asImageBitmap(),
                                            contentDescription = "Fachbuch PDF-Seite $rightPageNum",
                                            contentScale = ContentScale.Fit,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    } else {
                                        Image(
                                            painter = painterResource(id = R.drawable.img_pflegias_spread),
                                            contentDescription = "Fachbuch Aufschlag",
                                            contentScale = ContentScale.Fit,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                }
                            }
                        } else {
                            when (safeSpread) {
                                0 -> Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(212.dp)
                                        .background(Color.White)
                                ) {
                                    Image(
                                        painter = painterResource(id = R.drawable.img_pflegias_cover),
                                        contentDescription = "Cornelsen Pflegias Cover",
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxHeight()
                                            .padding(4.dp)
                                    )
                                    Box(
                                        modifier = Modifier
                                            .width(10.dp)
                                            .fillMaxHeight()
                                            .background(
                                                Brush.horizontalGradient(
                                                    listOf(Color(0x00E5DCBF), Color(0xFFE5DCBF), Color(0x00E5DCBF))
                                                )
                                            )
                                    )
                                    Image(
                                        painter = painterResource(id = R.drawable.img_pflegias_spread),
                                        contentDescription = "Cornelsen Pflegias Arbeiten mit diesem Fachbuch",
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxHeight()
                                            .padding(4.dp)
                                    )
                                }
                                1 -> Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(220.dp)
                                        .background(Color.White)
                                        .padding(4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(id = R.drawable.img_pflegias_spread),
                                        contentDescription = "Arbeiten mit diesem Fachbuch",
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                else -> Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(212.dp)
                                        .background(Color.White)
                                        .padding(8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Image(
                                            painter = painterResource(id = R.drawable.img_pflegias_cover),
                                            contentDescription = "Pflegias Fachkunde",
                                            contentScale = ContentScale.Fit,
                                            modifier = Modifier.height(145.dp)
                                        )
                                        Text(
                                            text = "Für alle 688 Originalseiten oben im Fachbuch-Reader als PDF importieren oder auf Vollbild tippen.",
                                            fontSize = 10.sp,
                                            color = Color(0xFF334155),
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Bottom Flip Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Skoolzz3DSecondaryButton(
                            onClick = { onStepSpread(-1) },
                            enabled = safeSpread > 0,
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Zurück", fontSize = 11.sp)
                        }
                        Skoolzz3DPrimaryButton(
                            onClick = onOpenFullReader,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 5.dp)
                        ) {
                            Text("Vollbild", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Skoolzz3DSecondaryButton(
                            onClick = { onStepSpread(1) },
                            enabled = safeSpread < maxSpread,
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text("Weiter", fontSize = 11.sp)
                            Spacer(Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(14.dp))
                        }
                    }
                }
            }
        }
    }
}

/**
 * Floating Pokéball Stealth Launcher + Installed Tablet App Selector.
 * Pre-fetches real launchable apps installed on the tablet/phone via PackageManager,
 * lets the user select & link one app once, and launches/plays that actual installed app.
 */
@Composable
fun PokeballStealthOverlay(
    isRunning: Boolean,
    linkedAppName: String,
    linkedPackageName: String = "",
    installedApps: List<InstalledTabletApp> = emptyList(),
    installedAppsLoaded: Boolean = true,
    state: PokeballStealthState,
    onTogglePokeball: () -> Unit,
    onRefreshApps: () -> Unit = {},
    onLinkAndStart: (appLabel: String, packageName: String) -> Unit,
    onLaunchLinkedNow: () -> Unit = {},
    onCloseSelectionOnly: () -> Unit,
    onResetLinkedApp: () -> Unit,
    onMinimize: () -> Unit,
    onStop: () -> Unit,
    onSimulateCrash: () -> Unit,
    modifier: Modifier = Modifier
) {
    val minStr = String.format(Locale.GERMAN, "%02d:%02d", state.elapsedSeconds / 60, state.elapsedSeconds % 60)
    var searchQuery by remember { mutableStateOf("") }
    var selectedPkg by remember(linkedPackageName, installedApps) {
        mutableStateOf(linkedPackageName.ifBlank { installedApps.firstOrNull()?.packageName.orEmpty() })
    }

    val filteredApps = remember(installedApps, searchQuery) {
        val q = searchQuery.trim()
        if (q.isEmpty()) installedApps
        else installedApps.filter {
            it.appLabel.contains(q, ignoreCase = true) ||
                it.packageName.contains(q, ignoreCase = true)
        }
    }
    val selectedApp = remember(installedApps, filteredApps, selectedPkg) {
        installedApps.firstOrNull { it.packageName == selectedPkg } ?: filteredApps.firstOrNull()
    }
    val linkedAppObj = remember(installedApps, linkedPackageName, linkedAppName) {
        installedApps.firstOrNull {
            (linkedPackageName.isNotBlank() && it.packageName == linkedPackageName) ||
                (linkedAppName.isNotBlank() && it.appLabel.equals(linkedAppName, ignoreCase = true))
        }
    }

    val pulseTransition = rememberInfiniteTransition(label = "pokeball_live_pulse")
    val liveDotAlpha by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.35f,
        animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing), RepeatMode.Reverse),
        label = "liveDotAlpha"
    )

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isCompactLayout = maxWidth < 600.dp
        val alignment = if (isCompactLayout) Alignment.BottomEnd else Alignment.BottomStart
        val outerPadding = if (isCompactLayout) {
            PaddingValues(end = 14.dp, bottom = 84.dp)
        } else {
            PaddingValues(start = 18.dp, bottom = 80.dp)
        }

        // Floating Pokéball Launcher Button
        Box(
            modifier = Modifier
                .align(alignment)
                .navigationBarsPadding()
                .padding(outerPadding)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(modifier = Modifier.size(48.dp)) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White,
                        border = BorderStroke(
                            2.dp,
                            if (isRunning && !state.isCrashed) Color.White else Color(0xFFCBD5E1)
                        ),
                        modifier = Modifier
                            .size(48.dp)
                            .shadow(
                                elevation = 12.dp,
                                shape = CircleShape,
                                ambientColor = if (isRunning && !state.isCrashed) Color(0xFFEF4444) else Color(0xFF475569),
                                spotColor = if (isRunning && !state.isCrashed) Color(0xFFEF4444) else Color(0xFF475569)
                            )
                            .clip(CircleShape)
                            .clickable(onClick = onTogglePokeball)
                            .testTag("floating_pokeball_button")
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val half = size.height / 2f
                            drawArc(
                                color = if (isRunning && !state.isCrashed) Color(0xFFDC2626) else Color(0xFF64748B),
                                startAngle = 180f,
                                sweepAngle = 180f,
                                useCenter = true
                            )
                            drawArc(
                                color = if (isRunning && !state.isCrashed) Color(0xFFF8FAFC) else Color(0xFFE2E8F0),
                                startAngle = 0f,
                                sweepAngle = 180f,
                                useCenter = true
                            )
                            drawCircle(
                                color = Color.White.copy(alpha = 0.44f),
                                radius = size.width * 0.13f,
                                center = Offset(size.width * 0.34f, size.height * 0.26f)
                            )
                            drawLine(
                                color = Color(0xFF1E293B),
                                start = Offset(0f, half),
                                end = Offset(size.width, half),
                                strokeWidth = 4.8f
                            )
                            drawCircle(
                                color = Color(0xFF1E293B),
                                radius = size.width * 0.22f,
                                center = center
                            )
                            drawCircle(
                                color = Color.White,
                                radius = size.width * 0.14f,
                                center = center
                            )
                        }
                    }

                    // Pulsing emerald green live badge dot when linked & active
                    if (isRunning && !state.isCrashed) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = 1.dp, y = (-1).dp)
                                .size(14.dp)
                                .shadow(4.dp, CircleShape)
                                .background(Color(0xFF34D399).copy(alpha = liveDotAlpha), CircleShape)
                                .border(2.dp, Color.White, CircleShape)
                                .testTag("pokeball_live_dot")
                        )
                    }
                }

                if (!isCompactLayout && isRunning && !state.isWindowOpen && !state.isCrashed) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xE6081226),
                        border = BorderStroke(1.dp, Color(0xFF34D399).copy(alpha = 0.7f))
                    ) {
                        Text(
                            text = "${linkedAppName.ifBlank { "App" }} • $minStr",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = SourceCodeProFamily,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        // Fullscreen Installed App Picker / Real Tablet App Launcher Overlay (#081226)
        AnimatedVisibility(
            visible = state.isWindowOpen,
            enter = fadeIn() + scaleIn(initialScale = 0.96f),
            exit = fadeOut() + scaleOut(targetScale = 0.96f)
        ) {
            BackHandler {
                if (linkedAppName.isNotBlank()) onMinimize() else onCloseSelectionOnly()
            }

            val overlayScrollState = rememberScrollState()
            LaunchedEffect(linkedAppName, state.isWindowOpen) {
                if (state.isWindowOpen) {
                    overlayScrollState.scrollTo(0)
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF081226))
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .testTag("pokeball_stealth_window"),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 520.dp)
                        .fillMaxSize()
                        .verticalScroll(overlayScrollState)
                        .padding(horizontal = 18.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    if (linkedAppName.isBlank()) {
                        // Ansicht 1: Einmalige Auswahl einer bereits auf dem Tablet installierten App
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    PokeballMiniEmblem(size = 32.dp)
                                    Column {
                                        Text(
                                            text = "EINMALIGE EINRICHTUNG",
                                            fontFamily = SourceCodeProFamily,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF34D399)
                                        )
                                        Text(
                                            text = "Installierte Tablet-App verknüpfen",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = onCloseSelectionOnly,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("pokeball_close_selection_button")
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color.White.copy(alpha = 0.10f),
                                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f)),
                                        modifier = Modifier.size(36.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(Icons.Default.Close, contentDescription = "Abbrechen", tint = Color.White, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                }
                            }

                            Text(
                                text = "Wähle eine App, die bereits auf deinem Tablet/Handy installiert ist. Der Pokéball startet genau diese echte App direkt im Vollbild und gibt sie auch im Schulmodus frei.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFCBD5E1)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Skoolzz3DTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    placeholder = "Installierte App suchen…",
                                    leadingIcon = {
                                        Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF94A3B8))
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("pokeball_app_search")
                                )
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color.White.copy(alpha = 0.10f),
                                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f)),
                                    modifier = Modifier
                                        .defaultMinSize(minHeight = 48.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable(onClick = onRefreshApps)
                                        .testTag("pokeball_refresh_apps_button")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(Icons.Default.Refresh, contentDescription = "Apps neu laden", tint = Color(0xFF34D399), modifier = Modifier.size(18.dp))
                                    }
                                }
                            }

                            if (!installedAppsLoaded) {
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = Color.White.copy(alpha = 0.06f),
                                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        CircularProgressIndicator(
                                            color = Color(0xFF34D399),
                                            modifier = Modifier.size(24.dp),
                                            strokeWidth = 2.5.dp
                                        )
                                        Text(
                                            text = "Lade installierte Apps vom Tablet…",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color.White
                                        )
                                    }
                                }
                            } else if (filteredApps.isEmpty()) {
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = Color.White.copy(alpha = 0.06f),
                                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = if (installedApps.isEmpty()) {
                                                "Keine weiteren startbaren Apps auf diesem Gerät gefunden"
                                            } else {
                                                "Keine App passend zu „$searchQuery“ gefunden"
                                            },
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "Installiere zuerst deine gewünschte App auf dem Tablet und tippe dann auf „Aktualisieren“.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFFCBD5E1)
                                        )
                                    }
                                }
                            } else {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    filteredApps.forEach { app ->
                                        val isSelected = selectedApp?.packageName == app.packageName
                                        Surface(
                                            shape = RoundedCornerShape(16.dp),
                                            color = if (isSelected) Color(0x2610B981) else Color.White.copy(alpha = 0.06f),
                                            border = BorderStroke(
                                                width = if (isSelected) 2.dp else 1.dp,
                                                color = if (isSelected) Color(0xFF34D399) else Color.White.copy(alpha = 0.16f)
                                            ),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(16.dp))
                                                .clickable { selectedPkg = app.packageName }
                                                .testTag("pokeball_option_${app.packageName}")
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(12.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                                    modifier = Modifier.weight(1f)
                                                ) {
                                                    Surface(
                                                        shape = RoundedCornerShape(12.dp),
                                                        color = Color.White.copy(alpha = 0.12f),
                                                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                                                        modifier = Modifier.size(42.dp)
                                                    ) {
                                                        if (app.iconBitmap != null) {
                                                            Image(
                                                                bitmap = app.iconBitmap.asImageBitmap(),
                                                                contentDescription = app.appLabel,
                                                                contentScale = ContentScale.Crop,
                                                                modifier = Modifier.fillMaxSize().padding(3.dp).clip(RoundedCornerShape(9.dp))
                                                            )
                                                        } else {
                                                            Box(contentAlignment = Alignment.Center) {
                                                                Text(
                                                                    text = app.appLabel.take(1).uppercase(),
                                                                    fontWeight = FontWeight.ExtraBold,
                                                                    color = Color(0xFF34D399),
                                                                    fontSize = 18.sp
                                                                )
                                                            }
                                                        }
                                                    }
                                                    Column(modifier = Modifier.weight(1f)) {
                                                        Text(
                                                            text = app.appLabel,
                                                            style = MaterialTheme.typography.titleSmall,
                                                            fontWeight = FontWeight.Bold,
                                                            color = Color.White,
                                                            maxLines = 1,
                                                            overflow = TextOverflow.Ellipsis
                                                        )
                                                        Text(
                                                            text = app.packageName,
                                                            fontFamily = SourceCodeProFamily,
                                                            fontSize = 11.sp,
                                                            color = if (isSelected) Color(0xFFA7F3D0) else Color(0xFF94A3B8),
                                                            maxLines = 1,
                                                            overflow = TextOverflow.Ellipsis
                                                        )
                                                    }
                                                }
                                                Icon(
                                                    imageVector = if (isSelected) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                                                    contentDescription = if (isSelected) "Ausgewählt" else "Auswählen",
                                                    tint = if (isSelected) Color(0xFF34D399) else Color.White.copy(alpha = 0.35f)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(18.dp))

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = Color.Transparent,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .defaultMinSize(minHeight = 48.dp)
                                    .shadow(10.dp, CircleShape, ambientColor = Color(0xFF10B981))
                                    .clip(CircleShape)
                                    .clickable(enabled = selectedApp != null) {
                                        selectedApp?.let { onLinkAndStart(it.appLabel, it.packageName) }
                                    }
                                    .testTag("pokeball_confirm_link_button")
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            if (selectedApp != null) {
                                                Brush.horizontalGradient(listOf(Color(0xFF10B981), Color(0xFF14B8A6)))
                                            } else {
                                                Brush.horizontalGradient(listOf(Color(0xFF334155), Color(0xFF1E293B)))
                                            }
                                        )
                                        .padding(vertical = 14.dp, horizontal = 18.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = if (selectedApp != null) {
                                            "Mit „${selectedApp.appLabel}“ verknüpfen & starten"
                                        } else {
                                            "Bitte installierte Tablet-App wählen"
                                        },
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            Text(
                                text = "${installedApps.size} installierte Apps auf dem Gerät erkannt.",
                                fontFamily = SourceCodeProFamily,
                                fontSize = 11.sp,
                                color = Color(0xFF94A3B8)
                            )
                        }
                    } else {
                        // Ansicht 2: Verknüpfte echte Tablet-App Steuerung
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    if (linkedAppObj?.iconBitmap != null) {
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            border = BorderStroke(1.4.dp, Color(0xFF34D399)),
                                            modifier = Modifier.size(34.dp)
                                        ) {
                                            Image(
                                                bitmap = linkedAppObj.iconBitmap.asImageBitmap(),
                                                contentDescription = linkedAppName,
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier.fillMaxSize()
                                            )
                                        }
                                    } else {
                                        PokeballMiniEmblem(size = 30.dp)
                                    }
                                    Column {
                                        Text(
                                            text = linkedAppName,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(7.dp)
                                                    .clip(CircleShape)
                                                    .background(Color(0xFF34D399).copy(alpha = liveDotAlpha))
                                            )
                                            Text(
                                                text = "Verknüpfte Tablet-App bereit • $minStr",
                                                fontFamily = SourceCodeProFamily,
                                                fontSize = 10.sp,
                                                color = Color(0xFF34D399)
                                            )
                                        }
                                    }
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color.White.copy(alpha = 0.14f),
                                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                                        modifier = Modifier
                                            .defaultMinSize(minHeight = 40.dp)
                                            .clip(CircleShape)
                                            .clickable(onClick = onMinimize)
                                            .testTag("pokeball_minimize_button")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(Icons.Default.Remove, contentDescription = null, tint = Color.White, modifier = Modifier.size(15.dp))
                                            Text("Minimieren", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                                        }
                                    }
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0x33F43F5E),
                                        border = BorderStroke(1.dp, Color(0x66FB7185)),
                                        modifier = Modifier
                                            .defaultMinSize(minHeight = 40.dp)
                                            .clip(CircleShape)
                                            .clickable(onClick = onStop)
                                            .testTag("pokeball_stop_button")
                                    ) {
                                        Box(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("Beenden", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFFFECDD3))
                                        }
                                    }
                                }
                            }

                            // Real Installed App Launch Card
                            Surface(
                                shape = RoundedCornerShape(24.dp),
                                color = Color.Transparent,
                                border = BorderStroke(1.4.dp, Color(0x4D34D399)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .shadow(16.dp, RoundedCornerShape(24.dp), ambientColor = Color(0xFF10B981))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(Color(0xFF102A43), Color(0xFF0D2238), Color(0xFF081526))
                                            )
                                        )
                                        .padding(20.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(14.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(22.dp),
                                        color = Color.White.copy(alpha = 0.12f),
                                        border = BorderStroke(2.dp, Color(0x9934D399)),
                                        modifier = Modifier.size(88.dp)
                                    ) {
                                        if (linkedAppObj?.iconBitmap != null) {
                                            Image(
                                                bitmap = linkedAppObj.iconBitmap.asImageBitmap(),
                                                contentDescription = linkedAppName,
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier.fillMaxSize().padding(6.dp).clip(RoundedCornerShape(16.dp))
                                            )
                                        } else {
                                            Box(contentAlignment = Alignment.Center) {
                                                PokeballMiniEmblem(size = 44.dp)
                                            }
                                        }
                                    }

                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = linkedAppName,
                                            style = MaterialTheme.typography.headlineSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            textAlign = TextAlign.Center
                                        )
                                        if (linkedPackageName.isNotBlank()) {
                                            Text(
                                                text = linkedPackageName,
                                                fontFamily = SourceCodeProFamily,
                                                fontSize = 11.sp,
                                                color = Color(0xFF7DD3FC)
                                            )
                                        }
                                    }

                                    Surface(
                                        shape = CircleShape,
                                        color = Color.Transparent,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .defaultMinSize(minHeight = 48.dp)
                                            .shadow(10.dp, CircleShape, ambientColor = Color(0xFF10B981))
                                            .clip(CircleShape)
                                            .clickable(onClick = onLaunchLinkedNow)
                                            .testTag("pokeball_launch_now_button")
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(Brush.horizontalGradient(listOf(Color(0xFF10B981), Color(0xFF059669))))
                                                .padding(horizontal = 24.dp, vertical = 13.dp),
                                            horizontalArrangement = Arrangement.Center,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                                            Spacer(Modifier.width(8.dp))
                                            Text("App jetzt starten & spielen", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                        }
                                    }

                                    Text(
                                        text = state.feedbackText.ifBlank { "Im Schulmodus-Whitelist freigegeben • Tippe zum direkten Starten." },
                                        fontFamily = SourceCodeProFamily,
                                        fontSize = 11.sp,
                                        color = Color(0xFF6EE7B7),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        // Footer Hinweis + App wechseln
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Diese App wird nativ auf dem Tablet geöffnet. Beim Wechseln zurück bleibt \$koolZZ.HS im Pokéball-Modus aktiv.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF94A3B8),
                                textAlign = TextAlign.Center
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                TextButton(
                                    onClick = onResetLinkedApp,
                                    modifier = Modifier.testTag("pokeball_reset_link_button")
                                ) {
                                    Text(
                                        text = "Andere Tablet-App wählen",
                                        fontFamily = SourceCodeProFamily,
                                        fontSize = 11.sp,
                                        color = Color(0xFF7DD3FC)
                                    )
                                }
                                TextButton(
                                    onClick = onSimulateCrash,
                                    modifier = Modifier.testTag("pokeball_crash_button")
                                ) {
                                    Text(
                                        text = "Session zurücksetzen",
                                        fontFamily = SourceCodeProFamily,
                                        fontSize = 11.sp,
                                        color = Color(0xFFFDA4AF)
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

@Composable
private fun PokeballMiniEmblem(size: androidx.compose.ui.unit.Dp) {
    Surface(
        shape = CircleShape,
        color = Color.White,
        border = BorderStroke(1.6.dp, Color.White),
        modifier = Modifier.size(size)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val half = this.size.height / 2f
            drawArc(
                color = Color(0xFFDC2626),
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = true
            )
            drawLine(
                color = Color(0xFF1E293B),
                start = Offset(0f, half),
                end = Offset(this.size.width, half),
                strokeWidth = 3.2f
            )
            drawCircle(
                color = Color(0xFF1E293B),
                radius = this.size.width * 0.22f,
                center = center
            )
            drawCircle(
                color = Color.White,
                radius = this.size.width * 0.13f,
                center = center
            )
        }
    }
}

/**
 * Floating Draggable 3D-Character KI-Companion with speech bubble & contextual learning tools.
 */
@Composable
fun Ki3dCompanionOverlay(
    settings: UserSettingsState,
    state: KiCompanionUiState,
    onToggleMenu: (Boolean?) -> Unit,
    onAnalyzeCurrentScreen: () -> Unit,
    onSummarizeFocus: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onOpenPresentations: () -> Unit,
    onToggleTour: () -> Unit,
    onToggleClickTarget: () -> Unit,
    onToggleAodCrew: () -> Unit,
    onToggleAodDim: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (!settings.companionEnabled) return
    val ext = LocalSkoolzzColors.current
    val infinite = rememberInfiniteTransition(label = "ki_buddy")
    val floatY by infinite.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(tween(1800, easing = LinearEasing), RepeatMode.Reverse),
        label = "floatY"
    )

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val density = LocalDensity.current
        val maxW = with(density) { maxWidth.toPx() }.coerceAtLeast(320f)
        val maxH = with(density) { maxHeight.toPx() }.coerceAtLeast(480f)

        var posX by remember { mutableFloatStateOf(maxW - 110f) }
        var posY by remember { mutableFloatStateOf(maxH * 0.56f) }
        var facingLeft by remember { mutableStateOf(true) }

        LaunchedEffect(settings.companionTourEnabled) {
            if (!settings.companionTourEnabled) return@LaunchedEffect
            val waypoints = listOf(0.82f to 0.30f, 0.14f to 0.30f, 0.14f to 0.72f, 0.82f to 0.62f)
            var idx = 0
            while (settings.companionTourEnabled) {
                val (nx, ny) = waypoints[idx % waypoints.size]
                val nextX = (nx * maxW).coerceIn(24f, maxW - 104f)
                facingLeft = nextX < posX
                posX = nextX
                posY = (ny * maxH).coerceIn(90f, maxH - 170f)
                idx++
                delay(3000L)
            }
        }

        val animX by animateFloatAsState(posX, spring(stiffness = 180f), label = "bx")
        val animY by animateFloatAsState(posY, spring(stiffness = 180f), label = "by")

        // Optional Click-Target scrim when Click-Walk is enabled
        if (settings.companionClickTargetEnabled) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectTapGestures { offset ->
                            facingLeft = offset.x < posX
                            posX = offset.x.coerceIn(24f, maxW - 104f)
                            posY = offset.y.coerceIn(90f, maxH - 160f)
                        }
                    }
            )
        }

        Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier
                .offset { IntOffset(animX.roundToInt().coerceIn(8, (maxW - 100f).roundToInt()), (animY + floatY).roundToInt().coerceIn(72, (maxH - 150f).roundToInt())) }
        ) {
            // Speech bubble or action menu
            AnimatedVisibility(visible = state.isMenuOpen) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = if (ext.isDark) Color(0xF5111827) else Color(0xFAFFFFFF),
                    border = BorderStroke(1.6.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)),
                    modifier = Modifier
                        .width(248.dp)
                        .padding(bottom = 8.dp)
                        .shadow(16.dp, RoundedCornerShape(18.dp))
                        .testTag("ki_companion_menu")
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "KI-Begleiter • ${ext.characterName}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            IconButton(onClick = { onToggleMenu(false) }, modifier = Modifier.size(24.dp)) {
                                Icon(Icons.Default.Close, contentDescription = "Schließen", modifier = Modifier.size(15.dp))
                            }
                        }
                        Text(
                            text = state.speechText,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        HorizontalDivider()
                        Skoolzz3DPrimaryButton(
                            onClick = {
                                onAnalyzeCurrentScreen()
                                onToggleMenu(false)
                            },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Seite erkennen & prüfen", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        Skoolzz3DSecondaryButton(
                            onClick = {
                                onSummarizeFocus()
                                onToggleMenu(false)
                            },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Lernfokus zusammenfassen", fontSize = 11.sp)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            Skoolzz3DSecondaryButton(
                                onClick = {
                                    onOpenFlashcards()
                                    onToggleMenu(false)
                                },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 5.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Style, contentDescription = null, modifier = Modifier.size(13.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Karten", fontSize = 10.sp)
                            }
                            Skoolzz3DSecondaryButton(
                                onClick = {
                                    onOpenPresentations()
                                    onToggleMenu(false)
                                },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 5.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Slideshow, contentDescription = null, modifier = Modifier.size(13.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Folien", fontSize = 10.sp)
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            Skoolzz3DSecondaryButton(
                                onClick = onToggleTour,
                                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = if (settings.companionTourEnabled) "Rundgang: An" else "Rundgang",
                                    fontSize = 10.sp,
                                    color = if (settings.companionTourEnabled) EmeraldAccent else MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Skoolzz3DSecondaryButton(
                                onClick = onToggleClickTarget,
                                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = if (settings.companionClickTargetEnabled) "Ziel: An" else "Klick-Ziel",
                                    fontSize = 10.sp,
                                    color = if (settings.companionClickTargetEnabled) EmeraldAccent else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            Skoolzz3DSecondaryButton(
                                onClick = onToggleAodCrew,
                                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = if (settings.aodCrewEnabled) "AOD-Crew: An" else "AOD-Crew",
                                    fontSize = 10.sp,
                                    color = if (settings.aodCrewEnabled) EmeraldAccent else MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Skoolzz3DSecondaryButton(
                                onClick = onToggleAodDim,
                                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = if (settings.aodDimEnabled) "AOD-Dim: An" else "AOD-Dim",
                                    fontSize = 10.sp,
                                    color = if (settings.aodDimEnabled) WarningAmber else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // Draggable 3D Mascot Avatar Sprite
            Surface(
                shape = CircleShape,
                color = Color.White,
                border = BorderStroke(2.2.dp, MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .size(66.dp)
                    .shadow(14.dp, CircleShape, ambientColor = MaterialTheme.colorScheme.primary, spotColor = MaterialTheme.colorScheme.primaryContainer)
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            facingLeft = dragAmount.x < 0f
                            posX = (posX + dragAmount.x).coerceIn(16f, maxW - 96f)
                            posY = (posY + dragAmount.y).coerceIn(80f, maxH - 160f)
                        }
                    }
                    .clip(CircleShape)
                    .clickable { onToggleMenu(null) }
                    .testTag("ki_companion_sprite")
            ) {
                Image(
                    painter = painterResource(id = ext.characterDrawableRes),
                    contentDescription = "3D KI-Begleiter ${ext.characterName}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.graphicsLayer {
                        scaleX = if (facingLeft) -1f else 1f
                    }
                )
            }
        }
    }
}

@Composable
fun PinShieldPreviewDialog(
    settings: UserSettingsState,
    onNavigateSettings: () -> Unit,
    onNavigateSchoolMode: () -> Unit,
    onClose: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onClose,
        icon = { Icon(Icons.Default.Key, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                KoolzzBrandWordmark(fontSize = 14.sp)
                Text("PIN & Schulmodus-Schutz", fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                DepthWellSurface {
                    Text(
                        text = if (settings.isPinLockEnabled) "4-stellige App-PIN: Aktiv geschützt" else "4-stellige App-PIN: Noch nicht aktiviert",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Super-PUK Notfallcode (10 Min gültig) und Biometrie-Sperre schützen dein Kiosk-Profil.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = "Schulmodus-Status: ${if (settings.isSchoolModeActive) "Aktiv gesperrt" else "Normalbetrieb"}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                onClose()
                onNavigateSettings()
            }) { Text("PIN verwalten") }
        },
        dismissButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                TextButton(onClick = {
                    onClose()
                    onNavigateSchoolMode()
                }) { Text("Schulmodus") }
                TextButton(onClick = onClose) { Text("Schließen") }
            }
        }
    )
}

@Composable
fun WatchWearPreviewDialog(
    onOpenDeviceSync: () -> Unit,
    onClose: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onClose,
        icon = { Icon(Icons.Default.Watch, contentDescription = null, tint = MaterialTheme.colorScheme.secondary) },
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                KoolzzBrandWordmark(fontSize = 14.sp)
                Text("Smartwatch (Wear OS) Companion", fontWeight = FontWeight.Bold)
            }
        },
        text = {
            DepthWellSurface {
                Text("3-Tab Uhr-Oberfläche bereit:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("• Fach: Aktuelle Stunde & Pausen-Timer", style = MaterialTheme.typography.bodySmall)
                Text("• Spicker: Kompakte Normwerte & Notizen", style = MaterialTheme.typography.bodySmall)
                Text("• QR & Tasks: Endpunkt-Kopplung & Aufgaben", style = MaterialTheme.typography.bodySmall)
            }
        },
        confirmButton = {
            Button(onClick = {
                onClose()
                onOpenDeviceSync()
            }) { Text("Uhr koppeln & APK laden") }
        },
        dismissButton = {
            TextButton(onClick = onClose) { Text("Schließen") }
        }
    )
}

/**
 * Style 09: Liquid Smoke Trip Fullscreen Intro Overlay matching Stitch HTML `liquid-smoke-intro-overlay`.
 */
@Composable
fun LiquidSmokeIntroOverlay(
    visible: Boolean,
    replayToken: Int,
    onReplay: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (!visible) return
    val scale = remember(replayToken) { androidx.compose.animation.core.Animatable(1.14f) }
    val tilt = remember(replayToken) { androidx.compose.animation.core.Animatable(-2.2f) }
    val alpha = remember(replayToken) { androidx.compose.animation.core.Animatable(0f) }
    val wordOffsetY = remember(replayToken) { androidx.compose.animation.core.Animatable(26f) }

    LaunchedEffect(replayToken) {
        alpha.animateTo(1f, tween(850))
        scale.animateTo(1.0f, tween(1100))
        tilt.animateTo(0f, tween(1100))
        wordOffsetY.animateTo(0f, tween(650))
        delay(2200L)
        onClose()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(KoolzzOverlayDark)
            .testTag("liquid_smoke_intro_overlay"),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_skoolzz_logo),
            contentDescription = "\$koolZZ.HS 3D Team Intro",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    this.scaleX = scale.value
                    this.scaleY = scale.value
                    this.rotationZ = tilt.value
                    this.alpha = alpha.value * 0.78f
                }
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            KoolzzOverlayDark.copy(alpha = 0.42f),
                            KoolzzBrandPurple.copy(alpha = 0.22f),
                            KoolzzOverlayDark.copy(alpha = 0.88f)
                        )
                    )
                )
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .graphicsLayer {
                    translationY = wordOffsetY.value
                    this.alpha = alpha.value
                }
        ) {
            KoolzzBrandWordmark(
                fontSize = 36.sp,
                centerColor = Color.White
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "LERNWERKBANK • PFA 26.27B",
                style = MaterialTheme.typography.labelLarge,
                fontFamily = SourceCodeProFamily,
                color = KoolzzIntroCyan,
                letterSpacing = 2.4.sp
            )
        }
        Row(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Skoolzz3DSecondaryButton(
                onClick = onReplay,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                modifier = Modifier.testTag("intro_replay_button")
            ) {
                Text("↻ Replay", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
            }
            Skoolzz3DPrimaryButton(
                onClick = onClose,
                containerColor = KoolzzBrandPurpleDeep,
                topHighlightColor = KoolzzBrandPurple,
                bottomBevelColor = Color(0xFF6B21A8),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                modifier = Modifier.testTag("intro_close_button")
            ) {
                Text("Zum Dashboard →", style = MaterialTheme.typography.labelMedium, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

