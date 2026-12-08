package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.OnboardingTimetableScanStatus
import com.example.ui.components.AiAttachmentBar
import com.example.ui.components.DepthWellSurface
import com.example.ui.components.KoolzzBrandWordmark
import com.example.ui.components.KoolzzTeamIconBadge
import com.example.ui.components.PillSegmentedTabs
import com.example.ui.components.Skoolzz3DBadgePill
import com.example.ui.components.Skoolzz3DPrimaryButton
import com.example.ui.components.Skoolzz3DSecondaryButton
import com.example.ui.components.Skoolzz3DTextField
import com.example.ui.components.Skoolzz3DUnderglowCard
import com.example.ui.theme.AlataFamily
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.KoolzzBrandEmerald
import com.example.ui.theme.KoolzzBrandPurple
import com.example.ui.theme.KoolzzBrandPurpleBorder
import com.example.ui.theme.KoolzzIntroCyan
import com.example.ui.theme.KoolzzOverlayDark
import com.example.ui.theme.KoolzzStageDark
import com.example.ui.theme.LocalSkoolzzColors
import com.example.ui.theme.OverdueRed
import com.example.ui.theme.SourceCodeProFamily
import com.example.util.AiAttachmentItem

/**
 * Registrierung, Anmeldung & Ersteinrichtung ausschließlich in Tablet- und Smartphone-Haupt-App.
 * Schritt 2 nutzt den KI-Stundenplan-Scan: Während der Nutzer Schritt 3 abschließt, legt die KI
 * im Hintergrund die ersten CE-Fächer mit Lehrkräften und ausgefüllte CE-Mappen an.
 */
