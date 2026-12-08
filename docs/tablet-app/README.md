# $koolZZ HS -- Haupt-App (Tablet & Smartphone)

**Stand:** 08.12.2026 (`versionCode = 2` / `v2.0`)  
**Paket-ID:** `com.aistudio.applet.whjcof`  
**Zielgeräte:** Android-Tablet (primär, 2-Spalten-Layout & Kioskmodus) und Android-Smartphone (responsives 1-Spalten-Layout)

## Umgesetzte Kernfunktionen

1. **Exklusive Registrierung/Anmeldung, KI-Stundenplan-Scan & Null-Start (`OnboardingSetupOverlay`):**
   - Nur die Tablet- und Smartphone-Haupt-App dienen zum **Registrieren** und **Anmelden** — wahlweise rein lokal (SHA-256-Kontopasswort) oder direkt über **Supabase Auth** (`SupabaseAuthClient`), geschmückt mit dem eigenen `$koolZZ HS`-App-Icon (`img_skoolzz_app_icon`) und vertieftem `DepthWellSurface`-Kopfbereich.
   - **Schritt 2 (Stundenplan-Scan statt manueller Eingabe):** Über `AiAttachmentBar` (Foto, Kamera oder PDF) lässt sich direkt nach dem Profil-Schritt der Stundenplan scannen. Sobald der Nutzer zu Schritt 3 weitergeht, analysiert `SkoolzzAiRepository.extractOnboardingSetupPlan` im Hintergrund den Plan, legt Stundenplan-Einträge samt Lehrkräften an, erstellt zugehörige CE-Ordner (`CeFolderEntity`) und heftet bereits ausgefüllte Start-Lernblätter (`LearningMaterialEntity`) automatisch ein.
   - Ohne Scan startet die App komplett ohne vorbefüllten Stundenplan, ohne Dummy-Aufgaben, ohne Arbeitsblätter, ohne CEs und ohne Cloud-Verbindung.
   - Einzige sofort verfügbare Basis auf dem Tablet: das **Fachbuch Pflegefachassistent (S. 0 Cover bis S. 688)**.
2. **Zero-CE Anfangszustand & dynamische Zuteilung beim Erstellen von Fach/Mappe:**
   - Solange noch keine eigene Mappe erstellt wurde, enthält das Fachbuch **keine vorab zugeteilten CEs (`CE 01`, `CE 02`…)** und es sind keine CE-Filterchips vorhanden.
   - Über **CE-Lernordner → „+ Fach / Mappe erstellen“** legt der Nutzer Fachname, CE, optionalen Kapitelnamen, Seitenbereich (`Buchseite ab/bis`) und Mappen-Notizen fest; nach Klick auf **„Erstellen“** teilt sich dieses einzelne Kapitel automatisch im Fachbuch zu (`CeFolderEntity` in Room DB v7).
3. **5 Charakter-Designs, Sora/Plus Jakarta Sans Typografie & Ebenen-/Tiefen-Glassmorphismus (`Theme.kt` / `Type.kt` / `Color.kt` / `ShellComponents.kt`):**
   - **5 Charakter-Designs (`AppThemeStyle`):** *Original (Pflege-Stern)*, *Feuerzeug*, *Bud*, *Cone* und *West Coast* — direkt im Dashboard über den `design_switcher_strip` oder detailliert über **Einstellungen & Datenschutz** wählbar (inkl. Dunkelmodus, Hochkontrast & Schrift-Skalierung).
   - **Typografie (`:shared:design`):** **Sora** für Display, Überschriften und Primäraktionen, **Plus Jakarta Sans** für Fließtexte, Hinweise und Chips sowie **JetBrains Mono** ausschließlich für Timer und Gerätecodes (ohne Monospace-Überfrachtung in Hilfetexten).
   - **4 Ebenen Tiefe:** Ebene 0 (Design-Backdrop + Punktmatrix in `SmokeAtmosphereBackground`), Ebene 1 (`DepthWellSurface`), Ebene 2/3 (`Skoolzz3DUnderglowCard`), Ebene 4 (`SkoolzzGlassBottomDock` inkl. 3D-Fachbuch-Schalter, 3D-Bevel-Buttons & **15-App-Starter-Raster** `SkoolzzOsAppsList` sowie **6 Android-Startbildschirm-App-Icons `<activity-alias>`** für *Fachbuch*, *CE-Ordner*, *Collegeblock*, *Stundenplan*, *Lernkarten* und *Schulmodus*).
4. **4 Schwebende Overlays & 2 System-Vorschaudialoge (`StitchOverlays.kt`):**
   - `AodCrewOverlay` (alle 5 Charaktere laufen animiert inkl. optionalem Always-on-Display-Dimmer über das Dashboard),
   - `Floating3dBookWidget` (schwebendes, zoom- & pinnbares 3D-Fachbuch-Mini-Fenster),
   - `PokeballStealthOverlay` (Pokéball-Stealth-Timer mit lautloser Hintergrund-Zählung & Graustufen-Absturzstatus),
   - `Ki3dCompanionOverlay` (3D-KI-Begleiter mit Sprechblase, *Seite scannen*, *Rundgang* & *Klick-Ziel*),
   - `PinShieldPreviewDialog` & `WatchWearPreviewDialog` (direkt aus dem 15-App-Starter erreichbar).
