package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.GroupWork
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.SwapHoriz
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
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import android.graphics.Bitmap
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.util.PdfReaderHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.data.local.HomeworkEntity
import com.example.data.local.LearningMaterialEntity
import com.example.data.local.SubjectPeriodEntity
import com.example.data.preferences.DashboardTileId
import com.example.data.preferences.DashboardTileLayout
import com.example.data.preferences.UserSettingsState
import com.example.ui.AppSection
import com.example.ui.SystemStatusInfo
import com.example.ui.components.DepthWellSurface
import com.example.ui.components.OsAppLaunchEntry
import com.example.ui.components.Skoolzz3DBadgePill
import com.example.ui.components.Skoolzz3DIconBadgeTile
import com.example.ui.components.Skoolzz3DPrimaryButton
import com.example.ui.components.Skoolzz3DSecondaryButton
import com.example.ui.components.SkoolzzOsAppIcon
import com.example.ui.components.SkoolzzOsAppsList
import com.example.ui.components.skoolzzUnderglow
import com.example.ui.theme.AlataFamily
import com.example.ui.theme.LocalSkoolzzColors
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.SourceCodeProFamily
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun DashboardScreen(
    status: SystemStatusInfo,
    settings: UserSettingsState,
    periods: List<SubjectPeriodEntity>,
    homework: List<HomeworkEntity>,
    recentMaterials: List<LearningMaterialEntity>,
    nowMillis: Long,
    isEditMode: Boolean,
    breakDismissed: Boolean,
    onOpenMenu: () -> Unit,
    onOpenSearch: () -> Unit,
    onToggleEditMode: (Boolean) -> Unit,
    onMoveTile: (Int, Int) -> Unit,
    onToggleTileSpan: (DashboardTileId) -> Unit,
    onResetLayout: () -> Unit,
    onNavigate: (AppSection) -> Unit,
    onOpenMaterial: (Long) -> Unit,
    onStartBreak: () -> Unit,
    onStartLessonNow: () -> Unit,
    onDismissBreakPrompt: () -> Unit,
    onStartNpcMode: () -> Unit,
    onSelectDesign: (com.example.data.preferences.AppThemeStyle) -> Unit = {},
    onOpenSpecialShortcut: (String) -> Unit = {}
) {
    var showResetConfirm by remember { mutableStateOf(false) }
    val ext = LocalSkoolzzColors.current

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text("Standardlayout wiederherstellen?") },
            text = { Text("Nur die Dashboard-Anordnung wird auf das Standardlayout zurückgesetzt. Alle Lerninhalte bleiben unverändert.") },
            confirmButton = {
                Skoolzz3DPrimaryButton(onClick = {
                    onResetLayout()
                    showResetConfirm = false
                }) { Text("Zurücksetzen", color = Color.White, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) { Text("Abbrechen") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // Stitch 5-Design Character Switcher + Raised 3D Quick-Control Strip (responsive 390px 2-row vs Tablet 1-row)
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val isCompactHeaderStrip = maxWidth < 520.dp
            Column(modifier = Modifier.fillMaxWidth()) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = if (ext.isDark) ext.glassSurface else Color(0xE8FFFFFF),
                    border = BorderStroke(1.4.dp, if (ext.isDark) ext.neonBorder.copy(alpha = 0.5f) else Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp, bottom = 6.dp)
                        .shadow(8.dp, RoundedCornerShape(18.dp), ambientColor = ext.orbPrimary, spotColor = ext.cardShadowTint)
                        .testTag("design_switcher_strip")
                ) {
                    if (isCompactHeaderStrip) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 9.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(9.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        border = BorderStroke(1.5.dp, Color.White),
                                        modifier = Modifier
                                            .size(34.dp)
                                            .shadow(4.dp, RoundedCornerShape(10.dp), ambientColor = ext.orbPrimary)
                                    ) {
                                        Image(
                                            painter = painterResource(id = ext.characterDrawableRes),
                                            contentDescription = "Aktives Charakter-Design ${ext.characterName}",
                                            contentScale = ContentScale.Crop
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "CHARAKTER-DESIGN ${ext.designIndex}/5",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.secondary,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1
                                        )
                                        Text(
                                            text = "${ext.themeStyle.label} • ${ext.characterName}",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                                Surface(
                                    shape = CircleShape,
                                    color = if (ext.isDark) ext.glassSurface else Color.White,
                                    border = BorderStroke(1.3.dp, if (ext.isDark) ext.neonBorder.copy(alpha = 0.5f) else Color.White),
                                    modifier = Modifier
                                        .shadow(4.dp, CircleShape, ambientColor = ext.underglowPrimary)
                                        .clip(CircleShape)
                                        .clickable { onNavigate(AppSection.FACHBUCH) }
                                        .testTag("dashboard_quick_3d_book_chip")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.AutoStories,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = "3D-Buch",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    }
                                }
                            }

                            LazyRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                items(com.example.data.preferences.AppThemeStyle.entries) { designStyle ->
                                    val active = settings.themeStyle == designStyle
                                    Surface(
                                        shape = CircleShape,
                                        color = if (active) ext.primaryGradientEnd else MaterialTheme.colorScheme.surfaceVariant,
                                        border = BorderStroke(1.2.dp, if (active) Color.White else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .clickable { onSelectDesign(designStyle) }
                                            .testTag("dashboard_design_chip_${designStyle.name}")
                                    ) {
                                        Text(
                                            text = designStyle.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (active) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            softWrap = false,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                border = BorderStroke(1.6.dp, MaterialTheme.colorScheme.primary),
                                modifier = Modifier.size(34.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = ext.characterDrawableRes),
                                    contentDescription = "Aktives Charakter-Design ${ext.characterName}",
                                    contentScale = ContentScale.Crop
                                )
                            }
                            Column(modifier = Modifier.weight(0.9f)) {
                                Text(
                                    text = "Charakter-Design ${ext.designIndex}/5",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${ext.themeStyle.label} (${ext.characterName})",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            LazyRow(
                                modifier = Modifier.weight(1.4f),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                items(com.example.data.preferences.AppThemeStyle.entries) { designStyle ->
                                    val active = settings.themeStyle == designStyle
                                    Surface(
                                        shape = CircleShape,
                                        color = if (active) ext.primaryGradientEnd else MaterialTheme.colorScheme.surfaceVariant,
                                        border = BorderStroke(1.2.dp, if (active) Color.White else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .clickable { onSelectDesign(designStyle) }
                                            .testTag("dashboard_design_chip_${designStyle.name}")
                                    ) {
                                        Text(
                                            text = designStyle.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (active) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            softWrap = false,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = if (isCompactHeaderStrip) Arrangement.End else Arrangement.SpaceBetween
                ) {
                    if (!isCompactHeaderStrip) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (ext.isDark) ext.glassSurface else Color.White,
                            border = BorderStroke(1.4.dp, if (ext.isDark) ext.neonBorder.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)),
                            modifier = Modifier
                                .shadow(4.dp, RoundedCornerShape(12.dp), ambientColor = ext.underglowPrimary, spotColor = ext.cardShadowTint)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onNavigate(AppSection.FACHBUCH) }
                                .testTag("dashboard_quick_3d_book_chip")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = "3D-Buch",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (settings.isSchoolModeActive) PinkAccent.copy(alpha = 0.16f) else if (ext.isDark) ext.glassSurface else Color.White,
                    border = BorderStroke(
                        1.5.dp,
                        if (settings.isSchoolModeActive) PinkAccent else if (ext.isDark) ext.neonBorder.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)
                    ),
                    modifier = Modifier
                        .shadow(
                            elevation = 6.dp,
                            shape = RoundedCornerShape(12.dp),
                            ambientColor = if (settings.isSchoolModeActive) PinkAccent else ext.underglowPrimary,
                            spotColor = ext.cardShadowTint
                        )
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onNavigate(AppSection.SCHULMODUS) }
                        .testTag("school_mode_chip")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = if (settings.isSchoolModeActive) PinkAccent else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = if (settings.isSchoolModeActive) "Schulmodus" else "Schulanfang",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (settings.isSchoolModeActive) PinkAccent else MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (ext.isDark) ext.glassSurface else Color.White,
                    border = BorderStroke(1.5.dp, if (ext.isDark) ext.neonBorder.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)),
                    modifier = Modifier.shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(12.dp),
                        ambientColor = ext.underglowSecondary,
                        spotColor = ext.cardShadowTint
                    )
                ) {
                    IconButton(
                        onClick = onStartNpcMode,
                        modifier = Modifier
                            .size(36.dp)
                            .testTag("npc_mode_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.GroupWork,
                            contentDescription = "NPC-Hintergrundmodus starten",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                if (isEditMode) {
                    IconButton(
                        onClick = { showResetConfirm = true },
                        modifier = Modifier.minimumInteractiveComponentSize().testTag("reset_layout_button")
                    ) {
                        Icon(Icons.Default.RestartAlt, contentDescription = "Standardlayout wiederherstellen", tint = PinkAccent)
                    }
                    Skoolzz3DPrimaryButton(
                        onClick = { onToggleEditMode(false) },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("edit_done_button")
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Fertig", color = Color.White, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (ext.isDark) ext.glassSurface else Color.White,
                        border = BorderStroke(1.5.dp, if (ext.isDark) ext.neonBorder.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)),
                        modifier = Modifier.shadow(
                            elevation = 6.dp,
                            shape = RoundedCornerShape(12.dp),
                            ambientColor = ext.underglowPrimary,
                            spotColor = ext.cardShadowTint
                        )
                    ) {
                        IconButton(
                            onClick = { onToggleEditMode(true) },
                            modifier = Modifier.size(36.dp).testTag("edit_dashboard_button")
                        ) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "Dashboard bearbeiten",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
            }
        }

        // Responsive 2x2 Desktop Widget Grid + 6-Icon Floating Desktop Row (1:1 HTML parity)
        BoxWithConstraints(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            val isWide = maxWidth >= 600.dp
            val columns = if (isWide) 2 else 1

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier
                    .widthIn(max = 1152.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
                horizontalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                settings.dashboardLayout.forEachIndexed { index, tile ->
                    val spanCount = if (isWide) tile.spanColumns.coerceIn(1, 2) else 1
                    item(
                        key = tile.id.name,
                        span = { GridItemSpan(spanCount) }
                    ) {
                        DashboardTileContainer(
                            tile = tile,
                            index = index,
                            total = settings.dashboardLayout.size,
                            isEditMode = isEditMode,
                            isWideScreen = isWide,
                            onMoveUp = { onMoveTile(index, -1) },
                            onMoveDown = { onMoveTile(index, 1) },
                            onToggleWidth = { onToggleTileSpan(tile.id) }
                        ) {
                            when (tile.id) {
                                DashboardTileId.CLOCK_DATE -> ClockAndDateTile(
                                    status = status,
                                    isSchoolMode = settings.isSchoolModeActive,
                                    fachbuchPdfPath = settings.fachbuchPdfPath,
                                    fachbuchLastPage = settings.fachbuchLastPage,
                                    fachbuchTotalPages = settings.fachbuchTotalPages,
                                    onOpenFachbuch = { onNavigate(AppSection.FACHBUCH) },
                                    onOpenSearch = onOpenSearch
                                )
                                DashboardTileId.TIMETABLE -> TimetableTile(
                                    periods = periods,
                                    settings = settings,
                                    nowMillis = nowMillis,
                                    breakDismissed = breakDismissed,
                                    onOpenTimetable = { onNavigate(AppSection.STUNDENPLAN) },
                                    onStartBreak = onStartBreak,
                                    onStartLessonNow = onStartLessonNow,
                                    onDismissBreakPrompt = onDismissBreakPrompt
                                )
                                DashboardTileId.HOMEWORK -> HomeworkTile(
                                    homework = homework,
                                    nowMillis = nowMillis,
                                    onOpenHomeworkArea = { onNavigate(AppSection.HAUSAUFGABEN) }
                                )
                                DashboardTileId.RECENT_MATERIALS -> RecentMaterialsTile(
                                    recentMaterials = recentMaterials,
                                    onOpenMaterial = onOpenMaterial,
                                    onOpenSearch = onOpenSearch,
                                    onOpenScanner = { onNavigate(AppSection.SCANNER) },
                                    onOpenPresentations = { onNavigate(AppSection.PRESENTATIONS) }
                                )
                                DashboardTileId.QUICK_LINKS -> QuickLinksTile(
                                    onNavigate = onNavigate,
                                    onOpenSpecialShortcut = onOpenSpecialShortcut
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
private fun DashboardTileContainer(
    tile: DashboardTileLayout,
    index: Int,
    total: Int,
    isEditMode: Boolean,
    isWideScreen: Boolean,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    onToggleWidth: () -> Unit,
    content: @Composable () -> Unit
) {
    Column {
        AnimatedVisibility(visible = isEditMode) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = tile.id.title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    if (isWideScreen) {
                        IconButton(onClick = onToggleWidth, modifier = Modifier.size(36.dp)) {
                            Icon(Icons.Default.SwapHoriz, contentDescription = "Breite ändern", tint = PinkAccent, modifier = Modifier.size(18.dp))
                        }
                    }
                    IconButton(onClick = onMoveUp, enabled = index > 0, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Default.ArrowUpward, contentDescription = "Nach oben", tint = if (index > 0) MaterialTheme.colorScheme.primary else Color.Gray, modifier = Modifier.size(18.dp))
                    }
                    IconButton(onClick = onMoveDown, enabled = index < total - 1, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Default.ArrowDownward, contentDescription = "Nach unten", tint = if (index < total - 1) MaterialTheme.colorScheme.primary else Color.Gray, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
        content()
    }
}

@Composable
private fun SplitPaneGlassWidget(
    modifier: Modifier = Modifier,
    glowColor: Color = LocalSkoolzzColors.current.underglowPrimary,
    onClick: (() -> Unit)? = null,
    leftPane: @Composable () -> Unit,
    rightPane: @Composable () -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val shape = RoundedCornerShape(24.dp)
    val baseMod = modifier
        .fillMaxWidth()
        .then(if (!ext.isDark) Modifier.skoolzzUnderglow(glowColor = glowColor, alpha = 0.28f) else Modifier)
        .shadow(
            elevation = if (ext.isDark) 6.dp else 16.dp,
            shape = shape,
            ambientColor = glowColor,
            spotColor = ext.cardShadowTint
        )
        .clip(shape)
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)

    Surface(
        modifier = baseMod,
        shape = shape,
        color = if (ext.isDark) ext.glassSurface else Color(0xDBFFFFFF),
        border = BorderStroke(
            width = if (ext.isDark) 1.4.dp else 1.8.dp,
            color = if (ext.isDark) glowColor.copy(alpha = 0.6f) else Color.White
        ),
        shadowElevation = 0.dp
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val sideBySide = maxWidth >= 460.dp
            if (sideBySide) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                ) {
                    Box(
                        modifier = Modifier
                            .width(146.dp)
                            .fillMaxHeight()
                            .background(
                                if (ext.isDark) {
                                    Brush.verticalGradient(listOf(Color(0xFF0E131D), Color(0xFF151C29)))
                                } else {
                                    Brush.verticalGradient(listOf(ext.wellBottom, ext.wellTop))
                                }
                            )
                            .padding(14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        leftPane()
                    }
                    Box(
                        modifier = Modifier
                            .width(1.2.dp)
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rightPane()
                    }
                }
            } else {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                if (ext.isDark) {
                                    Brush.verticalGradient(listOf(Color(0xFF0E131D), Color(0xFF151C29)))
                                } else {
                                    Brush.verticalGradient(listOf(ext.wellBottom, ext.wellTop))
                                }
                            )
                            .padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        leftPane()
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                    rightPane()
                }
            }
        }
    }
}

@Composable
private fun ClockAndDateTile(
    status: SystemStatusInfo,
    isSchoolMode: Boolean,
    fachbuchPdfPath: String = "",
    fachbuchLastPage: Int,
    fachbuchTotalPages: Int,
    onOpenFachbuch: () -> Unit,
    onOpenSearch: () -> Unit
) {
    val ext = LocalSkoolzzColors.current
    var previewSpread by remember { mutableIntStateOf(0) }
    var previewPdfBitmap by remember(fachbuchPdfPath, previewSpread) { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(fachbuchPdfPath, previewSpread) {
        previewPdfBitmap = if (fachbuchPdfPath.isNotBlank()) {
            withContext(Dispatchers.IO) {
                PdfReaderHelper.renderPdfPage(fachbuchPdfPath, previewSpread, maxWidth = 800)
            }
        } else {
            null
        }
    }
    val spreadCaptions = listOf(
        "Pflegias Cover (Cornelsen)",
        "Aufbau & Lesehinweise (Innenseite)"
    )
    SplitPaneGlassWidget(
        modifier = Modifier.testTag("tile_clock_date"),
        glowColor = ext.underglowPrimary,
        onClick = onOpenFachbuch,
        leftPane = {
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val isWideWell = maxWidth >= 200.dp
                if (isWideWell) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = BorderStroke(1.8.dp, Color.White),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(136.dp)
                                .shadow(
                                    elevation = 10.dp,
                                    shape = RoundedCornerShape(12.dp),
                                    ambientColor = ext.underglowPrimary,
                                    spotColor = ext.cardShadowTint
                                )
                        ) {
                            if (previewPdfBitmap != null) {
                                Image(
                                    bitmap = previewPdfBitmap!!.asImageBitmap(),
                                    contentDescription = "Fachbuch PDF-Seite ${previewSpread + 1}",
                                    modifier = Modifier.fillMaxSize().padding(3.dp),
                                    contentScale = ContentScale.Fit
                                )
                            } else {
                                Image(
                                    painter = painterResource(
                                        id = if (previewSpread == 0) R.drawable.img_pflegias_cover else R.drawable.img_pflegias_spread
                                    ),
                                    contentDescription = "Fachbuch Pflegias Pflegefachassistenz",
                                    modifier = Modifier.fillMaxSize().padding(3.dp),
                                    contentScale = ContentScale.Fit
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Skoolzz3DSecondaryButton(
                                onClick = { previewSpread = if (previewSpread == 0) 1 else 0 },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Icon(Icons.Default.ChevronLeft, contentDescription = null, modifier = Modifier.size(15.dp))
                                Text("Zurück", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                            }
                            Text(
                                text = if (fachbuchPdfPath.isNotBlank()) "PDF S. ${previewSpread + 1}" else if (previewSpread == 0) "Cover S. 0" else "Innenseite",
                                style = MaterialTheme.typography.labelMedium,
                                fontFamily = SourceCodeProFamily,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                            Skoolzz3DSecondaryButton(
                                onClick = { previewSpread = if (previewSpread == 0) 1 else 0 },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text("Weiter", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(15.dp))
                            }
                        }
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        border = BorderStroke(2.dp, Color.White),
                        modifier = Modifier.shadow(
                            elevation = 12.dp,
                            shape = RoundedCornerShape(12.dp),
                            ambientColor = ext.underglowPrimary,
                            spotColor = ext.cardShadowTint
                        )
                    ) {
                        if (previewPdfBitmap != null) {
                            Image(
                                bitmap = previewPdfBitmap!!.asImageBitmap(),
                                contentDescription = "Fachbuch PDF-Vorschau",
                                modifier = Modifier.size(width = 104.dp, height = 148.dp).padding(2.dp),
                                contentScale = ContentScale.Fit
                            )
                        } else {
                            Image(
                                painter = painterResource(id = R.drawable.img_pflegias_cover),
                                contentDescription = "Fachbuch Pflegias Pflegefachassistenz Cover",
                                modifier = Modifier.size(width = 104.dp, height = 148.dp),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }
                }
            }
        },
        rightPane = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "HEUTE IM LERNFOKUS",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Fachbuch Pflegefachassistenz",
                        style = MaterialTheme.typography.titleMedium,
                        fontFamily = AlataFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (fachbuchPdfPath.isNotBlank()) "Importiertes Fachbuch-PDF • $fachbuchTotalPages Seiten" else "${spreadCaptions[previewSpread]} • $fachbuchTotalPages Seiten",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "$fachbuchLastPage / $fachbuchTotalPages S.",
                    style = MaterialTheme.typography.labelMedium,
                    fontFamily = SourceCodeProFamily,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold
                )
            }

            // Raised 3D Search Bar
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp)
                    .shadow(
                        elevation = 5.dp,
                        shape = RoundedCornerShape(12.dp),
                        ambientColor = ext.underglowPrimary.copy(alpha = 0.35f),
                        spotColor = ext.cardShadowTint
                    )
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onOpenSearch)
                    .testTag("dashboard_search_bar"),
                shape = RoundedCornerShape(12.dp),
                color = if (ext.isDark) MaterialTheme.colorScheme.surfaceVariant else Color.White,
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.80f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Suche öffnen",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Fachbuch, CE-Ordner oder Notizen...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.48f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Skoolzz3DSecondaryButton(
                        onClick = { previewSpread = if (previewSpread == 0) 1 else 0 },
                        contentPadding = PaddingValues(horizontal = 9.dp, vertical = 5.dp)
                    ) {
                        Text(if (previewSpread == 0) "Weiter" else "Zurück", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    }
                    Text(
                        text = if (isSchoolMode) "Kiosk-Schutz" else "S. $fachbuchLastPage",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
                Skoolzz3DPrimaryButton(
                    onClick = onOpenFachbuch,
                    contentPadding = PaddingValues(horizontal = 13.dp, vertical = 7.dp)
                ) {
                    Text(
                        text = "3D-Buch aufklappen",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false
                    )
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }
        }
    )
}

@Composable
private fun TimetableTile(
    periods: List<SubjectPeriodEntity>,
    settings: UserSettingsState,
    nowMillis: Long,
    breakDismissed: Boolean,
    onOpenTimetable: () -> Unit,
    onStartBreak: () -> Unit,
    onStartLessonNow: () -> Unit,
    onDismissBreakPrompt: () -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val cal = remember(nowMillis) { Calendar.getInstance().apply { timeInMillis = nowMillis } }
    val nowMinutes = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
    val activePeriods = periods.filter { !it.isCancelled }
    val currentPeriod = activePeriods.firstOrNull { p ->
        val start = p.startHour * 60 + p.startMinute
        val end = p.endHour * 60 + p.endMinute
        nowMinutes in start..end
    } ?: activePeriods.firstOrNull { (it.startHour * 60 + it.startMinute) > nowMinutes } ?: activePeriods.firstOrNull()

    val nextPeriod = if (currentPeriod != null) {
        val idx = activePeriods.indexOf(currentPeriod)
        activePeriods.getOrNull(idx + 1)
    } else null

    val breakEndMillis = settings.breakStartMillis + settings.breakDurationMinutes * 60_000L
    val isBreakRunning = settings.breakStartMillis > 0L && nowMillis < breakEndMillis
    val remainingBreakSec = ((breakEndMillis - nowMillis) / 1000L).coerceAtLeast(0L)

    val minutesToEnd = currentPeriod?.let { (it.endHour * 60 + it.endMinute) - nowMinutes } ?: 99
    val showBreakStartHint = !isBreakRunning && minutesToEnd in 1..10
    val showDecisionPrompt = !isBreakRunning && !breakDismissed && minutesToEnd in 1..5

    SplitPaneGlassWidget(
        modifier = Modifier.testTag("tile_timetable"),
        glowColor = ext.underglowSecondary,
        onClick = onOpenTimetable,
        leftPane = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Skoolzz3DIconBadgeTile(
                    icon = Icons.Default.CalendarMonth,
                    iconTint = MaterialTheme.colorScheme.primary,
                    glowColor = ext.underglowSecondary,
                    size = 48.dp,
                    cornerRadius = 16.dp,
                    iconSize = 24.dp
                )
                Text(
                    text = activePeriods.size.toString(),
                    style = MaterialTheme.typography.headlineLarge,
                    fontFamily = AlataFamily,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Stunden heute",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = SimpleDateFormat("EE, d. MMM", Locale.GERMAN).format(Date(nowMillis)),
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = SourceCodeProFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        rightPane = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "HEUTE IM STUNDENPLAN",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Stundenplan — Klasse PFA 26.27b",
                        style = MaterialTheme.typography.titleMedium,
                        fontFamily = AlataFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.width(6.dp))
                Skoolzz3DBadgePill("${activePeriods.size} Stunden")
            }

            if (isBreakRunning) {
                val min = remainingBreakSec / 60
                val sec = remainingBreakSec % 60
                Text(
                    text = String.format(Locale.GERMAN, "Pause läuft • %02d:%02d", min, sec),
                    style = MaterialTheme.typography.titleMedium,
                    color = PinkAccent
                )
                LinearProgressIndicator(
                    progress = { 1f - (remainingBreakSec.toFloat() / (settings.breakDurationMinutes * 60f).coerceAtLeast(1f)) },
                    modifier = Modifier.fillMaxWidth().height(7.dp).clip(CircleShape),
                    color = PinkAccent
                )
                Skoolzz3DPrimaryButton(onClick = onStartLessonNow) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Pause beenden", color = Color.White, fontWeight = FontWeight.Bold)
                }
            } else {
                // Inner 2-row bordered summary box matching HTML 1 lines 268-277
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (ext.isDark) MaterialTheme.colorScheme.surfaceVariant else Color.White,
                    border = BorderStroke(1.4.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.75f)),
                    modifier = Modifier.shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(12.dp),
                        ambientColor = ext.underglowSecondary.copy(alpha = 0.35f),
                        spotColor = ext.cardShadowTint
                    )
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        if (currentPeriod != null) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = String.format(Locale.GERMAN, "%02d:%02d–%02d:%02d", currentPeriod.startHour, currentPeriod.startMinute, currentPeriod.endHour, currentPeriod.endMinute),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontFamily = SourceCodeProFamily,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${currentPeriod.subjectName} • ${currentPeriod.room}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = nextPeriod?.let { String.format(Locale.GERMAN, "%02d:%02d–%02d:%02d", it.startHour, it.startMinute, it.endHour, it.endMinute) } ?: "Danach",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontFamily = SourceCodeProFamily,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = nextPeriod?.let { "${it.subjectName} (${it.teacher})" } ?: "Frei für Wiederholung",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        } else {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "0 Stunden",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontFamily = SourceCodeProFamily,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Noch kein Stundenplan (0)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Lernzeit",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontFamily = SourceCodeProFamily,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Tippen zum Anlegen / KI-Import",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
                if (showBreakStartHint) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Skoolzz3DPrimaryButton(onClick = onStartBreak) {
                            Icon(Icons.Default.Coffee, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (showDecisionPrompt) "Pause jetzt" else "Pause starten", color = Color.White)
                        }
                        if (showDecisionPrompt) {
                            Skoolzz3DSecondaryButton(onClick = onDismissBreakPrompt) {
                                Text("Weiter")
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.48f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (activePeriods.isEmpty()) "Kein Pflichtunterricht" else "${activePeriods.size} Stunden aktiv",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Skoolzz3DPrimaryButton(
                    onClick = onOpenTimetable,
                    contentPadding = PaddingValues(horizontal = 13.dp, vertical = 7.dp)
                ) {
                    Text(
                        text = "Stundenplan",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false
                    )
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.Default.Apps, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }
        }
    )
}

@Composable
private fun HomeworkTile(
    homework: List<HomeworkEntity>,
    nowMillis: Long,
    onOpenHomeworkArea: () -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val openTasks = remember(homework) {
        homework.filter { !it.isCompleted }.sortedBy { it.dueEpochMillis }
    }
    val dateFmt = remember { SimpleDateFormat("dd.MM.", Locale.GERMAN) }

    SplitPaneGlassWidget(
        modifier = Modifier.testTag("tile_homework"),
        glowColor = ext.underglowSecondary,
        onClick = onOpenHomeworkArea,
        leftPane = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Skoolzz3DIconBadgeTile(
                    icon = Icons.Default.AssignmentTurnedIn,
                    iconTint = MaterialTheme.colorScheme.secondary,
                    glowColor = ext.underglowSecondary,
                    size = 48.dp,
                    cornerRadius = 16.dp,
                    iconSize = 24.dp
                )
                Text(
                    text = openTasks.size.toString(),
                    style = MaterialTheme.typography.headlineLarge,
                    fontFamily = AlataFamily,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "Offene Aufgaben",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "PFA 26.27b",
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = SourceCodeProFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        rightPane = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "AUFGABEN & ABGABEN",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Hausaufgaben",
                        style = MaterialTheme.typography.titleMedium,
                        fontFamily = AlataFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Skoolzz3DBadgePill("${openTasks.size} offen")
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (ext.isDark) MaterialTheme.colorScheme.surfaceVariant else Color.White,
                border = BorderStroke(1.4.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.75f)),
                modifier = Modifier.shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(12.dp),
                    ambientColor = ext.underglowSecondary.copy(alpha = 0.35f),
                    spotColor = ext.cardShadowTint
                )
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    if (homework.isEmpty()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("0 offen", style = MaterialTheme.typography.labelMedium, fontFamily = SourceCodeProFamily, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                            Text("Noch keine Hausaufgaben (0)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Abgaben", style = MaterialTheme.typography.labelMedium, fontFamily = SourceCodeProFamily, color = MaterialTheme.colorScheme.primary)
                            Text("Über CE-Ordner hinzufügen", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    } else if (openTasks.isEmpty()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Erledigt", style = MaterialTheme.typography.labelMedium, fontFamily = SourceCodeProFamily, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                            Text("Alle Aufgaben abgehakt", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    } else {
                        openTasks.take(2).forEachIndexed { idx, task ->
                            if (idx > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                            val isOverdue = task.dueEpochMillis < nowMillis
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = (if (isOverdue) "Überfällig " else "") + dateFmt.format(Date(task.dueEpochMillis)),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontFamily = SourceCodeProFamily,
                                    color = if (isOverdue) ext.overdue else MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${task.title} • ${task.ceCode}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.48f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (openTasks.isEmpty()) "Alles erledigt" else "${openTasks.size} Abgaben",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Skoolzz3DPrimaryButton(
                    onClick = onOpenHomeworkArea,
                    contentPadding = PaddingValues(horizontal = 13.dp, vertical = 7.dp)
                ) {
                    Text(
                        text = "Aufgaben öffnen",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false
                    )
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.Default.Checklist, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }
        }
    )
}

@Composable
private fun RecentMaterialsTile(
    recentMaterials: List<LearningMaterialEntity>,
    onOpenMaterial: (Long) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenScanner: () -> Unit,
    onOpenPresentations: () -> Unit
) {
    val ext = LocalSkoolzzColors.current
    val shownCount = recentMaterials.take(3).size
    SplitPaneGlassWidget(
        modifier = Modifier.testTag("tile_recent_materials"),
        glowColor = ext.underglowTertiary,
        onClick = onOpenScanner,
        leftPane = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Skoolzz3DIconBadgeTile(
                    icon = Icons.Default.DocumentScanner,
                    iconTint = MaterialTheme.colorScheme.tertiary,
                    glowColor = ext.underglowTertiary,
                    size = 48.dp,
                    cornerRadius = 16.dp,
                    iconSize = 24.dp
                )
                Text(
                    text = if (shownCount > 0) shownCount.toString() else "3",
                    style = MaterialTheme.typography.headlineLarge,
                    fontFamily = AlataFamily,
                    color = MaterialTheme.colorScheme.tertiary
                )
                Text(
                    text = if (shownCount > 0) "Zuletzt offen" else "Werkzeuge",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Griffbereit",
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = SourceCodeProFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        rightPane = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "WERKBANK-SCHUBLADE",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Schnell-Werkzeuge",
                        style = MaterialTheme.typography.titleMedium,
                        fontFamily = AlataFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Skoolzz3DBadgePill(if (shownCount > 0) "$shownCount aktiv" else "3 aktiv")
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (ext.isDark) MaterialTheme.colorScheme.surfaceVariant else Color.White,
                border = BorderStroke(1.4.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.75f)),
                modifier = Modifier.shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(12.dp),
                    ambientColor = ext.underglowTertiary.copy(alpha = 0.35f),
                    spotColor = ext.cardShadowTint
                )
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    if (recentMaterials.isEmpty()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenScanner() }
                                .padding(horizontal = 12.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Scanner", style = MaterialTheme.typography.labelMedium, fontFamily = SourceCodeProFamily, color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold)
                            Text("Arbeitsblätter digitalisieren", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenPresentations() }
                                .padding(horizontal = 12.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("KI-Decks", style = MaterialTheme.typography.labelMedium, fontFamily = SourceCodeProFamily, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                            Text("Präsentationen & Lernkarten", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    } else {
                        recentMaterials.take(2).forEachIndexed { idx, item ->
                            if (idx > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenMaterial(item.id) }
                                    .padding(horizontal = 12.dp, vertical = 9.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(item.ceCode, style = MaterialTheme.typography.labelMedium, fontFamily = SourceCodeProFamily, color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold)
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.48f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "In der Schublade",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.clickable { onOpenSearch() }
                )
                Skoolzz3DPrimaryButton(
                    onClick = onOpenScanner,
                    contentPadding = PaddingValues(horizontal = 13.dp, vertical = 7.dp)
                ) {
                    Text(
                        text = "Werkzeuge öffnen",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false
                    )
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.Default.Build, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }
        }
    )
}

@Composable
private fun QuickLinksTile(
    onNavigate: (AppSection) -> Unit,
    onOpenSpecialShortcut: (String) -> Unit
) {
    // Showcase standalone OS App Icons on wide desktop screens; on compact phones use the 3-col Stitch bento DepthWell grid
    val shortcuts = remember { SkoolzzOsAppsList }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp, bottom = 6.dp)
            .testTag("tile_quick_links"),
        contentAlignment = Alignment.Center
    ) {
        val isCompactPhone = maxWidth < 520.dp
        val cols = when {
            maxWidth >= 800.dp -> 6
            maxWidth >= 560.dp -> 5
            else -> 3
        }
        if (isCompactPhone) {
            DepthWellSurface(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                contentPadding = PaddingValues(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ALLE LERNWERKBANK-APPS",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = SourceCodeProFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${shortcuts.size} Module",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    shortcuts.chunked(cols).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowItems.forEach { spec ->
                                DesktopAppIconTile(
                                    spec = spec,
                                    isCompact = true,
                                    modifier = Modifier.weight(1f),
                                    onClick = {
                                        if (spec.specialKey != null) {
                                            onOpenSpecialShortcut(spec.specialKey)
                                        } else {
                                            onNavigate(spec.section)
                                        }
                                    }
                                )
                            }
                            repeat((cols - rowItems.size).coerceAtLeast(0)) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier.widthIn(max = 1040.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                shortcuts.chunked(cols).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowItems.forEach { spec ->
                            DesktopAppIconTile(
                                spec = spec,
                                isCompact = false,
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    if (spec.specialKey != null) {
                                        onOpenSpecialShortcut(spec.specialKey)
                                    } else {
                                        onNavigate(spec.section)
                                    }
                                }
                            )
                        }
                        repeat((cols - rowItems.size).coerceAtLeast(0)) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DesktopAppIconTile(
    spec: OsAppLaunchEntry,
    isCompact: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp)
            .testTag("shortcut_${spec.title}"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier.skoolzzUnderglow(glowColor = spec.glowColor, alpha = 0.28f, verticalOffsetDp = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            SkoolzzOsAppIcon(
                icon = spec.icon,
                topColor = spec.topColor,
                bottomColor = spec.bottomColor,
                glowColor = spec.glowColor,
                size = if (isCompact) 54.dp else 62.dp,
                cornerRadius = if (isCompact) 16.dp else 18.dp,
                iconSize = if (isCompact) 25.dp else 29.dp,
                badgeText = spec.badge,
                contentDescription = spec.title
            )
        }
        Text(
            text = spec.title,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}
