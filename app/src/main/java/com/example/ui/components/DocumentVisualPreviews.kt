package com.example.ui.components

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.local.LearningMaterialEntity
import com.example.ui.theme.SourceCodeProFamily
import com.example.util.PdfReaderHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Renders a crisp visual thumbnail strip for all pages of a scanned worksheet, image, or PDF inside Mappe / Docs cards
 * so users immediately recognize which worksheet is inside — even when multiple pages exist.
 */
@Composable
fun MaterialPageThumbStrip(
    material: LearningMaterialEntity,
    onOpenPagePreview: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (material.imageUri.isBlank()) return
    val pageCount = remember(material.id, material.imageUri, material.totalPages) {
        PdfReaderHelper.countMaterialPages(material.imageUri, material.totalPages)
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f)
            ) {
                Text(
                    text = if (pageCount == 1) "1 Blatt • Bildvorschau" else "$pageCount Blätter • Tippen zum Vergrößern",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                )
            }
            Text(
                text = "Vollbild öffnen",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onOpenPagePreview(0) }
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            )
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("material_thumb_strip_${material.id}")
        ) {
            items(pageCount) { pageIdx ->
                MaterialSinglePageThumbCard(
                    imageUri = material.imageUri,
                    pageIndex = pageIdx,
                    title = material.title,
                    onClick = { onOpenPagePreview(pageIdx) }
                )
            }
        }
    }
}

@Composable
fun MaterialSinglePageThumbCard(
    imageUri: String,
    pageIndex: Int,
    title: String,
    isSelected: Boolean = false,
    onClick: () -> Unit
) {
    var bmp by remember(imageUri, pageIndex) { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(imageUri, pageIndex) {
        bmp = withContext(Dispatchers.IO) {
            PdfReaderHelper.renderMaterialPageBitmap(imageUri, pageIndex, maxWidth = 440)
        }
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        border = BorderStroke(
            width = if (isSelected) 2.2.dp else 1.2.dp,
            color = if (isSelected) MaterialTheme.colorScheme.primary else Color(0xFFCBD5E1)
        ),
        modifier = Modifier
            .width(104.dp)
            .shadow(4.dp, RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag("material_page_thumb_$pageIndex")
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
                    .background(Color(0xFFFAF8F5))
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                if (bmp != null) {
                    Image(
                        bitmap = bmp!!.asImageBitmap(),
                        contentDescription = "$title Blatt ${pageIndex + 1}",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.PictureAsPdf,
                            contentDescription = null,
                            tint = Color(0xFF64748B),
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = "Blatt ${pageIndex + 1}",
                            fontSize = 10.sp,
                            color = Color(0xFF64748B)
                        )
                    }
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary else Color(0xFFF1F5F9)
                    )
                    .padding(vertical = 3.dp, horizontal = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Blatt ${pageIndex + 1}",
                    fontSize = 10.sp,
                    fontFamily = SourceCodeProFamily,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) Color.White else Color(0xFF0F172A),
                    maxLines = 1
                )
            }
        }
    }
}

/**
 * Fullscreen zoomable visual document preview dialog showing rendered worksheet / scan / PDF pages
 * crisply on white paper with multi-page switcher & thumbnail rail.
 */