@Composable
fun OnboardingSetupOverlay(
    timetableScanStatus: OnboardingTimetableScanStatus = OnboardingTimetableScanStatus(),
    onStartTimetableScan: (List<AiAttachmentItem>) -> Unit = {},
    onCompleteSetup: (
        email: String,
        displayName: String,
        password: String,
        avatarIndex: Int,
        lockAvatar: Boolean,
        appPin: String,
        enablePin: Boolean,
        supabaseUrl: String,
        supabaseAnonKey: String,
        timetableAttachments: List<AiAttachmentItem>
    ) -> Unit,
    onSignIn: (
        email: String,
        passwordOrPin: String,
        supabaseUrl: String,
        supabaseAnonKey: String,
        onResult: (Boolean, String) -> Unit
    ) -> Unit
) {
    var authTab by remember { mutableIntStateOf(0) } // 0 = Registrieren, 1 = Anmelden
    var step by remember { mutableIntStateOf(0) }

    var email by remember { mutableStateOf("") }
    var displayName by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var avatarIndex by remember { mutableIntStateOf(0) }
    var lockAvatar by remember { mutableStateOf(false) }

    var enablePin by remember { mutableStateOf(false) }
    var appPin by remember { mutableStateOf("") }

    var timetableAttachments by remember { mutableStateOf<List<AiAttachmentItem>>(emptyList()) }

    var supabaseUrl by remember { mutableStateOf("") }
    var supabaseAnonKey by remember { mutableStateOf("") }

    var loginEmail by remember { mutableStateOf("") }
    var loginSecret by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf<String?>(null) }
    var isSigningIn by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                    )
                )
            )
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(20.dp)
            .testTag("onboarding_setup_overlay"),
        contentAlignment = Alignment.Center
    ) {
        Skoolzz3DUnderglowCard(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 560.dp),
            glowColor = LocalSkoolzzColors.current.underglowPrimary
        ) {
            var introReplayToken by remember { mutableIntStateOf(0) }
            val introScale = remember(introReplayToken) { Animatable(1.12f) }
            val introAlpha = remember(introReplayToken) { Animatable(0f) }
            LaunchedEffect(introReplayToken) {
                introAlpha.animateTo(1f, tween(650))
                introScale.animateTo(1f, tween(900))
            }

            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Stitch Style 09 Brand Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        KoolzzTeamIconBadge(size = 42.dp, cornerRadius = 12.dp)
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            KoolzzBrandWordmark(fontSize = 18.sp)
                            Text(
                                text = "LIQUID SMOKE TRIP • HAUPT-APP",
                                fontSize = 10.sp,
                                fontFamily = SourceCodeProFamily,
                                fontWeight = FontWeight.Bold,
                                color = KoolzzBrandPurple
                            )
                        }
                    }
                    Skoolzz3DSecondaryButton(
                        onClick = { introReplayToken++ },
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text("↻ Intro", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = KoolzzBrandPurple)
                    }
                }

                // Style 09 Animated Mini-Intro Stage
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = KoolzzStageDark,
                    border = BorderStroke(1.4.dp, KoolzzBrandPurpleBorder.copy(alpha = 0.72f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(106.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_skoolzz_logo),
                            contentDescription = "\$koolZZ.HS Style 09 Intro Stage",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = introScale.value
                                    scaleY = introScale.value
                                    alpha = introAlpha.value * 0.72f
                                }
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            KoolzzOverlayDark.copy(alpha = 0.45f),
                                            KoolzzBrandPurple.copy(alpha = 0.22f),
                                            KoolzzOverlayDark.copy(alpha = 0.86f)
                                        )
                                    )
                                )
                        )
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            KoolzzBrandWordmark(fontSize = 24.sp, centerColor = Color.White)
                            Text(
                                text = "LERNWERKBANK • PFA 26.27B",
                                fontSize = 10.sp,
                                fontFamily = SourceCodeProFamily,
                                color = KoolzzIntroCyan,
                                letterSpacing = 1.6.sp
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Willkommen bei \$koolZZ.HS",
                        style = MaterialTheme.typography.titleLarge,
                        fontFamily = AlataFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Skoolzz3DBadgePill(text = "HAUPT-APP")
                }

                DepthWellSurface {
                    Text(
                        text = "Registriere dein Lernkonto oder melde dich an. Uhr- & Scanner-App werden danach bequem per QR-Code gekoppelt.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                PillSegmentedTabs(
                    tabs = listOf("Registrieren", "Anmelden"),
                    selectedIndex = authTab,
                    onSelect = { authTab = it }
                )

                if (authTab == 1) {
                    Text(
                        text = "Anmelden mit bestehendem Konto",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Skoolzz3DTextField(
                        value = loginEmail,
                        onValueChange = { loginEmail = it; loginError = null },
                        label = "E-Mail-Adresse",
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Skoolzz3DTextField(
                        value = loginSecret,
                        onValueChange = { loginSecret = it; loginError = null },
                        label = "Passwort oder 4-stellige App-PIN",
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Skoolzz3DTextField(
                        value = supabaseUrl,
                        onValueChange = { supabaseUrl = it },
                        label = "Supabase Projekt-URL (optional für Sync)",
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Skoolzz3DTextField(
                        value = supabaseAnonKey,
                        onValueChange = { supabaseAnonKey = it },
                        label = "Supabase Anon Key (optional)",
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (loginError != null) {
                        Text(loginError!!, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.labelSmall)
                    }
                    Skoolzz3DPrimaryButton(
                        enabled = !isSigningIn && loginEmail.isNotBlank() && loginSecret.length >= 4,
                        onClick = {
                            isSigningIn = true
                            loginError = null
                            onSignIn(loginEmail, loginSecret, supabaseUrl, supabaseAnonKey) { ok, msg ->
                                isSigningIn = false
                                if (!ok) loginError = msg
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("auth_login_button")
                    ) {
                        Text(if (isSigningIn) "Prüfe Anmeldung…" else "Anmelden & App öffnen", color = Color.White, fontWeight = FontWeight.SemiBold)
                    }
                } else {
                    Text(
                        text = "Schritt ${step + 1} von 3 • Neues Konto einrichten",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    when (step) {
                        0 -> {
                            Text("1. Dein Profil & Zugangsdaten", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Skoolzz3DTextField(
                                value = email,
                                onValueChange = { email = it },
                                label = "Eigene E-Mail-Adresse",
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Skoolzz3DTextField(
                                value = displayName,
                                onValueChange = { displayName = it },
                                label = "Anzeigename",
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Skoolzz3DTextField(
                                value = password,
                                onValueChange = { password = it },
                                label = "Konto-Passwort (mind. 6 Zeichen)",
                                visualTransformation = PasswordVisualTransformation(),
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text("Profilbild auswählen:", style = MaterialTheme.typography.labelSmall)
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf("Pflege-Stern", "Herz-Puls", "Buch-Neon").forEachIndexed { idx, label ->
                                    FilterChip(
                                        selected = avatarIndex == idx,
                                        onClick = { avatarIndex = idx },
                                        label = { Text(label) }
                                    )
                                }
                            }
                            DepthWellSurface {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Profilbild fest sperren (später nicht änderbar)", style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                    Switch(checked = lockAvatar, onCheckedChange = { lockAvatar = it })
                                }
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("4-stellige App-PIN aktivieren", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                                    Switch(checked = enablePin, onCheckedChange = { enablePin = it })
                                }
                            }
                            if (enablePin) {
                                Skoolzz3DTextField(
                                    value = appPin,
                                    onValueChange = { appPin = it.filter(Char::isDigit).take(4) },
                                    label = "Eigene 4-stellige PIN festlegen",
                                    visualTransformation = PasswordVisualTransformation(),
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }

                        1 -> {
                            Text(
                                text = "2. Stundenplan scannen (KI richtet Mappen ein)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            DepthWellSurface {
                                Text(
                                    text = "Scanne oder lade deinen Stundenplan als Foto oder PDF hoch. Während du den Rest erledigst, legt die KI bereits deine ersten CE-Fächer mit Lehrkräften an und heftet direkt ausgefüllte Start-Mappen ein.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            AiAttachmentBar(
                                attachments = timetableAttachments,
                                onAddAttachment = { item -> timetableAttachments = timetableAttachments + item },
                                onRemoveAttachment = { id -> timetableAttachments = timetableAttachments.filterNot { it.id == id } },
                                title = "Hier Stundenplan scannen oder hochladen"
                            )

                            if (timetableAttachments.isEmpty() && timetableScanStatus.statusText.isBlank()) {
                                Text(
                                    text = "Optional: Wenn du ohne Scan fortfährst, bleibt alles bei 0 und du kannst deinen Stundenplan jederzeit später importieren.",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            if (timetableAttachments.isNotEmpty() || timetableScanStatus.statusText.isNotBlank()) {
                                OnboardingBackgroundAiStatusCard(
                                    status = timetableScanStatus,
                                    attachmentCount = timetableAttachments.size
                                )
                            }
                        }

                        2 -> {
                            Text("3. Cloud-Sync (optional • Standard: offline)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            if (timetableScanStatus.isRunning || timetableScanStatus.isCompleted || timetableScanStatus.isError || timetableAttachments.isNotEmpty()) {
                                OnboardingBackgroundAiStatusCard(
                                    status = timetableScanStatus,
                                    attachmentCount = timetableAttachments.size
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
                            ) {
                                Text(
                                    text = "Ohne Zugangsdaten bleibt alles sicher lokal. Dein Fachbuch (S. 0–688) ist bereits bereit.",
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                            Skoolzz3DTextField(
                                value = supabaseUrl,
                                onValueChange = { supabaseUrl = it },
                                label = "Supabase Projekt-URL (optional)",
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Skoolzz3DTextField(
                                value = supabaseAnonKey,
                                onValueChange = { supabaseAnonKey = it },
                                label = "Supabase Anon Key (optional)",
                                visualTransformation = PasswordVisualTransformation(),
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    Spacer(Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        if (step > 0) {
                            Skoolzz3DSecondaryButton(onClick = { step -= 1 }) { Text("Zurück", fontWeight = FontWeight.SemiBold) }
                        } else {
                            Spacer(Modifier.width(1.dp))
                        }

                        if (step < 2) {
                            val canAdvance = step != 0 ||
                                ((password.isEmpty() || password.length >= 6) && (!enablePin || appPin.length == 4))
                            Skoolzz3DPrimaryButton(
                                enabled = canAdvance,
                                onClick = {
                                    if (step == 1 && timetableAttachments.isNotEmpty()) {
                                        onStartTimetableScan(timetableAttachments)
                                    }
                                    step += 1
                                },
                                modifier = Modifier.testTag("onboarding_next_button")
                            ) {
                                Text(
                                    text = if (step == 1 && timetableAttachments.isNotEmpty()) {
                                        "KI starten & weiter"
                                    } else {
                                        "Weiter"
                                    },
                                    color = Color.White,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        } else {
                            Skoolzz3DPrimaryButton(
                                onClick = {
                                    onCompleteSetup(
                                        email,
                                        displayName,
                                        password,
                                        avatarIndex,
                                        lockAvatar,
                                        appPin,
                                        enablePin,
                                        supabaseUrl,
                                        supabaseAnonKey,
                                        timetableAttachments
                                    )
                                },
                                modifier = Modifier.testTag("onboarding_finish_button")
                            ) { Text("Registrierung abschließen", color = Color.White, fontWeight = FontWeight.SemiBold) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OnboardingBackgroundAiStatusCard(
    status: OnboardingTimetableScanStatus,
    attachmentCount: Int
) {
    val borderColor = when {
        status.isError -> OverdueRed.copy(alpha = 0.6f)
        status.isCompleted -> EmeraldAccent.copy(alpha = 0.65f)
        else -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f)
    }
    val containerColor = when {
        status.isError -> OverdueRed.copy(alpha = 0.08f)
        status.isCompleted -> EmeraldAccent.copy(alpha = 0.10f)
        else -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.08f)
    }
    val displayText = status.statusText.ifBlank {
        "$attachmentCount Stundenplan-Datei(en) bereit. Mit „KI starten & weiter“ legt die KI deine CE-Fächer, Lehrkräfte & ersten Mappen direkt im Hintergrund an."
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.2.dp, borderColor),
        color = containerColor,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("onboarding_timetable_ai_status")
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            when {
                status.isRunning -> CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    strokeWidth = 2.2.dp,
                    color = MaterialTheme.colorScheme.secondary
                )
                status.isCompleted -> Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "KI-Einrichtung abgeschlossen",
                    tint = EmeraldAccent,
                    modifier = Modifier.size(20.dp)
                )
                status.isError -> Icon(
                    imageVector = Icons.Default.ErrorOutline,
                    contentDescription = "KI-Hinweis",
                    tint = OverdueRed,
                    modifier = Modifier.size(20.dp)
                )
                else -> Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = "KI bereit",
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = displayText,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