5. **Neue Lern- & Kommunikationsbereiche (`HomeworkAndFlashcardsScreens.kt` / `FocusCommsScreens.kt`):**
   - **Hausaufgaben (`HomeworkScreen`):** Status-Filter, Fälligkeits-Timeline, Kalender-Sync (`HomeworkCalendarSyncHelper`) und Direkt-Handoff an Gmail/WhatsApp.
   - **KI-Lernkarten (`FlashcardsScreen`):** Spaced-Repetition-Decks (`FlashcardDeckEntity` in Room DB v7) mit 3D-Flip-Karten, Fortschrittserfassung und KI-Generator (`SkoolzzAiRepository.generateFlashcardDeck`).
   - **Gmail-Abgabe (`GmailSubmissionScreen`):** Lehrer-Abgabe & verknüpftes Postfach (`pfa26.27b@gmail.com`) mit Dateianhang-Übergabe aus Arbeitsblättern/PDFs.
   - **WhatsApp-Fokus (`WhatsAppFocusScreen`):** Ablenkungsfreier Chat-Fokus mit ausschließlich 2 festen Kanälen (*Klassengruppe PFA 26.27b* und *Freundin*) plus System-Teilen-Intent.
6. **Live-QR-Kamera & Tablet→Uhr Auto-Installer (`DeviceSyncScreen` & `WatchApkInstaller`):**
   - CameraX + ML Kit QR-Scanner im Tab „QR scannen“ (erkennt `skoolzz-pair://` QR-Codes, erzeugt 6-stelligen Bestätigungscode & Deep-Links).
   - Integrierter **Tablet-zu-Uhr APK-Installer** überträgt die eingebettete Smartwatch-APK (`app/src/main/assets/skoolzz-hs-smartwatch-app.apk`) per WLAN-ADB (Port 5555 + NSD-Suche) oder lokalem HTTP-Link/QR ohne Datei-Explorer direkt auf die Smartwatch und startet sie automatisch.
7. **2D-POV Fachbuch, Animierter Collegeblock, Stundenplan & KI-Präsentationen:**
   - **Fachbuch (`FachbuchPovBookModal`):** Cover (S. 0) bis S. 688 (oder importierte `.pdf`), interaktive Doppelseiten-Vorschau im Dashboard, Inhaltsverzeichnis (nur nutzererstellte Kapitel) & Lesezeichen.
   - **Collegeblock (`AnimatedLinedCollegeblock`):** Echte Lineatur, Spiralbindung, Blätter-Animation, Tastatur + Stift/Finger (4 Tintenfarben & „Handschrift → Text (KI)“), PDF-Import (`PdfRenderer`), OCR & Direkt-Handoff an *Lernkarten*, *Gmail* und *WhatsApp*.
   - **Stundenplan & KI-Präsentationen:** `AiAttachmentBar` für Foto/Kamera/PDF/DOCX an **Supabase Edge Function (`skoolzz-ai`)** oder **Firebase AI Logic (`Firebase.ai` + App Check)**, `.pptx`/PDF-Export & TTS.
8. **Tablet-OS-Kioskmodus & In-Place-App-Updater (`com.example.kiosk`):**
   - `HomeLauncherAlias` (`ROLE_HOME`), `SkoolzzKioskAccessibilityService`, `KioskSystemRightsHelper` (`SYSTEM_ALERT_WINDOW` & `WRITE_SETTINGS`), `SkoolzzDeviceAdminReceiver`, `BootReceiver`, `AppRecoveryManager`, salted SHA-256 `PinAuthenticationManager`, `SecureExitManager`, Biometrie sowie **„App-Update (.apk) direkt installieren“** (`REQUEST_INSTALL_PACKAGES` + `FileProvider`) in `SettingsPrivacyScreen`.

## Offen / Externe Voraussetzungen
- Die vier OS-Rechte in `SchoolModeScreen` (Home-Launcher, Bedienungshilfe, Statusleisten-Overlay, Systemeinstellungen) werden einmalig am Tablet bestätigt; optionale Hardware-Policy-Vollsperre erfordert einmalige Device-Owner-Provisionierung (`./kiosk/setup_device_owner.sh`).
- Hausaufgaben-Synchronisierung mit dem Google Kalender läuft direkt über Android `CalendarContract` (Laufzeitberechtigung `READ_CALENDAR` / `WRITE_CALENDAR`, explizit ohne Stundenplan) bzw. per Intent.
- Supabase-Schema (`supabase/migrations/20261207000000_skoolzz_schema.sql`), `supabase/deploy.sh`, `supabase/.env.example` und Edge Functions (`skoolzz-ai`, `send-super-puk`) sind fertig hinterlegt und müssen für Cloud-KI/Sync lediglich im eigenen Supabase-Projekt deployed und per URL + Anon-Key verknüpft werden.
