package com.example.data.model

enum class AppLanguage(val code: String) {
    SYSTEM("system"),
    DE("de"),
    EN("en");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: SYSTEM
    }
}

data class LocalizedText(
    val de: String,
    val en: String
) {
    fun get(isGerman: Boolean): String = if (isGerman) de else en
}

enum class DocumentCategory(val labelDe: String, val labelEn: String) {
    ALL("Alle Akten", "All Records"),
    COURT_FILINGS("Gerichtsakten", "Court Filings"),
    CRIMINAL_CASES("Strafverfahren", "Criminal Cases"),
    CIVIL_CLAIMS("Zivilklagen & Fonds", "Civil Claims & Fund"),
    DEPOSITIONS("Zeugenaussagen", "Depositions"),
    FLIGHT_LOGS("Flugprotokolle", "Flight Logs"),
    FBI_VAULT("FBI-FOIA-Archiv", "FBI FOIA Vault"),
    FBI_DOJ("DOJ-Berichte", "DOJ Reports"),
    FINANCE_CONTACTS("Ermittlungen & NPA", "Investigations & NPA"),
    GEO_IRAN("Finanzen & Geopolitik", "Finance & Geopolitics");

    fun label(isGerman: Boolean): String = if (isGerman) labelDe else labelEn
}

enum class EntityKind(val labelDe: String, val labelEn: String) {
    PERSON("Person", "Person"),
    OFFICIAL("Justiz & Behörde", "Judiciary & Agency"),
    LOCATION("Ort & Immobilie", "Location & Property"),
    AIRCRAFT_ORG("Flugzeug & Flotte", "Aircraft & Fleet"),
    GEO_ACTOR("Finanz- & Nahost-Kontakte", "Financial & Middle East Context");

    fun label(isGerman: Boolean): String = if (isGerman) labelDe else labelEn
}

enum class Jurisdiction(val labelDe: String, val labelEn: String) {
    ALL("Alle Gerichte", "All Jurisdictions"),
    SDNY("SDNY New York", "SDNY New York"),
    FLORIDA("Florida (Gerichte)", "Florida Courts"),
    USVI("US Virgin Islands", "US Virgin Islands"),
    INTERNATIONAL("International / Nahost", "International / Middle East");

    fun label(isGerman: Boolean): String = if (isGerman) labelDe else labelEn
}

data class ExternalLink(
    val title: LocalizedText,
    val publisher: String,
    val url: String,
    val formatBadge: LocalizedText = LocalizedText("DOCKET / WEB", "DOCKET / WEB"),
)

data class ArchiveDocument(
    val id: String,
    val docketCode: String,
    val title: LocalizedText,
    val subtitle: LocalizedText,
    val category: DocumentCategory,
    val jurisdiction: Jurisdiction = Jurisdiction.SDNY,
    val verificationLabel: LocalizedText,
    val releaseDate: LocalizedText,
    val sourceOrigin: LocalizedText,
    val pageCountLabel: LocalizedText,
    val summary: LocalizedText,
    val keyFindings: List<LocalizedText>,
    val excerptQuote: LocalizedText,
    val entityIds: List<String>,
    val relatedDocumentIds: List<String>,
    val primaryLinks: List<ExternalLink>,
    val isHighlighted: Boolean = false,
)

data class ArchiveEntity(
    val id: String,
    val name: LocalizedText,
    val roleSummary: LocalizedText,
    val kind: EntityKind,
    val hasArtisticIllustration: Boolean = true,
    val contextDescription: LocalizedText,
    val dossierHighlights: List<LocalizedText> = emptyList(),
    val keyAliasesOrCodes: List<LocalizedText>,
    val externalLinks: List<ExternalLink>,
)

data class TimelineEvent(
    val id: String,
    val yearLabel: String,
    val exactDate: LocalizedText,
    val title: LocalizedText,
    val description: LocalizedText,
    val categoryTag: LocalizedText,
    val linkedDocumentIds: List<String>,
    val linkedEntityIds: List<String>,
    val directSourceUrl: String,
    val directSourceLabel: LocalizedText,
    val destinationNote: LocalizedText,
)

data class PrimarySourcePortal(
    val id: String,
    val name: String,
    val authority: LocalizedText,
    val description: LocalizedText,
    val badge: LocalizedText,
    val url: String,
)

data class GlossaryTerm(
    val term: String,
    val fullTitle: LocalizedText,
    val explanation: LocalizedText
)
