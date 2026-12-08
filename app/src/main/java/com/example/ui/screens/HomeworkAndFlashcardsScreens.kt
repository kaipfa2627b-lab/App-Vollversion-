package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.ai.GeneratedFlashcard
import com.example.data.local.CeFolderEntity
import com.example.data.local.FlashcardDeckEntity
import com.example.data.local.HomeworkEntity
import com.example.ui.AiUiState
import com.example.ui.components.DepthWellSurface
import com.example.ui.components.PillSegmentedTabs
import com.example.ui.components.Skoolzz3DBadgePill
import com.example.ui.components.Skoolzz3DIconBadgeTile
import com.example.ui.components.Skoolzz3DPrimaryButton
import com.example.ui.components.Skoolzz3DSecondaryButton
import com.example.ui.components.Skoolzz3DTextField
import com.example.ui.components.Skoolzz3DUnderglowCard
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.LocalSkoolzzColors
import com.example.ui.theme.OverdueRed
import com.example.ui.theme.PinkAccent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeworkScreen(
    homework: List<HomeworkEntity>,
    ceFolders: List<CeFolderEntity>,
    onOpenMenu: () -> Unit,
    onBack: () -> Unit,
    onAddHomework: (String, String, String, Int) -> Unit,
    onCompleteHomework: (HomeworkEntity) -> Unit,
    onHandoffGmail: (String) -> Unit,
    onHandoffWhatsApp: (String) -> Unit
) {
    BackHandler { onBack() }
    val ext = LocalSkoolzzColors.current

    var filterTab by remember { mutableIntStateOf(0) }
    var newTitle by remember { mutableStateOf("") }
    var newCe by remember(ceFolders) { mutableStateOf(ceFolders.firstOrNull()?.ceCode ?: "CE 01") }
    var newDesc by remember { mutableStateOf("") }
    var newDays by remember { mutableStateOf("2") }
    var previewItem by remember { mutableStateOf<HomeworkEntity?>(null) }

    val filtered = remember(homework, filterTab) {
        when (filterTab) {
            1 -> homework.filter { !it.isCompleted }
            2 -> homework.filter { it.isCompleted }
            else -> homework
        }
    }
    val doneCount = homework.count { it.isCompleted }
    val dateFmt = remember { SimpleDateFormat("dd.MM.yyyy", Locale.GERMAN) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("homework_screen"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(onClick = onBack, modifier = Modifier.minimumInteractiveComponentSize()) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Zurück")
                    }
                    IconButton(onClick = onOpenMenu, modifier = Modifier.minimumInteractiveComponentSize()) {
                        Icon(Icons.Default.Menu, contentDescription = "Menü öffnen")
                    }
                    Column {
                        Text("Hausaufgaben & Abgaben", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text("${homework.size - doneCount} offen • $doneCount erledigt", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Skoolzz3DIconBadgeTile(
                    icon = Icons.Default.Assignment,
                    iconTint = MaterialTheme.colorScheme.tertiary,
                    glowColor = ext.underglowTertiary,
                    contentDescription = "Hausaufgaben"
                )
            }
        }

        item {
            PillSegmentedTabs(
                tabs = listOf("Alle (${homework.size})", "Offen (${homework.size - doneCount})", "Erledigt ($doneCount)"),
                selectedIndex = filterTab,
                onSelect = { filterTab = it }
            )
        }

        item {
            Skoolzz3DUnderglowCard(glowColor = MaterialTheme.colorScheme.primaryContainer) {
                Text("Neue Aufgabe hinzufügen", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Skoolzz3DTextField(
                        value = newTitle,
                        onValueChange = { newTitle = it },
                        label = "Aufgabe / Arbeitsblatt",
                        modifier = Modifier.weight(2f)
                    )
                    Skoolzz3DTextField(
                        value = newCe,
                        onValueChange = { newCe = it },
                        label = "CE",
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Skoolzz3DTextField(
                        value = newDesc,
                        onValueChange = { newDesc = it },
                        label = "Details & Seiten",
                        modifier = Modifier.weight(2f)
                    )
                    Skoolzz3DTextField(
                        value = newDays,
                        onValueChange = { newDays = it.filter(Char::isDigit).take(2) },
                        label = "Frist (Tage)",
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(Modifier.height(10.dp))
                Skoolzz3DPrimaryButton(
                    onClick = {
                        if (newTitle.isNotBlank()) {
                            onAddHomework(newTitle.trim(), newCe.ifBlank { "Ohne CE" }, newDesc.trim(), newDays.toIntOrNull() ?: 2)
                            newTitle = ""
                            newDesc = ""
                        }
                    },
                    enabled = newTitle.isNotBlank(),
                    modifier = Modifier.fillMaxWidth().testTag("hw_add_button")
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Aufgabe speichern", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        if (filtered.isEmpty()) {
            item {
                Skoolzz3DUnderglowCard(glowColor = ext.underglowTertiary) {
                    DepthWellSurface {
                        Text("Keine passenden Aufgaben in dieser Ansicht.", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text("Füge oben eine Aufgabe hinzu oder scanne ein Arbeitsblatt.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        } else {
            items(filtered, key = { it.id }) { item ->
                val isOverdue = !item.isCompleted && item.dueEpochMillis < System.currentTimeMillis()
                Skoolzz3DUnderglowCard(
                    glowColor = if (item.isCompleted) EmeraldAccent else if (isOverdue) OverdueRed else ext.underglowTertiary
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                Skoolzz3DBadgePill(text = item.ceCode.ifBlank { "Ohne CE" })
                                Text(
                                    text = if (item.isCompleted) "Erledigt" else "Fällig: ${dateFmt.format(Date(item.dueEpochMillis))}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isOverdue) OverdueRed else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(item.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        if (item.isCompleted) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Erledigt", tint = EmeraldAccent)
                        }
                    }

                    if (item.description.isNotBlank()) {
                        Spacer(Modifier.height(8.dp))
                        DepthWellSurface(contentPadding = PaddingValues(10.dp)) {
                            Text(item.description, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Skoolzz3DSecondaryButton(
                            onClick = { previewItem = item },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 7.dp)
                        ) {
                            Icon(Icons.Default.Visibility, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(5.dp))
                            Text("Vorschau")
                        }
                        Skoolzz3DSecondaryButton(
                            onClick = { onHandoffGmail(item.title) },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 7.dp)
                        ) {
                            Icon(Icons.Default.Email, contentDescription = null, tint = OverdueRed, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(5.dp))
                            Text("Per Gmail abgeben")
                        }
                        if (!item.isCompleted) {
                            Skoolzz3DPrimaryButton(
                                onClick = { onCompleteHomework(item) },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 7.dp)
                            ) {
                                Text("Erledigen", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(Modifier.height(92.dp)) }
    }

    previewItem?.let { item ->
        AlertDialog(
            onDismissRequest = { previewItem = null },
            title = { Text(item.title, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Skoolzz3DBadgePill(text = item.ceCode.ifBlank { "PFA 26.27b" })
                    DepthWellSurface {
                        Text(
                            text = item.description.ifBlank { "Arbeitsblatt / Abgabe für Klasse PFA 26.27b." },
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Text(
                        text = "Abgabeziel: ${dateFmt.format(Date(item.dueEpochMillis))}",
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    val t = item.title
                    previewItem = null
                    onHandoffGmail(t)
                }) { Text("Per Gmail abgeben") }
            },
            dismissButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    TextButton(onClick = {
                        val t = item.title
                        previewItem = null
                        onHandoffWhatsApp(t)
                    }) { Text("Per WhatsApp") }
                    TextButton(onClick = { previewItem = null }) { Text("Schließen") }
                }
            }
        )
    }
}

@Composable
fun FlashcardsScreen(
    decks: List<FlashcardDeckEntity>,
    aiState: AiUiState,
    parseCards: (String) -> List<GeneratedFlashcard>,
    onEnsureStarterDecks: () -> Unit,
    onOpenMenu: () -> Unit,
    onBack: () -> Unit,
    onRecordAnswer: (FlashcardDeckEntity, Int, Boolean) -> Unit,
    onGenerateDeck: (String, String, String) -> Unit,
    onClearAiState: () -> Unit
) {
    BackHandler { onBack() }

    LaunchedEffect(Unit) {
        onEnsureStarterDecks()
    }

    var selectedDeckIndex by remember { mutableIntStateOf(0) }
    var currentCardIndex by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var genTopic by remember { mutableStateOf("") }
    var genCe by remember { mutableStateOf("CE 03") }
    var genContext by remember { mutableStateOf("") }

    val safeDeckIdx = selectedDeckIndex.coerceIn(0, (decks.size - 1).coerceAtLeast(0))
    val activeDeck = decks.getOrNull(safeDeckIdx)
    val cards = remember(activeDeck) { activeDeck?.let { parseCards(it.cardsJson) } ?: emptyList() }
    val safeCardIdx = currentCardIndex.coerceIn(0, (cards.size - 1).coerceAtLeast(0))
    val activeCard = cards.getOrNull(safeCardIdx)

    val flipRotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(360),
        label = "card_flip"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("flashcards_screen"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(onClick = onBack, modifier = Modifier.minimumInteractiveComponentSize()) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Zurück")
                    }
                    IconButton(onClick = onOpenMenu, modifier = Modifier.minimumInteractiveComponentSize()) {
                        Icon(Icons.Default.Menu, contentDescription = "Menü öffnen")
                    }
                    Column {
                        Text("KI-Lernkarten", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text("Spaced Repetition • PFA 26.27b", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Skoolzz3DPrimaryButton(
                    onClick = { showCreateDialog = true },
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("flashcards_ai_new_button")
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("KI-Deck", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }

        if (aiState !is AiUiState.Idle) {
            item {
                Skoolzz3DUnderglowCard(glowColor = PinkAccent) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        when (aiState) {
                            is AiUiState.Loading -> {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                    Text("Erstelle Lernkarten: ${aiState.taskName}…")
                                }
                            }
                            is AiUiState.Success -> Text(aiState.text, modifier = Modifier.weight(1f))
                            is AiUiState.Error -> Text(aiState.message, color = OverdueRed, modifier = Modifier.weight(1f))
                            is AiUiState.Streaming -> Text(aiState.text, modifier = Modifier.weight(1f))
                            else -> Unit
                        }
                        TextButton(onClick = onClearAiState) { Text("OK") }
                    }
                }
            }
        }

        if (decks.isNotEmpty()) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(decks.indices.toList()) { idx ->
                        val deck = decks[idx]
                        val selected = idx == safeDeckIdx
                        Skoolzz3DUnderglowCard(
                            glowColor = if (selected) MaterialTheme.colorScheme.primary else PinkAccent,
                            onClick = {
                                selectedDeckIndex = idx
                                currentCardIndex = 0
                                isFlipped = false
                            },
                            modifier = Modifier.width(210.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Skoolzz3DBadgePill(text = deck.ceCode)
                                Text("${deck.masteryPercent}%", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(deck.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Spacer(Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { (deck.masteryPercent / 100f).coerceIn(0f, 1f) },
                                modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape)
                            )
                        }
                    }
                }
            }
        }

        if (activeDeck != null && activeCard != null) {
            item {
                Skoolzz3DUnderglowCard(
                    glowColor = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            cameraDistance = 12f * density
                            rotationY = if (flipRotation > 90f) flipRotation - 180f else flipRotation
                        }
                        .clickable { isFlipped = !isFlipped }
                        .testTag("flashcard_interactive_card")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Skoolzz3DBadgePill(text = if (isFlipped) "ANTWORT" else "FRAGE • ${safeCardIdx + 1}/${cards.size}")
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Default.Flip, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
                            Text("Tippen zum Umdrehen", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    DepthWellSurface(contentPadding = PaddingValues(18.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (isFlipped) activeCard.back else activeCard.front,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = if (isFlipped) FontWeight.SemiBold else FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    HorizontalDivider()
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Skoolzz3DSecondaryButton(
                            onClick = {
                                onRecordAnswer(activeDeck, safeCardIdx, false)
                                isFlipped = false
                                currentCardIndex = (safeCardIdx + 1) % cards.size
                            },
                            modifier = Modifier.weight(1f).testTag("flashcard_again_btn")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Nochmal", fontWeight = FontWeight.Bold)
                        }
                        Skoolzz3DPrimaryButton(
                            onClick = {
                                onRecordAnswer(activeDeck, safeCardIdx, true)
                                isFlipped = false
                                currentCardIndex = (safeCardIdx + 1) % cards.size
                            },
                            modifier = Modifier.weight(1f).testTag("flashcard_known_btn")
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Gewusst", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
        item { Spacer(Modifier.height(92.dp)) }
    }

    if (showCreateDialog) {
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            icon = { Icon(Icons.Default.Style, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
            title = { Text("KI-Lernkarten generieren") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Skoolzz3DTextField(value = genTopic, onValueChange = { genTopic = it }, label = "Thema (z. B. Dekubitusprophylaxe)")
                    Skoolzz3DTextField(value = genCe, onValueChange = { genCe = it }, label = "CE-Lernfeld (z. B. CE 04)")
                    Skoolzz3DTextField(
                        value = genContext,
                        onValueChange = { genContext = it },
                        label = "Optionale Stichpunkte / Text",
                        singleLine = false,
                        minLines = 3
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    val topic = genTopic.ifBlank { "Pflegefachassistenz Prüfungswissen" }
                    showCreateDialog = false
                    onGenerateDeck(topic, genCe, genContext)
                    genTopic = ""
                    genContext = ""
                }) { Text("Mit Gemini erstellen") }
            },
            dismissButton = {
                TextButton(onClick = { showCreateDialog = false }) { Text("Abbrechen") }
            }
        )
    }
}
