# Dossier 7433

**Dossier 7433** is an open-source investigative documentary mobile archive built with Jetpack Compose and Kotlin. It compiles publicly released court filings, unsealed deposition records, FBI FOIA Vault releases, flight logs, and cross-border financial/geopolitical court records from primary source repositories such as CourtListener, the US Department of Justice (DOJ), the FBI Vault, and DocumentCloud.

---

## Features

- **Verified Primary Source Records:** Direct links and structured summaries of federal court dockets (e.g., *Giuffre v. Maxwell*, 1:15-cv-07433; *United States v. Epstein*, 19 Cr. 490), flight manifests (N908JE / Gulfstream), and DOJ/FBI FOIA releases.
- **True Crime Noir Dossiers with Symbolic Art:** Cinematic dark-mode design featuring clearly labeled artistic red-duotone symbolic illustrations alongside factual dossier summaries and official docket links.
- **Interactive Cross-Linking:** Jump seamlessly between court filings, linked persons/locations/aircraft, and chronological timeline milestones.
- **Jurisdiction & Category Filters:** Filter records by court jurisdiction (SDNY New York, Florida Circuit, US Virgin Islands, International) and document type.
- **Privacy-First & Offline-Ready:** Zero trackers, zero ads, persistent on-device bookmarks (DataStore), and no `INTERNET` permission — external primary sources open in your system browser only when you tap a link.

---

## Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose & Material 3
- **Architecture:** MVVM (`AndroidViewModel` + Compose State) with local repository & DataStore persistence
- **Image Loading:** Coil
- **Build System:** Gradle (Kotlin DSL)

---

## Getting Started & Release Build

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/dossier-7433.git
   ```
2. Open the project in **Android Studio** (Koala or newer) or build via Gradle:
   ```bash
   ./gradlew assembleRelease
   ```
3. Fastlane metadata is included under `fastlane/metadata/android/` for F-Droid / IzzyOnDroid distribution.

---

## Disclaimer & Editorial Note

*Dossier 7433* is an independent educational and journalistic archive. All documents and records referenced are publicly released material from federal courts, the US Department of Justice, and Freedom of Information Act (FOIA) archives. The inclusion of any name or record does not constitute a legal assertion of guilt.

All person portraits displayed in the app are **artistic symbolic illustrations** in a true-crime noir style and are **not** official photographs or mugshots.

---

## License

This project is released under the **MIT License**. See [LICENSE](LICENSE) for details.
