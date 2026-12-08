# $koolZZ HS Download-Paketverzeichnis (v2.0 Update-APKs)

**Stand:** 08.12.2026  
**Version:** `2.0` (`versionCode = 2`) — **nahtloses In-Place-Update:** Beim Antippen einer neuen `.apk` aktualisiert Android die bestehende App direkt ohne Datenverlust (identische Paket-IDs und Signatur). Alternativ lassen sich `.apk`-Dateien auch direkt in der App unter **Einstellungen & Datenschutz → „App-Update (.apk) direkt installieren“** auswählen.

Nach Ausführung von `./gradlew exportWebsiteApks` liegen hier alle vier kompakten R8-/ARM-Update-APKs inklusive eigener adaptiver App-Icons:
- `skoolzz-hs-haupt-app-tablet.apk` (~24 MB) — Haupt-App (Tablet-Version, `com.aistudio.applet.whjcof`, bündelt `skoolzz-hs-smartwatch-app.apk` unter `assets/` zur Direktinstallation auf der Smartwatch)
- `skoolzz-hs-haupt-app-smartphone.apk` (~24 MB) — Haupt-App (Smartphone-Version, `com.aistudio.applet.whjcof`)
- `skoolzz-hs-scanner-app.apk` (~16 MB) — Eigenständige Scanner-App (`com.aistudio.skoolzzhs.scanner.mpqvxz`)
- `skoolzz-hs-smartwatch-app.apk` (~1,6 MB) — Eigenständige Wear OS Smartwatch-App (`com.aistudio.skoolzzhs.watch.mpqvxz`)

Hinweis: Die Tablet-Haupt-App kann `skoolzz-hs-smartwatch-app.apk` unter **Geräteübersicht & Sync** ohne Datei-Explorer auf der Uhr direkt über WLAN-ADB (Port 5555) oder einen lokalen WLAN-HTTP-Download-Link (`:8765`) installieren.
