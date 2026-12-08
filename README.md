# $koolZZ HS -- Master-README

**Dokumenttyp:** Zentrale Projekt- und Produktdokumentation  
**Stand:** 08.12.2026 (Version 2.0 / `versionCode = 2`)  
**Projektstatus:** Implementiert (Multi-Modul Android / Kotlin / Jetpack Compose); Haupt-App (`:app`), Companion-Apps (`:apps:scanner-app`, `:apps:smartwatch-app`), kompakte Release-/Dist-APKs in `web/downloads/` sowie lokale JVM-Tests (`SkoolzzCoreLogicTest`, `ExampleUnitTest`) kompiliert und bestanden; Cloud-Datenbank, Auth & Sync laufen über Supabase, direkte Gemini-KI über Supabase Edge Function oder Firebase AI Logic  
**Geltungsbereich:** Haupt-App (Tablet & Smartphone), Scanner-App, Smartwatch-App, Sync-Bibliothek, Tablet-Kioskmodus (inkl. OS-Systemrechte), Tablet-zu-Uhr-Direktinstallation & Web-Download-Portal

---

## 1. Null-Start-Prinzip, Zero-CE Fachbuch-Basis & QR-Sperre (PFA 26.27b)

Seit Version 2.0 gilt durchgängig das **Ebenen-/Tiefen-Daylight-Glassmorphismus-System** mit **5 umschaltbaren Charakter-Designs** bei striktem Null-Start:
- **Registrieren & Anmelden nur in der Haupt-App (Tablet & Smartphone):** Nur Tablet- und Smartphone-Haupt-App ermöglichen Konto-Registrierung und Anmeldung (`OnboardingSetupOverlay` inkl. `$koolZZ HS`-Icon, E-Mail, Anzeigename, SHA-256-Kontopasswort, optionalem Profilbild, optionaler App-PIN, optionalem **KI-Stundenplan-Scan in Schritt 2**, bei dem die KI während Schritt 3 im Hintergrund automatisch Stundenplan, CE-Fächer mit Lehrkräften und erste ausgefüllte CE-Mappen anlegt, sowie optionalem Supabase-Sync).
- **Strikte QR-Only-Sperre auf Smartwatch-App & Scanner-App:** Nach Installation und Öffnen zeigen Smartwatch-App (`WatchQrOnlyLockScreen`) und Scanner-App (`ScannerQrOnlyLockScreen`) **ausschließlich einen scanbaren QR-Code** — keinerlei Menüs, Scans, Stundenpläne oder Funktionen sind sichtbar, bis die Haupt-App diesen QR-Code gescannt und die Kopplung bestätigt hat.
- **Zero-CE-Startzustand (nur das Fachbuch auf dem Tablet):** Vor der Erstellung eigener Fächer/Mappen befinden sich **keine vorbefüllten CE-Kapitel (`CE 01`, `CE 02`…), keine Arbeitsblätter, keine Ordner, kein Stundenplan, keine Aufgaben und keine CE-Filterchips** auf dem Tablet — ausschließlich das leere **Fachbuch Pflegefachassistent** (Cover S. 0 bis S. 688, erweiterbar per PDF-Import).
- **Nutzererstellte Mappe → automatische Kapitel-Zuteilung im Fachbuch:** Legt der Nutzer unter *CE-Lernordner → „+ Fach / Mappe erstellen“* ein eigenes Fach samt CE, optionalem Kapitelnamen und Seitenbereich (`Buchseite ab/bis`) an und drückt **„Erstellen“**, wird genau dieses eine Kapitel (`CeFolderEntity`) dynamisch dem Fachbuch-Inhaltsverzeichnis und den jeweiligen Buchseiten zugeordnet.
- Über **Einstellungen & Datenschutz → „Alles auf 0 zurücksetzen“** lässt sich die gesamte Datenbank inkl. Mappen jederzeit wieder auf Werkseinstellungen (nur leeres Fachbuch erhalten) zurücksetzen.

---

## 2. Ebenen-/Tiefen-Designsystem, 5 Charakter-Themes & Schwebende Overlays

