# $koolZZ HS -- Update- & Audit-Protokoll

**Stand:** 08.12.2026 (`versionCode = 2` / `v2.0`)  

## Changelog dieser Version

1. **Stitch Ebenen-/Tiefen-Optimierer, 5 Charakter-Themes & Schwebende Overlays (08.12.2026):**
   - **5 Charakter-Designs (`AppThemeStyle` in `Theme.kt` / `Color.kt` / `SkoolzzPalette`):** *Original (Pflege-Stern)*, *Feuerzeug*, *Bud*, *Cone* und *West Coast* inkl. generiertem adaptivem `$koolZZ HS`-App-Icon (`img_skoolzz_app_icon`), Markenlogo (`img_skoolzz_logo`) sowie 5 Charakter-Portraits; direkt umschaltbar im Dashboard (`design_switcher_strip`) und in den Einstellungen.
   - **4-Ebenen-Tiefe (`ShellComponents.kt`):** Ebene 0 (Multi-Radial-Verlauf & Punktmatrix in `SmokeAtmosphereBackground`), Ebene 1 (`DepthWellSurface`), Ebene 2/3 (`Skoolzz3DUnderglowCard`), Ebene 4 (`SkoolzzGlassBottomDock` inkl. 3D-Fachbuch-Schalter & 15-App-Starter-Raster `SkoolzzOsAppsList`).
   - **4 Schwebende Overlays + 2 System-Vorschaudialoge (`StitchOverlays.kt`):** `AodCrewOverlay` (alle 5 Charaktere inkl. AOD Dim Mode), `Floating3dBookWidget` (schwebendes 3D-Fachbuch-Mini-Fenster), `PokeballStealthOverlay` (lautloser Hintergrund-Timer, Stealth-Minimierung & Graustufen-Absturzstatus), `Ki3dCompanionOverlay` (verschiebbarer 3D-KI-Begleiter mit Rundgang, Klick-Ziel & Seiten-Scan) sowie `PinShieldPreviewDialog` & `WatchWearPreviewDialog`.
   - **4 Neue Fach- & Kommunikationsscreens (`HomeworkAndFlashcardsScreens.kt` & `FocusCommsScreens.kt`):** `HomeworkScreen` (`AppSection.HAUSAUFGABEN`), `FlashcardsScreen` (`AppSection.LERNKARTEN` mit `FlashcardDeckEntity` & `MIGRATION_6_7` auf Room DB **v7** + `SkoolzzAiRepository.generateFlashcardDeck`), `GmailSubmissionScreen` (`AppSection.GMAIL_ABGABE`) und `WhatsAppFocusScreen` (`AppSection.WHATSAPP_FOKUS` – nur *Klassengruppe PFA 26.27b* und *Freundin*).
   - **Companion-App-Upgrades & Export:** `WatchMainActivity` erweitert auf einen **3-Tab Wear OS `HorizontalPager`** (*Fach*, *Spicker*, *QR & Tasks*) mit klickbarer Pill-Leiste; `ScannerMainActivity` mit Daylight-Glass-Karten & Specular-Rahmen; Build-Task `copyWatchApkToAppAssets` sauber mit Gradle 9 Lint/Asset-Abhängigkeiten verdrahtet (`build.gradle.kts`) und alle 4 APKs (`com.aistudio.applet.whjcof`, `com.aistudio.skoolzzhs.scanner.mpqvxz`, `com.aistudio.skoolzzhs.watch.mpqvxz`) frisch in `web/downloads/` exportiert.

