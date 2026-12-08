package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.HomeworkEntity
import com.example.data.local.LearningMaterialEntity
import com.example.data.preferences.UserSettingsState
import com.example.ui.components.DepthWellSurface
import com.example.ui.components.PillSegmentedTabs
import com.example.ui.components.Skoolzz3DBadgePill
import com.example.ui.components.Skoolzz3DIconBadgeTile
import com.example.ui.components.Skoolzz3DPrimaryButton
import com.example.ui.components.Skoolzz3DSecondaryButton
import com.example.ui.components.Skoolzz3DTextField
import com.example.ui.components.Skoolzz3DUnderglowCard
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.OverdueRed

private data class FocusTeacherContact(val name: String, val email: String, val subject: String)

private val TeacherContacts = listOf(
    FocusTeacherContact("Fr. Dr. Weber", "weber@pflegeschule-pfa.de", "CE 01 & CE 03 Anatomie"),
    FocusTeacherContact("Hr. Becker", "becker@pflegeschule-pfa.de", "CE 02 Hygiene"),
    FocusTeacherContact("Fr. Lindner", "lindner@pflegeschule-pfa.de", "Praxisanleitung PFA")
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GmailSubmissionScreen(
    settings: UserSettingsState,
    materials: List<LearningMaterialEntity>,
    homework: List<HomeworkEntity>,
    preselectedTitle: String?,
    onOpenMenu: () -> Unit,
    onBack: () -> Unit,
    onUpdateGmail: (String) -> Unit,
    onShowBanner: (String) -> Unit,
    onClearPreselected: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    var gmailAddress by remember(settings.linkedGmailEmail) { mutableStateOf(settings.linkedGmailEmail) }
    var recipient by remember { mutableStateOf(TeacherContacts.first().email) }
    var subject by remember { mutableStateOf("Abgabe PFA 26.27b: ") }
    var body by remember { mutableStateOf("Sehr geehrte(r) Dozent(in),\n\nanbei sende ich meine ausgearbeitete Abgabe aus \$koolZZ HS.\n\nFreundliche Grüße\n${settings.displayName.ifBlank { "Schüler(in) PFA 26.27b" }}") }
    var selectedAttachment by remember { mutableStateOf(preselectedTitle ?: materials.firstOrNull()?.title ?: "Collegeblock-Notiz") }
    var inboxCheckedStatus by remember { mutableStateOf("Postfach verbunden • Keine ungelesenen Rückfragen") }

    LaunchedEffect(preselectedTitle) {
        if (!preselectedTitle.isNullOrBlank()) {
            selectedAttachment = preselectedTitle
            subject = "Abgabe PFA 26.27b: $preselectedTitle"
            onClearPreselected()
        }
    }

    val attachmentCandidates = remember(materials, homework) {
        (homework.map { it.title } + materials.map { it.title }).distinct().take(6)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("gmail_submission_screen"),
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
                        Text("Gmail & Lehrer-Abgabe", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text("Direktversand an Lehrkräfte • PFA 26.27b", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Skoolzz3DIconBadgeTile(
                    icon = Icons.Default.Email,
                    iconTint = OverdueRed,
                    glowColor = OverdueRed,
                    contentDescription = "Gmail"
                )
            }
        }

        item {
            Skoolzz3DUnderglowCard(glowColor = OverdueRed) {
                Text("Verknüpftes Gmail-Postfach", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Skoolzz3DTextField(
                        value = gmailAddress,
                        onValueChange = { gmailAddress = it },
                        label = "Dein Gmail-Konto",
                        modifier = Modifier.weight(1f)
                    )
                    Skoolzz3DSecondaryButton(
                        onClick = {
                            onUpdateGmail(gmailAddress)
                            inboxCheckedStatus = "Synchronisiert mit $gmailAddress"
                        },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Icon(Icons.Default.Sync, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Prüfen")
                    }
                }
                Spacer(Modifier.height(8.dp))
                DepthWellSurface(contentPadding = PaddingValues(10.dp)) {
                    Text(inboxCheckedStatus, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        item {
            Skoolzz3DUnderglowCard(glowColor = MaterialTheme.colorScheme.primaryContainer) {
                Text("Lehrkraft wählen & verfassen", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    TeacherContacts.forEach { t ->
                        val active = recipient.equals(t.email, ignoreCase = true)
                        Surface(
                            shape = CircleShape,
                            color = if (active) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.2.dp, if (active) MaterialTheme.colorScheme.primary else Color.White),
                            modifier = Modifier.clickable { recipient = t.email }
                        ) {
                            Text(
                                text = "${t.name} (${t.subject})",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (active) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                Skoolzz3DTextField(value = recipient, onValueChange = { recipient = it }, label = "Empfänger E-Mail")
                Spacer(Modifier.height(8.dp))
                Skoolzz3DTextField(value = subject, onValueChange = { subject = it }, label = "Betreff")
                Spacer(Modifier.height(8.dp))
                Text("Angehängtes Lernmaterial", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    attachmentCandidates.forEach { candidate ->
                        val selected = selectedAttachment == candidate
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.2.dp, if (selected) MaterialTheme.colorScheme.primary else Color.White),
                            modifier = Modifier.clickable {
                                selectedAttachment = candidate
                                subject = "Abgabe PFA 26.27b: $candidate"
                            }
                        ) {
                            Row(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.AttachFile, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(candidate, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Skoolzz3DTextField(
                    value = body,
                    onValueChange = { body = it },
                    label = "Nachricht",
                    singleLine = false,
                    minLines = 4
                )
                Spacer(Modifier.height(10.dp))
                Skoolzz3DPrimaryButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("mailto:")
                            putExtra(Intent.EXTRA_EMAIL, arrayOf(recipient.trim()))
                            putExtra(Intent.EXTRA_SUBJECT, subject.trim())
                            putExtra(Intent.EXTRA_TEXT, "$body\n\n[Anhang aus \$koolZZ HS: $selectedAttachment]")
                        }
                        runCatching {
                            context.startActivity(Intent.createChooser(intent, "Abgabe per Gmail senden"))
                        }.onFailure {
                            onShowBanner("Abgabe an ${recipient.trim()} vorbereitet (kein Mail-Client aktiv).")
                        }
                    },
                    modifier = Modifier.fillMaxWidth().testTag("gmail_send_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null, tint = Color.White, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Per Gmail abgeben", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
        item { Spacer(Modifier.height(92.dp)) }
    }
}

private data class FocusChatBubble(val sender: String, val text: String, val time: String, val isMine: Boolean)

@Composable
fun WhatsAppFocusScreen(
    materials: List<LearningMaterialEntity>,
    preselectedTitle: String?,
    onOpenMenu: () -> Unit,
    onBack: () -> Unit,
    onShowBanner: (String) -> Unit,
    onClearPreselected: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    var activeChatTab by remember { mutableIntStateOf(0) }
    var draft by remember { mutableStateOf("") }
    var attachedTitle by remember { mutableStateOf(preselectedTitle) }

    LaunchedEffect(preselectedTitle) {
        if (!preselectedTitle.isNullOrBlank()) {
            attachedTitle = preselectedTitle
            draft = "Hier ist unsere Lernnotiz: $preselectedTitle"
            onClearPreselected()
        }
    }

    val classMessages = remember {
        mutableStateListOf(
            FocusChatBubble("Lena", "Hat jemand die Vitalzeichen-Normwerte für morgen?", "08:12", false),
            FocusChatBubble("Du", "Ja, sind im Collegeblock unter CE 03 gesichert.", "08:14", true)
        )
    }
    val friendMessages = remember {
        mutableStateListOf(
            FocusChatBubble("Freundin", "Lernen wir nach der Pause kurz CE 02?", "10:02", false),
            FocusChatBubble("Du", "Gern! Ich schick dir gleich die Übersicht.", "10:04", true)
        )
    }
    val currentMessages = if (activeChatTab == 0) classMessages else friendMessages

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("whatsapp_focus_screen"),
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
                        Text("WhatsApp-Fokus", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text("Whitelist: Nur 2 erlaubte Lern-Chats", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Skoolzz3DIconBadgeTile(
                    icon = Icons.Default.Chat,
                    iconTint = EmeraldAccent,
                    glowColor = EmeraldAccent,
                    contentDescription = "WhatsApp Fokus"
                )
            }
        }

        item {
            Skoolzz3DUnderglowCard(glowColor = EmeraldAccent) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Security, contentDescription = null, tint = EmeraldAccent)
                    Text(
                        text = "Ablenkungsschutz aktiv: Status, Kanäle und alle übrigen Gruppen bleiben während des Fokusmodus blockiert.",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        item {
            PillSegmentedTabs(
                tabs = listOf("Klassengruppe PFA 26.27b", "Freundin"),
                selectedIndex = activeChatTab,
                onSelect = { activeChatTab = it }
            )
        }

        item {
            Skoolzz3DUnderglowCard(glowColor = MaterialTheme.colorScheme.primaryContainer) {
                DepthWellSurface(contentPadding = PaddingValues(12.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        currentMessages.forEach { msg ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = if (msg.isMine) Arrangement.End else Arrangement.Start
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (msg.isMine) MaterialTheme.colorScheme.secondaryContainer else Color.White,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                ) {
                                    Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                                        Text("${msg.sender} • ${msg.time}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                        Text(msg.text, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))
                if (!attachedTitle.isNullOrBlank()) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Skoolzz3DBadgePill(text = "Anhang: $attachedTitle")
                    }
                    Spacer(Modifier.height(6.dp))
                } else if (materials.isNotEmpty()) {
                    Skoolzz3DSecondaryButton(
                        onClick = { attachedTitle = materials.first().title },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.Default.AttachFile, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Letzte Lernnotiz anhängen")
                    }
                    Spacer(Modifier.height(6.dp))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Skoolzz3DTextField(
                        value = draft,
                        onValueChange = { draft = it },
                        label = "Nachricht an ${if (activeChatTab == 0) "Klassengruppe" else "Freundin"}",
                        modifier = Modifier.weight(1f)
                    )
                    Skoolzz3DPrimaryButton(
                        onClick = {
                            val clean = draft.trim()
                            if (clean.isNotBlank()) {
                                val textWithAttachment = if (attachedTitle.isNullOrBlank()) clean else "$clean [$attachedTitle]"
                                currentMessages.add(FocusChatBubble("Du", textWithAttachment, "Jetzt", true))
                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, textWithAttachment)
                                    setPackage("com.whatsapp")
                                }
                                runCatching { context.startActivity(shareIntent) }.onFailure {
                                    onShowBanner("Nachricht im Fokus-Chat gespeichert.")
                                }
                                draft = ""
                                attachedTitle = null
                            }
                        },
                        enabled = draft.isNotBlank(),
                        modifier = Modifier.testTag("whatsapp_send_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Senden", tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
        item { Spacer(Modifier.height(92.dp)) }
    }
}