- **5 umschaltbare Charakter-Designs (`AppThemeStyle` in `Theme.kt` / `Color.kt` / `SkoolzzPalette`):**
  1. **Original** (*Tageslicht-Glas*, Figur: *Pflege-Stern* — Kobaltblau `#0058BE` / Teal `#006A61`)
  2. **Feuerzeug** (*Sky & Flame*, Figur: *Feuerzeug* — Sky `#0369A1` / Flame `#C2410C`)
  3. **Bud** (*Forest & Lime*, Figur: *Bud* — Forest `#15803D` / Emerald `#047857`)
  4. **Cone** (*Retro Sunset*, Figur: *Cone* — Ocean `#0369A1` / Amber `#C2410C` auf `#FFFBEB`)
  5. **West Coast** (*Street & Crimson*, Figur: *West Coast* — Crimson `#B91C1C` / Navy `#1E3A8A`)
  Wechselbar über das Design-Band direkt auf dem Dashboard oder ausführlich über **Einstellungen & Datenschutz** (inkl. optionalem Dunkelmodus und Kontrast-/Schriftanpassung).
- **Einheitliche Typografie über alle 3 Apps (`:shared:design`):** Kombiniert **Sora** für markante Display-/Überschriften und Primärbuttons mit **Plus Jakarta Sans** für klare Fließtexte, Hinweise und Badges sowie **JetBrains Mono** gezielt für Countdown-Timer und Gerätecodes (`res/font/sora.ttf`, `plus_jakarta_sans.ttf`, `jetbrains_mono.ttf`).
- **4-Ebenen-Tiefe (`ShellComponents.kt`):**
  - *Ebene 0:* Design-spezifischer Multi-Radial-Verlauf mit räumlicher Punktmatrix (`SmokeAtmosphereBackground` bzw. `SkoolzzSharedBackdrop`).
  - *Ebene 1:* Abgesenkte Daten-Wannen (`DepthWellSurface` / `SkoolzzSharedDepthWell`).
  - *Ebene 2/3:* Glassmorphismus-Karten mit Top-Gloss und farbigem Radial-Underglow (`Skoolzz3DUnderglowCard` / `SkoolzzShared3DCard`).
  - *Ebene 4:* Schwebendes Glas-Dock (`SkoolzzGlassBottomDock` inkl. 3D-Fachbuch-Schalter), 3D-Bevel-Buttons (`Skoolzz3DPrimaryButton`, `Skoolzz3DSecondaryButton`) und 15-App-Starter-Raster (`SkoolzzOsAppsList`).
- **4 Schwebende Overlays (`StitchOverlays.kt`):**
  - `AodCrewOverlay`: Alle 5 Charakter-Figuren laufen animiert mit Chill-/Rauchpausen und optional abgedunkeltem Always-on-Display-Modus (`aodDimEnabled`) über das Dashboard.
  - `Floating3dBookWidget`: Schwebendes, verschiebbares 3D-Fachbuch-Mini-Fenster mit Doppelseiten-Ansicht, Zoom und Pinn-Funktion.
  - `PokeballStealthOverlay`: Verschiebbarer Pokéball-Launcher mit lautlosem Hintergrund-Timer, Stealth-Minimierung und Graustufen-Absturzstatus.
  - `Ki3dCompanionOverlay`: Interaktiver 3D-KI-Begleiter passend zum aktiven Charakter-Design mit Sprechblase, *Seite scannen*, *Rundgang* und *Klick-Ziel*-Modus.
- **Neue Fach- & Kommunikationsbereiche:**
  - `HomeworkScreen` (`AppSection.HAUSAUFGABEN`): Filterbar (*Alle / Offen / Überfällig / Erledigt*), Kalender-Sync und Direktübergabe an Gmail/WhatsApp.
  - `FlashcardsScreen` (`AppSection.LERNKARTEN`, `FlashcardDeckEntity` in Room DB v7): Spaced-Repetition-Decks mit Flip-Karten und KI-Generator (`SkoolzzAiRepository.generateFlashcardDeck`).
  - `GmailSubmissionScreen` (`AppSection.GMAIL_ABGABE`): Lehrer-Abgabe & Postfach-Ansicht (Standard `pfa26.27b@gmail.com`) mit Anhangs-Übergabe aus Docs/Scanner/Hausaufgaben.
  - `WhatsAppFocusScreen` (`AppSection.WHATSAPP_FOKUS`): Ablenkungsfreier Chat-Fokus mit ausschließlich zwei festen Kanälen (*Klassengruppe PFA 26.27b* und *Freundin*) plus Teilen-Intent.

