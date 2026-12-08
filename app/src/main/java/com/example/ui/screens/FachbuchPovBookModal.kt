package com.example.ui.screens

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.preferences.AppThemeStyle
import com.example.ui.theme.LocalSkoolzzColors
import com.example.ui.theme.PinkAccent
import com.example.util.PdfReaderHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.absoluteValue

data class FachbuchUnitSpec(
    val number: Int,
    val ceCode: String,
    val title: String,
    val startPage: Int,
    val endPage: Int,
    val coreConcepts: List<String>,
    val practiceNote: String
)

object FachbuchCatalog {
    const val DEFAULT_TOTAL_PAGES = 688

    /**
     * Startet komplett leer (0 vorbefüllte CEs/Kapitel). Kapitel erscheinen ausschließlich,
     * sobald der Nutzer selbst Fächer/Mappen erstellt und ein CE samt Buchbereich festlegt.
     */
    val units: List<FachbuchUnitSpec> = emptyList()

    fun unitsFromFolders(folders: List<com.example.data.local.CeFolderEntity>): List<FachbuchUnitSpec> {
        return folders
            .sortedWith(compareBy({ it.startPage }, { it.createdAtMillis }))
            .mapIndexed { idx, f ->
                val safeStart = f.startPage.coerceAtLeast(1)
                val safeEnd = f.endPage.coerceAtLeast(safeStart)
                val displayTitle = f.chapterTitle.ifBlank { f.subjectName }
                val focus = listOfNotNull(
                    f.subjectName.takeIf { it.isNotBlank() && it != displayTitle },
                    displayTitle,
                    f.notes.takeIf { it.isNotBlank() }
                ).ifEmpty { listOf(displayTitle) }
                FachbuchUnitSpec(
                    number = idx + 1,
                    ceCode = f.ceCode,
                    title = displayTitle,
                    startPage = safeStart,
                    endPage = safeEnd,
                    coreConcepts = focus,
                    practiceNote = f.notes.ifBlank {
                        "Eigene Mappe „${f.subjectName}“ (${f.ceCode}) für Buchseiten $safeStart–$safeEnd."
                    }
                )
            }
    }

    fun unitForPage(
        page: Int,
        assignedUnits: List<FachbuchUnitSpec> = units
    ): FachbuchUnitSpec? {
        if (assignedUnits.isEmpty()) return null
        return assignedUnits.firstOrNull { page in it.startPage..it.endPage }
    }
}

/**
 * Realistische 2D-First-Person-Buchansicht (POV):
 * Startet IMMER beim Cover (Seite 0) und ermöglicht flüssiges Blättern bis Seite 688 (oder PDF-Seitenanzahl).
 */