@Composable
fun DocumentPagePreviewDialog(
    material: LearningMaterialEntity,
    initialPage: Int = 0,
    onOpenMiniWindow: ((LearningMaterialEntity) -> Unit)? = null,
    onDismiss: () -> Unit
) {
    val pageCount = remember(material.id, material.imageUri, material.totalPages) {
        PdfReaderHelper.countMaterialPages(material.imageUri, material.totalPages)
    }
    var currentPage by remember(material.id, initialPage) {
        mutableIntStateOf(initialPage.coerceIn(0, (pageCount - 1).coerceAtLeast(0)))
    }
    var zoomScale by remember(currentPage) { mutableFloatStateOf(1f) }
    var panX by remember(currentPage) { mutableFloatStateOf(0f) }
    var panY by remember(currentPage) { mutableFloatStateOf(0f) }
    var pageBitmap by remember(material.imageUri, currentPage) { mutableStateOf<Bitmap?>(null) }

    LaunchedEffect(material.imageUri, currentPage) {
        pageBitmap = withContext(Dispatchers.IO) {
            PdfReaderHelper.renderMaterialPageBitmap(material.imageUri, currentPage, maxWidth = 1400)
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        BackHandler { onDismiss() }
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .testTag("document_page_preview_dialog"),
            color = Color(0xFF090E1A)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.minimumInteractiveComponentSize().testTag("doc_preview_close")
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Vorschau schließen", tint = Color.White)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = material.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${material.ceCode} • Blatt ${currentPage + 1} von $pageCount",
                                style = MaterialTheme.typography.labelSmall,
                                fontFamily = SourceCodeProFamily,
                                color = Color(0xFF7DD3FC)
                            )
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        IconButton(
                            onClick = { zoomScale = (zoomScale - 0.35f).coerceIn(1f, 3f); if (zoomScale <= 1.05f) { panX = 0f; panY = 0f } },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Icon(Icons.Default.ZoomOut, contentDescription = "Verkleinern", tint = Color.White)
                        }
                        IconButton(
                            onClick = { zoomScale = (zoomScale + 0.35f).coerceIn(1f, 3f) },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Icon(Icons.Default.ZoomIn, contentDescription = "Vergrößern", tint = Color.White)
                        }
                        if (onOpenMiniWindow != null) {
                            IconButton(
                                onClick = {
                                    onOpenMiniWindow(material)
                                    onDismiss()
                                },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Icon(Icons.Default.OpenInNew, contentDescription = "Im Mini-Fenster öffnen", tint = Color(0xFF34D399))
                            }
                        }
                    }
                }

                // Crisp White Page Viewport with Pinch-Zoom & Pan
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, Color(0xFFCBD5E1)),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .pointerInput(currentPage) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                val nextZoom = (zoomScale * zoom).coerceIn(1f, 3f)
                                zoomScale = nextZoom
                                if (nextZoom > 1.05f) {
                                    panX = (panX + pan.x).coerceIn(-600f, 600f)
                                    panY = (panY + pan.y).coerceIn(-800f, 800f)
                                } else {
                                    panX = 0f
                                    panY = 0f
                                }
                            }
                        }
                        .pointerInput(currentPage) {
                            detectTapGestures(
                                onDoubleTap = {
                                    if (zoomScale > 1.2f) {
                                        zoomScale = 1f
                                        panX = 0f
                                        panY = 0f
                                    } else {
                                        zoomScale = 2f
                                    }
                                }
                            )
                        }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (pageBitmap != null) {
                            Image(
                                bitmap = pageBitmap!!.asImageBitmap(),
                                contentDescription = "${material.title} Blatt ${currentPage + 1}",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .graphicsLayer {
                                        scaleX = zoomScale
                                        scaleY = zoomScale
                                        translationX = panX
                                        translationY = panY
                                    }
                            )
                        } else if (material.originalContent.isNotBlank()) {
                            Text(
                                text = material.originalContent,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(0xFF0F172A),
                                modifier = Modifier.padding(18.dp)
                            )
                        } else {
                            Text(
                                text = "Lade Blatt ${currentPage + 1}…",
                                color = Color(0xFF475569)
                            )
                        }
                    }
                }

                // Multi-page thumbnail strip & prev/next bar
                if (pageCount > 1) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(pageCount) { idx ->
                            MaterialSinglePageThumbCard(
                                imageUri = material.imageUri,
                                pageIndex = idx,
                                title = material.title,
                                isSelected = idx == currentPage,
                                onClick = { currentPage = idx }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Skoolzz3DSecondaryButton(
                        enabled = currentPage > 0,
                        onClick = { currentPage = (currentPage - 1).coerceAtLeast(0) },
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                        modifier = Modifier.testTag("doc_preview_prev")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Vorheriges Blatt")
                    }
                    Text(
                        text = "${(zoomScale * 100).toInt()}%",
                        fontFamily = SourceCodeProFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFCBD5E1)
                    )
                    Skoolzz3DPrimaryButton(
                        enabled = currentPage < pageCount - 1,
                        onClick = { currentPage = (currentPage + 1).coerceAtMost(pageCount - 1) },
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                        modifier = Modifier.testTag("doc_preview_next")
                    ) {
                        Text("Nächstes Blatt", color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}