---

## 3. Modulstruktur & Apps

| Modul | Zielgerät | Paket-ID | Funktion |
|---|---|---|---|
| `app` | Tablet & Smartphone (responsiv) | `com.aistudio.applet.whjcof` | 5 Charakter-Themes, 4 Floating-Overlays, 15-App-Starter + 6 Android-Launcher-Aliases, Registrierung/Anmeldung, Live-QR-Kamera-Kopplung, animierter linierter Stift-/Tastatur-Collegeblock + KI-Handschrifterkennung, KI Foto-/Datei-Auslese, 2D-POV Fachbuch (S. 0–688), Hausaufgaben, KI-Lernkarten (Room v7), Gmail-Abgabe, WhatsApp-Fokus, Stundenplan, Kiosk-/Schulmodus, Geräte-Sync |
| `apps/scanner-app` | Android-Smartphone (`minSdk 24`) | `com.aistudio.skoolzzhs.scanner.mpqvxz` | Adaptives App-Icon; Ebenen-/Tiefen-Daylight-Design + Sora/Plus-Jakarta-Sans-Typografie; vor Kopplung: **nur QR-Code-Sperre** (`ScannerQrOnlyLockScreen`); danach CameraX-Scan, ML Kit OCR & QR, 3D-Bevel-Karten/-Buttons, Seitensortierung/-Löschung/-Neuaufnahme, `DocumentPerspectiveHelper`-Entzerrung, Doppeltipp-Vorschau, PDF-Export, `.enc`-Transfer & Fern-Sperrprüfung |
| `apps/smartwatch-app` | Wear OS (`minSdk 26`) | `com.aistudio.skoolzzhs.watch.mpqvxz` | Adaptives App-Icon; Ebenen-/Tiefen-Daylight-Design + Sora/Plus-Jakarta-Sans-Typografie; vor Kopplung: **nur QR-Code-Sperre** (`WatchQrOnlyLockScreen`); danach 3-Tab Wear OS `HorizontalPager` (*Fach*, *Spicker*, *QR & Tasks*) mit klickbarer Pill-Leiste, 3D-Bevel-Buttons, Pausen-Timer, Hausaufgaben-Abhaken mit Rücksync, 10-/5-Min-Vibrationen, `BackHandler` & Fern-Sperrprüfung |
| `shared/data` | Gemeinsam | – | Verträge, `QrMatrixHelper` (ISO-18004 v3), `DocumentPerspectiveHelper`, Kopplungs-Payload & 6-stelliger Bestätigungscode, `WatchSyncedSnapshot` & `WatchStateUpdate` JSON-Transport |
| `shared/design` | Gemeinsam | – | Gemeinsame Ebenen-/Tiefen-Komponenten (`SkoolzzSharedBackdrop`, `SkoolzzShared3DCard`, `SkoolzzSharedDepthWell`, `SkoolzzShared3DBadge`, 3D-Buttons), `Sora`/`Plus Jakarta Sans`/`JetBrains Mono` Fonts & `SkoolzzPalette` für Haupt-, Scanner- und Smartwatch-App |
| `shared/security` | Gemeinsam | – | AES-256-GCM Keystore- & Passwort-Verschlüsselung, SHA-256 (`SkoolzzVaultCrypto`) |
| `shared/sync` | Gemeinsam | – | `SupabaseAuthClient` (`/auth/v1/*`) & `SupabaseSyncClient` (`/rest/v1/skoolzz_sync_records`) über HTTPS/REST |
| `web/` | Browser | – | Helles Download-Portal (`web/index.html`) für alle 4 Gerätetypen inkl. QR-Kopplungshinweisen & Installationsanleitungen |

---

## 4. Cloud-Architektur über Supabase & direkte Gemini-KI (Firebase AI Logic)