@Composable
fun FachbuchPovBookModal(
    totalPages: Int,
    savedLastPage: Int,
    bookmarks: Set<Int>,
    pdfPath: String,
    ceFolders: List<com.example.data.local.CeFolderEntity> = emptyList(),
    onPageChanged: (Int) -> Unit,
    onToggleBookmark: (Int) -> Unit,
    onClose: () -> Unit
) {
    BackHandler { onClose() }

    val ext = LocalSkoolzzColors.current
    val bookAccent = if (ext.themeStyle == AppThemeStyle.WEST_COAST) Color(0xFFF87171) else ext.orbSecondary
    val assignedUnits = remember(ceFolders) { FachbuchCatalog.unitsFromFolders(ceFolders) }
    val clampedTotal = totalPages.coerceAtLeast(1)
    // Startet IMMER bei Cover (Seite 0)!
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { clampedTotal + 1 })
    val scope = rememberCoroutineScope()
    var jumpInput by remember { mutableStateOf("0") }

    LaunchedEffect(pagerState.currentPage) {
        jumpInput = pagerState.currentPage.toString()
        if (pagerState.currentPage > 0) {
            onPageChanged(pagerState.currentPage)
        }
    }

    val currentPage = pagerState.currentPage
    val isBookmarked = currentPage in bookmarks

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .testTag("fachbuch_pov_modal"),
        color = Color(0xFF07090E)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFF15202B), Color(0xFF07090E))
                    )
                )
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                // Top POV Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onClose,
                            modifier = Modifier.minimumInteractiveComponentSize().testTag("pov_close_button")
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Buch schließen", tint = Color.White)
                        }
                        Column {
                            Text(
                                text = if (currentPage == 0) "Cover • Seite 0 von $clampedTotal" else "Seite $currentPage von $clampedTotal",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = bookAccent
                            )
                            Text(
                                text = when {
                                    currentPage == 0 -> "Pflegefachassistent • 2D-POV-Ansicht"
                                    currentPage <= 8 -> "Inhaltsverzeichnis (${assignedUnits.size} zugeteilte CE)"
                                    else -> FachbuchCatalog.unitForPage(currentPage, assignedUnits)
                                        ?.let { "${it.ceCode} • ${it.title}" }
                                        ?: "Noch keinem CE zugeordnet"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF94A3B8)
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        if (savedLastPage in 1..clampedTotal && currentPage == 0) {
                            FilledTonalButton(
                                onClick = {
                                    scope.launch { pagerState.animateScrollToPage(savedLastPage) }
                                },
                                modifier = Modifier.testTag("pov_resume_last_page")
                            ) {
                                Text("S. $savedLastPage")
                            }
                        }
                        IconButton(
                            onClick = { onToggleBookmark(currentPage) },
                            modifier = Modifier.minimumInteractiveComponentSize().testTag("pov_bookmark_button")
                        ) {
                            Icon(
                                if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = "Lesezeichen setzen",
                                tint = if (isBookmarked) PinkAccent else bookAccent
                            )
                        }
                    }
                }

                // 2D POV Book Frame with Realistic Paper Edges + Page Curl Pager
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Underlying physical book edge & page stack depth
                    val leftStackFraction = (currentPage.toFloat() / clampedTotal.toFloat()).coerceIn(0f, 1f)
                    val rightStackFraction = (1f - leftStackFraction).coerceIn(0f, 1f)

                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val bookMarginX = 12.dp.toPx()
                        val bookMarginY = 8.dp.toPx()
                        // Leather hardcover rim
                        drawRoundRect(
                            color = Color(0xFF1E293B),
                            topLeft = Offset(bookMarginX - 6.dp.toPx(), bookMarginY - 4.dp.toPx()),
                            size = Size(size.width - (bookMarginX - 6.dp.toPx()) * 2f, size.height - (bookMarginY - 4.dp.toPx()) * 2f),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(20.dp.toPx())
                        )
                        // Left paper thickness stack
                        val leftThickness = (4.dp.toPx() + leftStackFraction * 12.dp.toPx())
                        drawRect(
                            color = Color(0xFFCBD5E1),
                            topLeft = Offset(bookMarginX - leftThickness / 2f, bookMarginY + 6.dp.toPx()),
                            size = Size(leftThickness, size.height - (bookMarginY + 6.dp.toPx()) * 2f)
                        )
                        // Right paper thickness stack
                        val rightThickness = (4.dp.toPx() + rightStackFraction * 12.dp.toPx())
                        drawRect(
                            color = Color(0xFFE2E8F0),
                            topLeft = Offset(size.width - bookMarginX - rightThickness / 2f, bookMarginY + 6.dp.toPx()),
                            size = Size(rightThickness, size.height - (bookMarginY + 6.dp.toPx()) * 2f)
                        )
                    }

                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                            .testTag("fachbuch_pov_pager")
                    ) { pageIdx ->
                        val pageOffset = ((pagerState.currentPage - pageIdx) + pagerState.currentPageOffsetFraction)
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    cameraDistance = 14f * density
                                    rotationY = (pageOffset * -28f).coerceIn(-35f, 35f)
                                    val scale = 1f - (pageOffset.absoluteValue * 0.06f).coerceAtMost(0.12f)
                                    scaleX = scale
                                    scaleY = scale
                                    alpha = (1f - pageOffset.absoluteValue * 0.25f).coerceIn(0.6f, 1f)
                                }
                        ) {
                            BookSheetContent(
                                pageIndex = pageIdx,
                                totalPages = clampedTotal,
                                pdfPath = pdfPath,
                                assignedUnits = assignedUnits,
                                isBookmarked = pageIdx in bookmarks,
                                onJumpToPage = { target ->
                                    scope.launch {
                                        pagerState.animateScrollToPage(target.coerceIn(0, clampedTotal))
                                    }
                                }
                            )
                        }
                    }

                    // Intuitive Left & Right Edge Tap Zones for effortless 2D POV flipping
                    Row(modifier = Modifier.fillMaxSize()) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(0.18f)
                                .clickable(enabled = currentPage > 0) {
                                    scope.launch { pagerState.animateScrollToPage((currentPage - 1).coerceAtLeast(0)) }
                                }
                                .testTag("pov_tap_prev")
                        )
                        Spacer(modifier = Modifier.weight(0.64f))
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(0.18f)
                                .clickable(enabled = currentPage < clampedTotal) {
                                    scope.launch { pagerState.animateScrollToPage((currentPage + 1).coerceAtMost(clampedTotal)) }
                                }
                                .testTag("pov_tap_next")
                        )
                    }
                }

                // Bottom Slider & Quick Page Jump Bar (0..688 / totalPages)
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xE6111622),
                    border = BorderStroke(1.dp, bookAccent.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            IconButton(
                                enabled = currentPage > 0,
                                onClick = { scope.launch { pagerState.animateScrollToPage(currentPage - 1) } }
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Vorherige Seite", tint = bookAccent)
                            }
                            Slider(
                                value = currentPage.toFloat(),
                                onValueChange = { v ->
                                    scope.launch { pagerState.scrollToPage(v.toInt().coerceIn(0, clampedTotal)) }
                                },
                                valueRange = 0f..clampedTotal.toFloat(),
                                modifier = Modifier.weight(1f).testTag("pov_page_slider"),
                                colors = SliderDefaults.colors(
                                    thumbColor = PinkAccent,
                                    activeTrackColor = bookAccent
                                )
                            )
                            IconButton(
                                enabled = currentPage < clampedTotal,
                                onClick = { scope.launch { pagerState.animateScrollToPage(currentPage + 1) } }
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Nächste Seite", tint = bookAccent)
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                OutlinedTextField(
                                    value = jumpInput,
                                    onValueChange = { jumpInput = it.filter(Char::isDigit).take(4) },
                                    label = { Text("Seite (0–$clampedTotal)") },
                                    singleLine = true,
                                    modifier = Modifier.width(130.dp)
                                )
                                Button(onClick = {
                                    val target = (jumpInput.toIntOrNull() ?: 0).coerceIn(0, clampedTotal)
                                    scope.launch { pagerState.animateScrollToPage(target) }
                                }) {
                                    Text("Blättern")
                                }
                            }
                            OutlinedButton(onClick = {
                                scope.launch { pagerState.animateScrollToPage(0) }
                            }) {
                                Text("Cover (S. 0)")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BookSheetContent(
    pageIndex: Int,
    totalPages: Int,
    pdfPath: String,
    assignedUnits: List<FachbuchUnitSpec>,
    isBookmarked: Boolean,
    onJumpToPage: (Int) -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val bookAccent = if (ext.themeStyle == AppThemeStyle.WEST_COAST) Color(0xFFF87171) else ext.orbSecondary
    if (pageIndex == 0) {
        // Seite 0: Echtes Cornelsen Pflegias Buchcover in klarer 2D-POV-Ansicht
        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp, topEnd = 18.dp, bottomEnd = 18.dp),
            color = Color.White,
            border = BorderStroke(2.dp, bookAccent.copy(alpha = 0.8f)),
            shadowElevation = 10.dp
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = R.drawable.img_pflegias_cover),
                    contentDescription = "Pflegias Fachkunde Pflegefachassistenz Cover Seite 0",
                    modifier = Modifier.fillMaxSize().padding(6.dp),
                    contentScale = ContentScale.Fit
                )
                // Left spine crease shadow
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(14.dp)
                        .background(Brush.horizontalGradient(listOf(Color(0x55000000), Color.Transparent)))
                )
                Surface(
                    color = Color(0xD90F172A),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, bookAccent.copy(alpha = 0.7f)),
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 12.dp)
                ) {
                    Text(
                        text = if (assignedUnits.isEmpty()) {
                            "SEITE 0 • BUCHCOVER • $totalPages SEITEN"
                        } else {
                            "SEITE 0 • $totalPages SEITEN • ${assignedUnits.size} EIGENE CE"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                Surface(
                    color = Color(0xCC0B0E14),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, ext.orbPrimary.copy(alpha = 0.6f)),
                    modifier = Modifier.align(Alignment.BottomCenter).padding(horizontal = 14.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "Zum Aufschlagen nach links wischen oder unten blättern (S. 0 – S. $totalPages).",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFE2E8F0),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
        return
    }

    // Seite 1..totalPages: Papierseite mit Buchfalz-Schatten & Zoom (echte PDF-Seite als Bild oder Pflegias-Innenseite)
    Surface(
        modifier = Modifier.fillMaxSize(),
        shape = RoundedCornerShape(topStart = 6.dp, bottomStart = 6.dp, topEnd = 16.dp, bottomEnd = 16.dp),
        color = Color(0xFFFDFBF7),
        border = BorderStroke(1.dp, Color(0xFFD6CFC2)),
        shadowElevation = 8.dp
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Subtle inner spine gradient giving 2D POV depth
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(20.dp)
                    .background(Brush.horizontalGradient(listOf(Color(0x33000000), Color.Transparent)))
            )

            if (pdfPath.isNotBlank()) {
                var pdfBmp by remember(pdfPath, pageIndex) { mutableStateOf<Bitmap?>(null) }
                var zoomScale by remember(pageIndex) { mutableFloatStateOf(1f) }
                var panX by remember(pageIndex) { mutableFloatStateOf(0f) }
                var panY by remember(pageIndex) { mutableFloatStateOf(0f) }
                LaunchedEffect(pdfPath, pageIndex) {
                    pdfBmp = withContext(Dispatchers.IO) {
                        PdfReaderHelper.renderPdfPage(pdfPath, pageIndex - 1, maxWidth = 1280)
                    }
                }
                Column(
                    modifier = Modifier.fillMaxSize().padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (pdfBmp != null) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.White)
                                .pointerInput(pageIndex) {
                                    detectTransformGestures { _, pan, zoom, _ ->
                                        val nextZoom = (zoomScale * zoom).coerceIn(1f, 3f)
                                        zoomScale = nextZoom
                                        if (nextZoom > 1.05f) {
                                            panX = (panX + pan.x).coerceIn(-500f, 500f)
                                            panY = (panY + pan.y).coerceIn(-700f, 700f)
                                        } else {
                                            panX = 0f
                                            panY = 0f
                                        }
                                    }
                                }
                                .pointerInput(pageIndex) {
                                    detectTapGestures(
                                        onDoubleTap = {
                                            if (zoomScale > 1.2f) {
                                                zoomScale = 1f; panX = 0f; panY = 0f
                                            } else {
                                                zoomScale = 2.1f
                                            }
                                        }
                                    )
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                bitmap = pdfBmp!!.asImageBitmap(),
                                contentDescription = "Fachbuch PDF-Seite $pageIndex",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .graphicsLayer {
                                        scaleX = zoomScale
                                        scaleY = zoomScale
                                        translationX = panX
                                        translationY = panY
                                    },
                                contentScale = ContentScale.Fit
                            )
                        }
                    } else {
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            Text("Lade PDF-Seite $pageIndex…", color = Color(0xFF334155))
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Seite $pageIndex / $totalPages • ${(zoomScale * 100).toInt()}%" + if (isBookmarked) " ★ Lesezeichen" else "",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFF475569)
                    )
                }
            } else if (pageIndex == 1) {
                var zoomScale by remember { mutableFloatStateOf(1f) }
                var panX by remember { mutableFloatStateOf(0f) }
                var panY by remember { mutableFloatStateOf(0f) }
                Column(
                    modifier = Modifier.fillMaxSize().padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White)
                            .pointerInput(Unit) {
                                detectTransformGestures { _, pan, zoom, _ ->
                                    val nextZoom = (zoomScale * zoom).coerceIn(1f, 3f)
                                    zoomScale = nextZoom
                                    if (nextZoom > 1.05f) {
                                        panX = (panX + pan.x).coerceIn(-500f, 500f)
                                        panY = (panY + pan.y).coerceIn(-700f, 700f)
                                    } else {
                                        panX = 0f; panY = 0f
                                    }
                                }
                            }
                            .pointerInput(Unit) {
                                detectTapGestures(
                                    onDoubleTap = {
                                        if (zoomScale > 1.2f) {
                                            zoomScale = 1f; panX = 0f; panY = 0f
                                        } else {
                                            zoomScale = 2.1f
                                        }
                                    }
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_pflegias_spread),
                            contentDescription = "Pflegias Fachkunde Aufbau – Arbeiten mit diesem Fachbuch",
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = zoomScale
                                    scaleY = zoomScale
                                    translationX = panX
                                    translationY = panY
                                },
                            contentScale = ContentScale.Fit
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Seite 1 / $totalPages • Arbeiten mit diesem Fachbuch (Doppeltippen zum Zoomen)",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF475569)
                    )
                }
            } else {
                // Vollständiger strukturierter Lehrbuchinhalt für Seiten 2..688
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 24.dp, end = 20.dp, top = 18.dp, bottom = 14.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val headerUnit = FachbuchCatalog.unitForPage(pageIndex, assignedUnits)
                            Text(
                                text = when {
                                    pageIndex <= 8 -> "INHALTSVERZEICHNIS (${assignedUnits.size} ZUGETEILTE CE)"
                                    headerUnit != null -> "${headerUnit.ceCode} • ${headerUnit.title.uppercase()}"
                                    else -> "FACHBUCH-SEITE $pageIndex (NOCH OHNE CE)"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0F766E)
                            )
                            if (isBookmarked) {
                                Icon(Icons.Default.Bookmark, contentDescription = "Lesezeichen", tint = PinkAccent, modifier = Modifier.size(18.dp))
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        HorizontalDivider(color = Color(0xFFCBD5E1))
                        Spacer(Modifier.height(12.dp))

                        if (pageIndex <= 8) {
                            Text(
                                text = "Inhaltsverzeichnis (S. 1–$totalPages)",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0F172A)
                            )
                            Spacer(Modifier.height(10.dp))
                            if (assignedUnits.isEmpty()) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFF0FDFA),
                                    border = BorderStroke(1.dp, Color(0xFF0D9488))
                                ) {
                                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(
                                            text = "Noch keine eigenen CEs oder Mappen angelegt (0)",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF0F766E)
                                        )
                                        Text(
                                            text = "Aktuell befindet sich nur dieses Fachbuch auf dem Tablet. Es sind vorab keine CE-Kapitel (CE 01, CE 02 …), Arbeitsblätter oder Ordner eingetragen.",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFF1E293B)
                                        )
                                        Text(
                                            text = "Erstelle unter „CE-Lernordner“ ein Fach bzw. eine Mappe und lege CE sowie Seitenbereich fest — nach dem Klick auf „Erstellen“ wird genau dieses Kapitel hier im Fachbuch zugeteilt.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFF475569)
                                        )
                                    }
                                }
                            } else {
                                assignedUnits.forEach { u ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(8.dp))
                                            .clickable { onJumpToPage(u.startPage) }
                                            .padding(vertical = 6.dp, horizontal = 4.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = "${u.number}. ${u.ceCode}: ${u.title}",
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color(0xFF1E293B),
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = "S. ${u.startPage}–${u.endPage}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = Color(0xFF0F766E)
                                        )
                                    }
                                }
                            }
                        } else {
                            val unit = FachbuchCatalog.unitForPage(pageIndex, assignedUnits)
                            if (unit == null) {
                                Text(
                                    text = "Buchseite $pageIndex – noch keinem CE zugeteilt",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0F172A)
                                )
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    text = "Dieser Seitenbereich ist noch keiner eigenen Mappe bzw. keinem CE zugeordnet. Sobald du im CE-Lernordner eine Mappe mit einem passenden Seitenbereich erstellst, wird diese Seite dem gewählten CE zugewiesen.",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF334155)
                                )
                            } else {
                                val pageOffsetInUnit = (pageIndex - unit.startPage).coerceAtLeast(0)
                                val subIndex = (pageOffsetInUnit / 10) + 1
                                val focusConcept = unit.coreConcepts[pageOffsetInUnit % unit.coreConcepts.size]

                                Text(
                                    text = "Kapitel ${unit.number}.${subIndex} (${unit.ceCode}) – $focusConcept",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0F172A)
                                )
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    text = "Zugewiesene Mappe: ${unit.ceCode} – ${unit.title} (Seitenbereich S. ${unit.startPage}–${unit.endPage}, aktuell Seite $pageIndex).",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF1E293B)
                                )
                                Spacer(Modifier.height(12.dp))
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFE6FFFA),
                                    border = BorderStroke(1.dp, Color(0xFF14B8A6))
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            text = "Mappen-Notiz (Seite $pageIndex)",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF0F766E)
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = unit.practiceNote,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFF134E4A)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Column {
                        HorizontalDivider(color = Color(0xFFE2E8F0))
                        Spacer(Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Fachbuch Pflegefachassistenz • PFA 26.27b", style = MaterialTheme.typography.labelSmall, color = Color(0xFF64748B))
                            Text("Seite $pageIndex / $totalPages", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
                        }
                    }
                }
            }
        }
    }
}
