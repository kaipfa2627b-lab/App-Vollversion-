# $koolZZ HS Smartwatch -- Wear-OS-App

**Stand:** 08.12.2026  
**Zielplattform:** Wear OS (`apps/smartwatch-app`, Paket `com.aistudio.skoolzzhs.watch.mpqvxz`, Version `2.0` / `versionCode = 2`, `minSdk 26` / `targetSdk 36`)

## Implementierte Funktionen

- **Automatische Installation vom Tablet (ohne Datei-Explorer auf der Uhr):**
  - Die Tablet-Haupt-App (`com.example.sync.WatchApkInstaller`) bündelt `skoolzz-hs-smartwatch-app.apk` direkt in `app/src/main/assets/` und erkennt im WLAN Smartwatches mit aktivem WLAN-Debugging (`_adb._tcp.` / Port 5555). Mit einem Tipp unter **Geräteübersicht & Sync → „Automatisch auf Uhr installieren“** überträgt das Tablet die APK per RSA-2048 ADB-Handshake, installiert per `pm install -r -d` und startet `WatchMainActivity` automatisch. Alternativ steht ein lokaler WLAN-HTTP-Link (`:8765`) inkl. QR-Code bereit.
- **Strikte QR-Only-Sperre beim Erststart (`WatchQrOnlyLockScreen`):**
  - Nach Installation auf der Smartwatch und erstem Öffnen zeigt die App **ausschließlich den runden QR-Code** (mit „Code eingeben“-Tastenfeld oder `skoolzz-watch://unlock` Deep-Link). Vor der Kopplung mit der Haupt-App ist kein Stundenplan, kein Pausen-Timer, keine Hausaufgabe und kein Spicker sichtbar.
- **3-Tab Wear OS `HorizontalPager`, Ebenen-/Tiefen-Design & Sora-Typografie:**
  - Aufgeräumte 3-Tab-Navigation mit klickbarer Pill-Leiste am oberen Rand (**Fach** | **Spicker** | **QR & Tasks**), Punktmatrix-Tageslicht-Backdrop mit radialem Glow, weißen 3D-Bevel-Glaskarten (`CardDefaults` mit weißer Specular-Kontur), plastischem `Watch3DButton` und derselben **Sora** / **Plus Jakarta Sans** / **JetBrains Mono**-Typografie wie auf Tablet & Scanner. Inklusive eigenem adaptivem Launcher-Icon (`mipmap-anydpi-v26` + `mdpi`–`xxxhdpi`), `BackHandler`-Unterstützung und automatischer Fern-Sperrprüfung (`skoolzz_devices`).
- **Null-Start ohne Fake-Daten (nach Kopplung):** Startet komplett leer (`Nicht verbunden • 0 Stunden geladen • 0 Aufgaben`), bis ein echter `WatchSyncedSnapshot` übernommen wird.
- **Persistenz über Neustarts:** Speichert Kopplungsstatus (`is_paired`), Gerätecode (`SKZ-W-XXXX`), synchronisierten Snapshot (`WatchSyncedSnapshot` JSON), laufenden `breakStartMillis` sowie Supabase-Zugangsdaten lokal in `SharedPreferences`.
- **Startansicht, Pausen-Timer & Rücksynchronisierung:** Zeigt aktuelles/nächstes Fach, Raum und Pausen-Countdown anhand des echten Startzeitpunkts („Pause jetzt“ / „Unterricht jetzt“) und sendet Statusänderungen (`WATCH_STATE_V1`) per PostgREST-Upsert (`?on_conflict=record_id`) über `SupabaseSyncClient` zurück an die Haupt-App, sobald Supabase konfiguriert ist.
- **Automatische Unterrichts-Vibrationen:** Vibriert 10 Min (kurz) und 5 Min (lang) vor Ende einer synchronisierten Unterrichtsstunde.
- **Spicker- & Aufgaben-Tabs:** Direkter Tab für manuelle Uhr-Spicker (kein automatisches Öffnen nach Fach) sowie eigener Tab für QR-Kopplungsstatus und Hausaufgaben (überfällig rot) mit direktem Abhaken am Handgelenk inkl. Rücksync an die Haupt-App.

## Offen / Technische Grenzen
- Direkte Bluetooth-Wear-Data-Layer-API (`play-services-wearable`) ist im Offline-Build-Cache nicht vorhanden; die Freischaltung erfolgt über QR-Scan in der Haupt-App + 6-stelligen Bestätigungscode (oder `skoolzz-watch://unlock` Deep-Link), App-Deployment auf der Uhr erfolgt kabellos vom Tablet über `WatchApkInstaller` (WLAN-ADB / HTTP-Link) und Datensynchronisierung über `shared/sync` (Supabase `skoolzz_sync_records`).