Cloud-Datenbank, Authentifizierung, Synchronisierung und Super-PUK-E-Mail-Versand laufen über **Supabase** (kein Firestore, kein Firebase Auth):
1. **Authentifizierung (`SupabaseAuthClient` / `SupabaseSyncClient`):** E-Mail/Passwort-Registrierung (`POST /auth/v1/signup`), Anmeldung (`POST /auth/v1/token?grant_type=password`), Abmeldung (`POST /auth/v1/logout`) und Passwortänderung (`PUT /auth/v1/user`).
2. **Synchronisierung (`SupabaseSyncClient` & `SkoolzzSyncWorker`):** Idempotenter PostgREST-Upsert (`?on_conflict=...` + `Prefer: resolution=merge-duplicates`) und Pull auf `/rest/v1/skoolzz_sync_records` sowie `/rest/v1/skoolzz_devices` (für Fern-Gerätesperren bis in Uhr & Scanner), benutzerisolierte RLS-Richtlinien (`owner_id = auth.uid()` inkl. `DELETE`), privater Storage-Bucket `skoolzz-scans`, Konfliktauflösung (`SyncConflictEntity`) und Cloud-Bereinigung beim Null-Reset.
3. **KI-Engine & Super-PUK (`SkoolzzAiRepository`, `SkoolzzViewModel`):**
   - `SkoolzzAiRepository` ruft bei konfigurierter Supabase-URL vorrangig `POST <SUPABASE_URL>/functions/v1/skoolzz-ai` nach PII-Bereinigung und erster Nutzer-Einwilligung auf.
   - Ist keine Supabase Edge Function aktiv, nutzt die App direkt **Firebase AI Logic (`Firebase.ai` + App Check)** mit `gemini-4-hydrogen` (`ThinkingLevel.LOW`) und automatischem Failover auf `gemini-3.5-flash-lite` (`ThinkingLevel.MINIMAL`) ohne manuelle API-Keys. Alle KI-Aufrufe blockieren strikt im **Datenschutzmodus**.
   - `requestSuperPukRecovery()` ruft bei hinterlegter Supabase-Konfiguration zusätzlich `POST <SUPABASE_URL>/functions/v1/send-super-puk` auf und protokolliert den Einmalcode lokal als Sicherheitsmeldung.
   - Die einsatzbereiten Supabase-Backend-Skripte (`supabase/migrations/20261207000000_skoolzz_schema.sql`, `supabase/functions/skoolzz-ai/index.ts`, `supabase/functions/send-super-puk/index.ts`, `supabase/.env.example`, `supabase/deploy.sh` und `supabase/README.md`) liegen direkt im Repository.

---

## 5. Download-Website & Update-APKs v2.0 für alle Endgeräte (`/web/`)

Die Website liegt unter `web/index.html` und stellt über `./gradlew exportWebsiteApks` alle 4 kompakten Update-APKs (`versionCode = 2`, `versionName = "2.0"`, mit identischen `applicationId`s und Signaturschlüsseln für nahtloses Drüberinstallieren ohne Datenverlust) in `web/downloads/` bereit:
- `skoolzz-hs-haupt-app-tablet.apk` (~24 MB — Haupt-App Tablet-Version, bündelt die Uhr-APK unter `app/src/main/assets/skoolzz-hs-smartwatch-app.apk`)
- `skoolzz-hs-haupt-app-smartphone.apk` (~24 MB — Haupt-App Smartphone-Version)
- `skoolzz-hs-scanner-app.apk` (~16 MB — Scanner-App mit reiner QR-Sperre bis zur Haupt-App-Kopplung)
- `skoolzz-hs-smartwatch-app.apk` (~1,6 MB — Wear OS Smartwatch-App; wird vom Tablet automatisch über `WatchApkInstaller` ohne Uhr-Datei-Explorer installiert)

Über **Einstellungen & Datenschutz → „App-Update (.apk) direkt installieren“** lassen sich heruntergeladene `.apk`-Update-Dateien außerdem direkt aus der App heraus installieren.

---

## 6. Tablet-Dauerbetrieb, OS-Systemrechte & Kioskmodus

Umgesetzt im Paket `com.example.kiosk` (`KioskModeManager`, `DeviceOwnerManager`, `SkoolzzDeviceAdminReceiver`, `HomeLauncherAlias`, `SkoolzzKioskAccessibilityService`, `KioskSystemRightsHelper`, `FullscreenManager`, `BootReceiver`, `TabletStateManager`, `PinAuthenticationManager` mit salted SHA-256, `SecureExitManager`, `AppRecoveryManager` mit Endlos-Schleifenschutz max. 2 Neustarts/60s, `DeviceConfigurationManager`). Damit sperrt `$koolZZ HS` im aktiven Schulmodus Home-Launcher, App-Wechsel und obere Statusleiste wie ein geschlossenes Tablet-Betriebssystem. Details siehe [Tablet-Kioskmodus & Dauerbetrieb](docs/kiosk-mode/README.md).

