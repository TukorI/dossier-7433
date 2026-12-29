# IzzyOnDroid Release Checkliste (Dossier 7433)

Dieses Projekt ist technisch und inhaltlich für eine Aufnahme bei **IzzyOnDroid** vorbereitet.

## Bereits im Projekt eingerichtet
- **MIT-Lizenz:** `LICENSE` im Root-Verzeichnis.
- **Keine Tracker / Keine Werbung / Keine `INTERNET`-Berechtigung:** Vollständig offline-fähige App; Primärquellen öffnen sich ausschließlich auf Antippen im Systembrowser (`Intent.ACTION_VIEW`).
- **Keine Google-Play-Abhängigkeitsdaten im APK:** `dependenciesInfo { includeInApk = false }` ist in `app/build.gradle.kts` gesetzt.
- **Keine proprietären SDKs aktiv:** Firebase/Play-Services-Bibliotheken sind auskommentiert; keine geschlossenen Binär-Blobs.
- **Fastlane-Metadaten (DE & EN):**
  - `fastlane/metadata/android/de-DE/` (`title.txt`, `short_description.txt`, `full_description.txt`, `changelogs/1.txt`, `images/icon.png`)
  - `fastlane/metadata/android/en-US/` (`title.txt`, `short_description.txt`, `full_description.txt`, `changelogs/1.txt`, `images/icon.png`)
- **GitHub Actions Release-Workflow:** `.github/workflows/release.yml` erstellt automatisch bei jedem `v*`-Tag eine signierte Release-APK.

---

## Schritte bis zur Einreichung

1. **Code auf GitHub veröffentlichen**
   - Öffentliches GitHub-Repository erstellen und den gesamten Projektstand pushen.
   - `README.md` und Repository-URL in GitHub anpassen.

2. **Eigenen Upload-Keystore erzeugen & GitHub Secrets hinterlegen**
   Lokal einmalig einen eigenen Signaturschlüssel erstellen (nicht ins Git-Repo einchecken!):
   ```bash
   keytool -genkeypair -v -keystore my-upload-key.jks -alias upload -keyalg RSA -keysize 2048 -validity 10000
   base64 -w 0 my-upload-key.jks
   ```
   In deinem GitHub-Repository unter **Settings → Secrets and variables → Actions** folgende Secrets anlegen:
   - `KEYSTORE_BASE64`: Base64-String der `my-upload-key.jks`
   - `STORE_PASSWORD`: Passwort des Keystores
   - `KEY_PASSWORD`: Passwort des Schlüssels `upload`

3. **Release-Tag erstellen**
   ```bash
   git tag v1.0
   git push origin v1.0
   ```
   GitHub Actions führt die Tests aus, baut die signierte Release-APK (`app-release.apk`) und hängt sie automatisch an das GitHub Release `v1.0` an.

4. **Screenshots ergänzen (optional empfohlen)**
   - Für eine schönere Darstellung bei IzzyOnDroid können 2–4 Screenshots unter:
     - `fastlane/metadata/android/de-DE/images/phoneScreenshots/1.png` (usw.)
     - `fastlane/metadata/android/en-US/images/phoneScreenshots/1.png` (usw.)
     im Repository ergänzt werden.

5. **Bei IzzyOnDroid einreichen**
   - Auf [apt.izzysoft.de](https://apt.izzysoft.de/fdroid/) bzw. im offiziellen IzzyOnDroid-Einreichungsrepo ein neues **App-Inclusion-Issue** eröffnen.
   - Folgende Eckdaten angeben:
     - **App Name:** Dossier 7433
     - **Package ID:** `com.aistudio.epsteinakten.vrxmtq`
     - **License:** MIT
     - **Source Repo & Releases:** Link zu deinem GitHub-Repository
     - **Fastlane Metadata:** Im Repo unter `fastlane/metadata/android` vorhanden
     - **Anti-Features:** Keine (komplett offline, keine Tracker, keine Werbung)