2. **Animierter linierter Collegeblock (Stift & Tastatur), Smartphone-Drawer-Fix & eigenständige OS-App-Icons:**
   - **Animierter Collegeblock (`AnimatedLinedCollegeblock`):** Echte blaue Lineatur, roter Rand, 3D-Metall-Spiralbindung, mehrseitige **Blätter-Animation** (`+ Neues Blatt`), **Tastatur- & Stift-/Finger-Modus** (ohne Scroll-Konflikt in `LazyColumn`), 4 Tintenfarben, Fein/Marker-Stiftbreite, Rückgängig, Löschen sowie **„Handschrift → Text (KI)“**.
   - **Eigenständige OS-App-Icons & „Alle Apps“-Starter (`SkoolzzOsAppIcon`, `AllAppsLauncherOverlay`, `AndroidManifest.xml` `<activity-alias>`):** Farbige 3D-App-Icons mit zentrierten Titeln im Dashboard & schwebenden Glas-Dock inkl. „Alle Apps“-Übersicht sowie 6 direkte Startbildschirm-Icons (*Fachbuch*, *CE-Ordner*, *Collegeblock*, *Stundenplan*, *Lernkarten*, *Schulmodus*).
   - **Smartphone-Layout-Feinschliff:** `SkoolzzLeftDrawer`-Breite (`fillMaxWidth(0.76f)`) und Collegeblock-Header-Zeile korrigiert, damit Menüeinträge und Status-Pills auch auf schmalen Smartphones sauber ohne Abschneiden lesbar bleiben.

3. **Durchgängige KI Foto-, Kamera- & Datei-Auslese (`AiAttachmentBar` + `AiAttachmentHelper`):**
   - Überall dort, wo Inhalte per KI erkannt, zusammengefasst oder generiert werden — **Stundenplan & Pausen**, **Hausaufgaben**, **CE-Lernordner (KI-Lernhilfe)**, **Collegeblock & PDFs**, **KI-Lernkarten** sowie **KI-Präsentationen** — lassen sich **Fotos (Photo Picker), Kamera-Schnappschüsse, PDFs, DOCX- oder Textdateien** anhängen (`AiAttachmentBar`).
   - `AiAttachmentHelper` extrahiert Text sowie gerenderte Seiten/Bilder (`PdfRenderer` + ML Kit OCR) und übergibt sie multimodal an Gemini (`Firebase.ai` bzw. `supabase/functions/skoolzz-ai`).

4. **Version 2.0 Basis — OS-Kiosk-Sperre, Tablet→Uhr Auto-Installer & In-Place-Update-APKs:**
   - **OS-Systemrechte & Tablet-Betriebssystem-Sperre:** `HomeLauncherAlias` (`ROLE_HOME`), `SkoolzzKioskAccessibilityService` (blockiert App-Wechsel während `SCHULMODUS_AKTIV`), `SYSTEM_ALERT_WINDOW` Statusleisten-Schutzschild (`syncStatusBarShield`) sowie `WRITE_SETTINGS` inkl. Live-Status-Checkliste in `SchoolModeScreen`.
   - **Automatische Smartwatch-Installation ohne Uhr-Datei-Explorer:** `WatchApkInstaller` entdeckt Wear-OS-Uhren per NSD/WLAN (Port 5555), bündelt `skoolzz-hs-smartwatch-app.apk` in den Tablet-Assets (`copyWatchApkToAppAssets`), überträgt per RSA-2048 ADB-TCP-Handshake, installiert per `pm install -r -d` und startet die Uhr-App automatisch (plus lokalem WLAN-HTTP-/QR-Link als Alternative).
   - **Nahtlose Update-APKs (`versionCode = 2`):** Alle 4 APKs in `web/downloads/` behalten identische Paket-IDs und Signaturschlüssel für direktes Drüberinstallieren ohne Datenverlust; zusätzlich direkter `.apk`-Updater unter **Einstellungen & Datenschutz → „App-Update (.apk) direkt installieren“**.

5. **Supabase Cloud-Backend, Zero-CE Fachbuch & Scanner-Entzerrung:**
   - `SupabaseAuthClient` (`/auth/v1/*`), `SupabaseSyncClient` (`/rest/v1/skoolzz_sync_records`, `skoolzz_devices` + RLS + `skoolzz-scans`-Bucket), Edge Functions (`skoolzz-ai`, `send-super-puk`) + **Firebase AI Logic** (`gemini-4-hydrogen` / `gemini-3.5-flash-lite` + App Check) als Fallback.
   - Zero-CE Startzustand im Fachbuch (S. 0–688, Kapitel erscheinen erst nach Anlegen eigener CE-Mappen), `DocumentPerspectiveHelper` (`Matrix.setPolyToPoly`-Entzerrung + Originalerhalt), Pointer-Heartbeat für 10-Min-Inaktivitätssperre sowie lokale `.enc`-Backup-Ausnahme in `data_extraction_rules.xml` / `backup_rules.xml`.