---

## 7. Bekannte Architekturabweichungen & offene externe Abhängigkeiten (ehrlicher Audit-Stand)

1. **Live-Deployment der Supabase-Projekt-Instanz:** Schema (`supabase/migrations/20261207000000_skoolzz_schema.sql`), `supabase/deploy.sh`, Edge Functions (`skoolzz-ai`, `send-super-puk`) und Android-Clients (`SupabaseAuthClient`, `SupabaseSyncClient`) inkl. **„Verbindung prüfen“**-Diagnose sind vollständig vorhanden; zur Laufzeit müssen lediglich Supabase-URL + Anon-Key sowie ggf. `GEMINI_API_KEY` / `RESEND_API_KEY` im eigenen Supabase-Projekt hinterlegt werden.
2. **Gmail-Abgabe & WhatsApp-Fokus:** Beide Bereiche nutzen sichere Android-System-Intents (`ACTION_SEND` / `ACTION_SENDTO` / WhatsApp-Share) für Abgaben und Chats ohne unsichere Drittanbieter-Passwortspeicherung oder inoffizielle WhatsApp-APIs.
3. **Google Kalender Hausaufgaben-Sync:** Hausaufgaben (niemals der Stundenplan) lassen sich entweder einzeln per Intent oder gesammelt direkt per Laufzeitberechtigung (`READ_CALENDAR`/`WRITE_CALENDAR`) über Android `CalendarContract` duplikatfrei mit Google Kalender synchronisieren (`HomeworkCalendarSyncHelper`).
4. **Tablet ↔ Smartwatch/Scanner Offline-Freischaltung ohne Bluetooth-Wear-SDK:** Ohne `play-services-wearable` nutzt das System QR-Code + 6-stelligen Bestätigungscode, `skoolzz-scanner://unlock` / `skoolzz-watch://unlock` Deep-Links inkl. `snapshot` und Supabase-Cloud-Sync (`WatchStateUpdate` via `skoolzz_sync_records`).
5. **Systemweiter Kiosk-Lock (`startLockTask`):** Für die Einrichtung stehen `kiosk/setup_device_owner.sh`, `kiosk/README.md` (inkl. Enterprise-QR-Payload) sowie in `SchoolModeScreen` ein **„ADB-Befehl kopieren“**-Button und Screen Pinning bereit. Ohne einmalige Device-Owner-Provisionierung am Tablet erlaubt Android systembedingt nur angeheftetes Screen Pinning / Accessibility-Wächter ohne Hardware-Power-Button-Entzug.
6. **Lokale JVM- vs. Robolectric-Tests:** Die reinen JVM-Tests (`SkoolzzCoreLogicTest`, `ExampleUnitTest`) laufen und bestehen offline im Gradle-Build (`./gradlew :app:testDebugUnitTest --tests "com.example.SkoolzzCoreLogicTest" --tests "com.example.ExampleUnitTest"`). `ExampleRobolectricTest` erfordert im Container einmalig Netzwerzzugang für das Robolectric-SDK-Artifact; Geräte-/Emulator-UI-Tests (`androidTest`) bleiben ohne Emulator außen vor.

---

## 8. Weitere Dokumentationsdateien
- [Haupt-App (Tablet & Smartphone)](docs/tablet-app/README.md)
- [Tablet-Dauerbetrieb & Kioskmodus](docs/kiosk-mode/README.md)
- [Scanner-App](docs/scanner-app/README.md)
- [Smartwatch-App](docs/smartwatch-app/README.md)
- [Geräteverwaltung & Synchronisierung](docs/device-sync/README.md)
- [Update-Protokoll](docs/updates/README.md)
- [APK-Download-Verzeichnis](web/downloads/README.md)
- [Device-Owner-Einrichtung](kiosk/README.md)
- [Supabase-Backend](supabase/README.md)
