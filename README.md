# Dossier 7433

**Dossier 7433** is an open-source, bilingual (German & English) investigative documentary mobile archive built with Jetpack Compose and Kotlin. It compiles publicly released US federal court filings, unsealed deposition records, FBI FOIA Vault releases, flight logs, and USVI banking litigation records with direct links to primary repositories such as CourtListener, the US Department of Justice (DOJ), the FBI Vault, FAA Registry, and DocumentCloud.

---

## Features

- **12 Verified Primary Record Dossiers:** Direct links and structured summaries covering federal court dockets (*Giuffre v. Maxwell* 1:15-cv-07433, *United States v. Epstein* 19 Cr. 490, *United States v. Maxwell* 20 Cr. 330, *Doe v. United States* CVRA, *Giuffre v. Prince Andrew* 21-cv-06702), pilot flight manifests (N908JE), USVI banking settlements, EVCP estate settlements, and DOJ/FBI FOIA releases.
- **7 Case Dossiers with Symbolic Artwork:** Visual dossiers for key persons, locations, aircraft fleet, and cross-border financial networks featuring clearly labeled artistic noir symbolic illustrations (no scraped photos or mugshots).
- **Modern, Distraction-Free Interface:** Direct access to search, category & jurisdiction filters, slim dismissible documentary notice, interactive cross-links, and segmented Sources / Glossary / About tabs.
- **Built-In Legal & Archive Glossary:** Concise explanations of US judicial and archival concepts (Docket, Deposition, NPA, CVRA, FOIA Exemptions, Nolle Prosequi, SARs).
- **Full Bilingual Support (DE / EN):** Automatic system locale detection plus instant in-app language switching persisted via DataStore.
- **Privacy-First & Offline-Ready:** Zero trackers, zero ads, persistent on-device bookmarks (DataStore), and **no `INTERNET` permission** — external primary sources open in your system browser only when tapped.

---

## Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose & Material 3
- **Architecture:** MVVM (`AndroidViewModel` + Compose State / `StateFlow`) with DataStore persistence
- **Image Loading:** Coil
- **Build System:** Gradle (Kotlin DSL)

---

## Building & IzzyOnDroid Distribution

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/dossier-7433.git
   ```
2. Run unit & Robolectric tests:
   ```bash
   ./gradlew :app:testDebugUnitTest
   ```
3. Build a release APK or follow [IZZYONDROID.md](IZZYONDROID.md) for tagged GitHub Release signing, Fastlane metadata (`fastlane/metadata/android/`), and IzzyOnDroid submission.

---

## Disclaimer & Editorial Note

*Dossier 7433* is an independent educational and journalistic archive. All documents and records referenced are publicly released material from federal courts, the US Department of Justice, and Freedom of Information Act (FOIA) archives. The inclusion of any name or record does not constitute a legal assertion of guilt.

All illustrations displayed in the app are **artistic symbolic illustrations** in a noir editorial style and are **not** official photographs or mugshots.

---

## License

This project is released under the **MIT License**. See [LICENSE](LICENSE) for details.
