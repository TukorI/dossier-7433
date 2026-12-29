package com.example.data.model

enum class DocumentCategory(val labelDe: String) {
    ALL("Alle Akten"),
    COURT_FILINGS("Gerichtsakten"),
    FLIGHT_LOGS("Fluglogs"),
    DEPOSITIONS("Aussagen"),
    FBI_DOJ("FBI Vault & DOJ"),
    FBI_VAULT("FBI FOIA Vault"),
    FINANCE_CONTACTS("Finanz & Kontakte"),
    GEO_IRAN("Geopolitik & Iran"),
    CRIMINAL_CASES("Straf- & Zivilfälle"),
}

enum class EntityKind(val labelDe: String) {
    PERSON("Person"),
    OFFICIAL("Justiz & Behörde"),
    LOCATION("Ort & Immobilie"),
    AIRCRAFT_ORG("Flugzeug & Bank"),
    GEO_ACTOR("Geopolitischer Akteur"),
}

data class ExternalLink(
    val title: String,
    val publisher: String,
    val url: String,
    val formatBadge: String = "WEB / PDF",
)

enum class Jurisdiction(val labelDe: String) {
    ALL("Alle Gerichte"),
    SDNY("SDNY New York"),
    FLORIDA("Florida Circuit"),
    USVI("US Virgin Islands"),
    INTERNATIONAL("International / Naher Osten")
}

data class ArchiveDocument(
    val id: String,
    val docketCode: String,
    val title: String,
    val subtitle: String,
    val category: DocumentCategory,
    val jurisdiction: Jurisdiction = Jurisdiction.SDNY,
    val releaseDate: String,
    val sourceOrigin: String,
    val pageCountLabel: String,
    val summary: String,
    val keyFindings: List<String>,
    val excerptQuote: String,
    val entityIds: List<String>,
    val relatedDocumentIds: List<String>,
    val primaryLinks: List<ExternalLink>,
    val isHighlighted: Boolean = false,
)

data class ArchiveEntity(
    val id: String,
    val name: String,
    val roleSummary: String,
    val kind: EntityKind,
    val contextDescription: String,
    val keyAliasesOrCodes: List<String>,
    val externalLinks: List<ExternalLink>,
)

data class TimelineEvent(
    val id: String,
    val yearLabel: String,
    val exactDate: String,
    val title: String,
    val description: String,
    val categoryTag: String,
    val linkedDocumentIds: List<String>,
    val linkedEntityIds: List<String>,
    val directSourceUrl: String,
    val directSourceLabel: String,
)

data class PrimarySourcePortal(
    val id: String,
    val name: String,
    val authority: String,
    val description: String,
    val badge: String,
    val url: String,
)
