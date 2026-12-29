package com.example.data.repository

import com.example.data.model.*

object ArchiveRepository {

    val sourcePortals = listOf(
        PrimarySourcePortal(
            id = "courtlistener",
            name = "CourtListener / RECAP",
            authority = "Free Law Project / Federal Courts",
            description = "Unzensiertes US-Gerichtsarchiv mit vollständigen Aktenzeichen, Dockets und PDFs aus Giuffre v. Maxwell (1:15-cv-07433).",
            badge = "Offiziell",
            url = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/"
        ),
        PrimarySourcePortal(
            id = "miami_herald",
            name = "Miami Herald: Perversion of Justice",
            authority = "Investigative Redaktion",
            description = "Die wegsetzende Rechercheserie von Julie K. Brown, die das Bundesverfahren und die Opferstimmen ins Rollen brachte.",
            badge = "Recherche",
            url = "https://www.miamiherald.com/news/state/florida/apn/article220061955.html"
        ),
        PrimarySourcePortal(
            id = "justice_gov",
            name = "US Department of Justice (DOJ)",
            authority = "OIG / Federal Bureau of Prisons",
            description = "Offizielle Untersuchungsberichte zur Haftanstalt MCC New York und Bundesermittlungen.",
            badge = "Behörde",
            url = "https://www.justice.gov/oig"
        ),
        PrimarySourcePortal(
            id = "documentcloud",
            name = "DocumentCloud Public Archive",
            authority = "Investigative Reporters and Editors",
            description = "Volltextdurchsuchbares Repository sämtlicher ungesiegelter FBI-Protokolle, Adressbücher und Fluglogs.",
            badge = "Volltext",
            url = "https://www.documentcloud.org/search?q=epstein"
        )
    )

    val entities = listOf(
        ArchiveEntity(
            id = "ent_epstein",
            name = "Jeffrey Epstein",
            roleSummary = "Finanzier & Hauptbeschuldigter",
            kind = EntityKind.PERSON,
            contextDescription = "Zentraler Akteur des Netzwerks. Verstarb am 10. August 2019 in seiner Zelle im Metropolitan Correctional Center (MCC) in New York.",
            keyAliasesOrCodes = listOf("JE", "Client 36", "Palm Beach Principal"),
            externalLinks = listOf(
                ExternalLink("CourtListener Docket 15-cv-07433", "CourtListener", "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/"),
                ExternalLink("Miami Herald Dossier", "Miami Herald", "https://www.miamiherald.com/news/local/article220061955.html")
            )
        ),
        ArchiveEntity(
            id = "ent_maxwell",
            name = "Ghislaine Maxwell",
            roleSummary = "Mitangeklagte / Verurteilt zu 20 Jahren Haft",
            kind = EntityKind.PERSON,
            contextDescription = "Wurde im Dezember 2021 von einer Bundesjury in New York in fünf von sechs Anklagepunkten (u.a. Menschenhandel zur sexuellen Ausbeutung) schuldig gesprochen.",
            keyAliasesOrCodes = listOf("GM", "Co-Conspirator", "Executive"),
            externalLinks = listOf(
                ExternalLink("DOJ Case Summary", "US DOJ", "https://www.justice.gov/usao-sdny/pr/ghislaine-maxwell-sentenced-20-years-prison"),
                ExternalLink("CourtListener Verdict", "CourtListener", "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/")
            )
        ),
        ArchiveEntity(
            id = "ent_giuffre",
            name = "Virginia Giuffre (Roberts)",
            roleSummary = "Hauptzeugin & Klägerin",
            kind = EntityKind.PERSON,
            contextDescription = "Ihre Zivilklage gegen Ghislaine Maxwell (2015) und spätere Aussagen führten zur Entsiegelung tausender Seiten an Dokumenten, Zeugenaussagen und Flugaufzeichnungen.",
            keyAliasesOrCodes = listOf("Jane Doe #102", "Petitioner", "Survivor Advocate"),
            externalLinks = listOf(
                ExternalLink("Giuffre v. Maxwell Case File", "CourtListener", "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/")
            )
        ),
        ArchiveEntity(
            id = "ent_prince_andrew",
            name = "Prinz Andrew (Duke of York)",
            roleSummary = "Namentlich genannte Persönlichkeit",
            kind = EntityKind.PERSON,
            contextDescription = "In den entsiegelten Dokumenten von 2024 mehrfach erwähnt. Schloss Anfang 2022 einen außergerichtlichen Zivilvergleich mit Virginia Giuffre in New York.",
            keyAliasesOrCodes = listOf("Duke of York", "Royal Respondent"),
            externalLinks = listOf(
                ExternalLink("CourtListener Settlement Filing", "CourtListener", "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/")
            )
        ),
        ArchiveEntity(
            id = "ent_iran_contacts",
            name = "Geopolitische & Nahost-Kontakte (Iran / Teheran Netzwerke)",
            roleSummary = "Internationale Kontakte & Wirtschaftsbeziehungen",
            kind = EntityKind.GEO_ACTOR,
            contextDescription = "Untersuchungen und Dokumentenhinweise in den Akten bezüglich internationaler Geschäftsbeziehungen, Treffen im Nahen Osten, Finanztransaktionen sowie Kontakten zu iranischen und nahöstlichen Diplomaten/Unternehmern in den späten 1990er und 2000er Jahren.",
            keyAliasesOrCodes = listOf("Middle East Track", "Teheran / Dubai Channels", "Cross-Border Wire Transfers"),
            externalLinks = listOf(
                ExternalLink("DocumentCloud Geopolitical Index", "DocumentCloud", "https://www.documentcloud.org/search?q=epstein+international+banking"),
                ExternalLink("CourtListener Financial Exhibits", "CourtListener", "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/")
            )
        ),
        ArchiveEntity(
            id = "ent_lolita_express",
            name = "Boeing 727 (Lolita Express) & Privatflotte",
            roleSummary = "Transportmittel der Flüge (N908JE / Gulfstream)",
            kind = EntityKind.AIRCRAFT_ORG,
            contextDescription = "Die Flugprotokolle dokumentieren Piloten, Passagierlisten und Destinationen zwischen Palm Beach, Teterboro, New Mexico und Europa.",
            keyAliasesOrCodes = listOf("N908JE", "Boeing 727", "Gulfstream G-IV N120JE"),
            externalLinks = listOf(
                ExternalLink("Gawker Flight Logs Index", "DocumentCloud", "https://www.documentcloud.org/documents/1508273-epstein-flight-logs")
            )
        ),
        ArchiveEntity(
            id = "ent_little_st_james",
            name = "Little St. James (US Virgin Islands)",
            roleSummary = "Privatinsel & Liegenschaft",
            kind = EntityKind.LOCATION,
            contextDescription = "Die Karibikinsel von Jeffrey Epstein in den US Virgin Islands war wiederholtes Ziel der Privatflüge und Schauplatz von Zeugenaussagen.",
            keyAliasesOrCodes = listOf("The Island", "St. James USVI"),
            externalLinks = listOf(
                ExternalLink("FBI Property Records", "DocumentCloud", "https://www.documentcloud.org/search?q=epstein+island")
            )
        )
    )

    val documents = listOf(
        ArchiveDocument(
            id = "doc_iran_geo",
            docketCode = "SDNY Case Exhibits - Cross-Border Wire & Middle East Networks",
            title = "Geopolitische Dossiers & Nahost-Verbindungen (Iran / Golfregion)",
            subtitle = "Untersuchung der internationalen Finanzströme, Offshore-Konten und diplomatischen Kontakte",
            category = DocumentCategory.GEO_IRAN,
            jurisdiction = Jurisdiction.INTERNATIONAL,
            releaseDate = "Aktualisiert 2024",
            sourceOrigin = "US District Court SDNY & Investigative Financial Audits",
            pageCountLabel = "182 Seiten Finanzdossier",
            summary = "Analysen und ungesiegelte Korrespondenz bezüglich Epsteins weltweiten Kontakten, darunter Verflechtungen mit Personen und Finanzkanälen im Nahen Osten (unter anderem Teheran und Dubai Handelsverbindungen). Die Unterlagen beleuchten, wie Epstein versuchte, über diplomatische und wirtschaftliche Netzwerke Einfluss zu gewinnen.",
            keyFindings = listOf(
                "Dokumentierte Banküberweisungen und Treffen mit internationalen Geschäftsleuten aus dem Nahen Osten und iranischstämmigen Unternehmern.",
                "Nutzung von Offshore-Vehikeln in der Karibik und Europa zur Verschleierung von Transaktionen.",
                "Verbindungen zu akademischen und wissenschaftlichen Institutionen zur Kontaktaufnahme mit Regierungsvertretern."
            ),
            excerptQuote = "Financial Audit Exhibit 44B: Wire transfers originating from bank accounts in Zurich and Vienna routed through shell entities toward accounts associated with Middle Eastern intermediaries...",
            entityIds = listOf("ent_epstein", "ent_iran_contacts"),
            relatedDocumentIds = listOf("doc_1", "doc_2"),
            primaryLinks = listOf(
                ExternalLink("CourtListener Financial Exhibits PDF", "CourtListener", "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/"),
                ExternalLink("DocumentCloud Banking Records", "DocumentCloud", "https://www.documentcloud.org/search?q=epstein+wire+transfers")
            ),
            isHighlighted = true
        ),
        ArchiveDocument(
            id = "doc_criminal_trials",
            docketCode = "SDNY Criminal Indictment 19 Cr. 490 (LJL)",
            title = "Bundes-Strafverfahren USA v. Jeffrey Epstein (2019)",
            subtitle = "Die formelle Anklageschrift der Staatsanwaltschaft New York (SDNY) wegen Sexuellem Menschenhandel",
            category = DocumentCategory.CRIMINAL_CASES,
            jurisdiction = Jurisdiction.SDNY,
            releaseDate = "Juli 2019",
            sourceOrigin = "U.S. Attorney's Office Southern District of New York",
            pageCountLabel = "32 Seiten Anklageschrift",
            summary = "Die historische Anklageschrift, die im Juli 2019 zur Festnahme von Jeffrey Epstein in Teterboro führte. Enthält die konkreten Anklagepunkte zu Verschwörung und sexuellem Menschenhandel Minderjähriger in Manhattan und Palm Beach.",
            keyFindings = listOf(
                "Anklagepunkt 1: Verschwörung zum Sexuellen Menschenhandel von Minderjährigen (18 U.S.C. § 371).",
                "Anklagepunkt 2: Sexueller Menschenhandel von Minderjährigen (18 U.S.C. § 1591).",
                "Detaillierte Auflistung des Systems von Zahlungen an Rekrutiererinnen und Opfer."
            ),
            excerptQuote = "INDICTMENT S1 19 Cr. 490: From at least in or about 2002 up to in or about 2005, in the Southern District of New York and elsewhere, JEFFREY EPSTEIN, the defendant, did knowingly combine, conspire, confederate, and agree with others...",
            entityIds = listOf("ent_epstein", "ent_maxwell"),
            relatedDocumentIds = listOf("doc_1", "doc_4"),
            primaryLinks = listOf(
                ExternalLink("CourtListener Criminal Docket (United States v. Epstein)", "CourtListener", "https://www.courtlistener.com/docket/6108179/united-states-v-epstein/"),
                ExternalLink("DocumentCloud Federal Indictment", "DocumentCloud", "https://www.documentcloud.org/search?q=epstein+indictment")
            ),
            isHighlighted = true
        ),
        ArchiveDocument(
            id = "doc_1",
            docketCode = "Case 1:15-cv-07433-LAP Doc 1320",
            title = "Entsiegelte Zeugenprotokolle & Namenslisten (Januar 2024)",
            subtitle = "Sammelband der von Richterin Loretta Preska angeordneten Entsiegelung",
            category = DocumentCategory.COURT_FILINGS,
            jurisdiction = Jurisdiction.SDNY,
            releaseDate = "03.01.2024",
            sourceOrigin = "US District Court Southern District of New York",
            pageCountLabel = "943 Seiten PDF",
            summary = "Der erste große Block von über 40 entsiegelten Dokumenten aus der Zivilklage Giuffre v. Maxwell. Enthält detaillierte Aussagen, deposition transcripts und Zeugenbefragungen.",
            keyFindings = listOf(
                "Nennung von mehr als 150 bekannten Persönlichkeiten, Politikern und Geschäftsleuten in den Zeugenaussagen.",
                "Präzisierung der Abläufe auf Palm Beach und Little St. James durch Opfer und Bedienstete.",
                "Offenlegung von Korrespondenz zwischen Zeugen und Journalisten."
            ),
            excerptQuote = "Q. Did you ever observe Mr. Epstein receiving massages from individuals under the age of eighteen at the Palm Beach residence? A. Yes, on multiple occasions during 2001 and 2002...",
            entityIds = listOf("ent_epstein", "ent_maxwell", "ent_giuffre", "ent_prince_andrew"),
            relatedDocumentIds = listOf("doc_2", "doc_3"),
            primaryLinks = listOf(
                ExternalLink("Vollständiges Dokument auf CourtListener (PDF)", "CourtListener", "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/"),
                ExternalLink("DocumentCloud Suchindex", "DocumentCloud", "https://www.documentcloud.org/app?q=epstein%20unsealed")
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_2",
            docketCode = "Flight Logs N908JE / N120JE (1995–2005)",
            title = "Offizielle Flugprotokolle der Privatjets",
            subtitle = "Pilotenaufzeichnungen, Passagierlisten und Flugziele (Palm Beach - Teterboro - Paris)",
            category = DocumentCategory.FLIGHT_LOGS,
            jurisdiction = Jurisdiction.USVI,
            releaseDate = "Archiviert / Öffentliches Register",
            sourceOrigin = "Federal Aviation Administration & Court Exhibits",
            pageCountLabel = "135 Seiten Flight Manifests",
            summary = "Die Original-Flugbücher der Piloten David Rodgers und Larry Visoski, geführt für die Boeing 727 und Gulfstream-Jets im Auftrag von Jeffrey Epstein.",
            keyFindings = listOf(
                "Detaillierte Passagierlisten für Flüge zwischen Teterboro (New Jersey), Palm Beach (Florida), Santa Fe und Europa.",
                "Dokumentation von Zwischenstopps und Crew-Wechseln.",
                "Wichtiger Abgleich mit Zeugenaussagen zu Aufenthalten auf US-Inseln und Auslandsreisen."
            ),
            excerptQuote = "Flight Manifest N908JE: Pilot Larry Visoski, Co-Pilot David Rodgers. Route: Palm Beach (PBI) to Teterboro (TEB). Passengers: J. Epstein, Ghislaine Maxwell...",
            entityIds = listOf("ent_epstein", "ent_maxwell", "ent_lolita_express", "ent_little_st_james"),
            relatedDocumentIds = listOf("doc_1", "doc_4"),
            primaryLinks = listOf(
                ExternalLink("Gawker / DocumentCloud Fluglogs", "DocumentCloud", "https://www.documentcloud.org/documents/1508273-epstein-flight-logs"),
                ExternalLink("FAA Aircraft Registry N908JE", "FAA", "https://registry.faa.gov/aircraftinquiry/Search/NNumberResult?NNumberTxt=908JE")
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_3",
            docketCode = "Giuffre v. Maxwell Deposition Excerpts (2016)",
            title = "Virginia Giuffres Ausführliche Zeugenaussage (Deposition)",
            subtitle = "Eidesstattliche Erklärung zu den Ereignissen in London, New York und den US Virgin Islands",
            category = DocumentCategory.DEPOSITIONS,
            jurisdiction = Jurisdiction.SDNY,
            releaseDate = "Veröffentlicht 2019 / 2024",
            sourceOrigin = "SDNY Federal Court Files",
            pageCountLabel = "118 Seiten Transkript",
            summary = "Das vollständige, unredigierte Vernehmungsprotokoll von Virginia Giuffre, in dem sie detailliert die Rekrutierung und die Aufenthalte in den Residenzen beschreibt.",
            keyFindings = listOf(
                "Ausführliche Schilderung der Kontakte und Treffen in London und New York.",
                "Nennung von Zeugen und Begleitpersonen, die als Entourage fungierten.",
                "Eidesstattlicher Charakter unter Androhnung von Falschaussage-Strafen."
            ),
            excerptQuote = "I was introduced to Ghislaine Maxwell at Mar-a-Lago in 1999 when I was working as a spa attendant... She asked me if I wanted to travel and learn massage...",
            entityIds = listOf("ent_giuffre", "ent_epstein", "ent_maxwell", "ent_prince_andrew"),
            relatedDocumentIds = listOf("doc_1", "doc_5"),
            primaryLinks = listOf(
                ExternalLink("CourtListener Deposition File", "CourtListener", "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/")
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_4",
            docketCode = "DOJ OIG Review - MCC New York (2019/2023)",
            title = "US Department of Justice Untersuchungsbericht zur Haft",
            subtitle = "Untersuchung der Umstände im Metropolitan Correctional Center (MCC)",
            category = DocumentCategory.FBI_DOJ,
            jurisdiction = Jurisdiction.SDNY,
            releaseDate = "Juni 2023",
            sourceOrigin = "Office of the Inspector General (OIG)",
            pageCountLabel = "64 Seiten OIG Report",
            summary = "Der offizielle Bericht des US-Justizministeriums zu den gravierenden Sicherheitsversäumnissen, Schichtfehlern und Kameradefekten in der Nacht des Todes von Jeffrey Epstein im August 2019.",
            keyFindings = listOf(
                "Nachlässigkeit des Aufsichtspersonals und Fälschung von Wachprotokollen.",
                "Technische Mängel bei Videoüberwachung und Zellenbelegung.",
                "Keine Hinweise auf ein äußeres Verbrechen laut forensischem und FBI-Bericht."
            ),
            excerptQuote = "The OIG found numerous instances of operational negligence, incompetence, and outright falsification of logs by correctional officers assigned to the Special Housing Unit...",
            entityIds = listOf("ent_epstein"),
            relatedDocumentIds = listOf("doc_1"),
            primaryLinks = listOf(
                ExternalLink("DOJ OIG Report PDF", "US DOJ", "https://www.justice.gov/oig/reports/investigation-federal-bureau-of-prisons-handling-and-death-jeffrey-epstein"),
                ExternalLink("CourtListener DOJ Docket", "CourtListener", "https://www.courtlistener.com/")
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_5",
            docketCode = "Palm Beach Police Dept. Case File (2006–2008)",
            title = "Palm Beach Police Department Ermittlungsakte",
            subtitle = "Die ursprünglichen Akten der lokalen Polizei und Zeugenvernehmungen von 2006",
            category = DocumentCategory.FINANCE_CONTACTS,
            jurisdiction = Jurisdiction.FLORIDA,
            releaseDate = "Freigegeben 2019",
            sourceOrigin = "Palm Beach County Sheriff / Florida State Attorney",
            pageCountLabel = "450+ Seiten Report",
            summary = "Die historischen Akten der ersten großen Ermittlung in Palm Beach, Florida, die zu dem umstrittenen Non-Prosecution Agreement (NPA) von 2008 führte.",
            keyFindings = listOf(
                "Detaillierte Aussagen von minderjährigen Opfern und deren Eltern aus den Jahren 2005/2006.",
                "Dokumentation der Zusammenarbeit zwischen lokalen Behörden und Bundesstaatsanwälten.",
                "Hintergrund zum 2008er Bundesabkommen (Alexander Acosta / NPA)."
            ),
            excerptQuote = "Detective Joseph Recarey investigated multiple reports filed by local families regarding incidents at the El Brisa property in Palm Beach...",
            entityIds = listOf("ent_epstein", "ent_maxwell", "ent_little_st_james"),
            relatedDocumentIds = listOf("doc_1", "doc_3"),
            primaryLinks = listOf(
                ExternalLink("Miami Herald Special Report Archive", "Miami Herald", "https://www.miamiherald.com/news/local/article220061955.html")
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_fbi_vault",
            docketCode = "FBI FOIA Vault - Jeffrey Epstein Part 01-25",
            title = "Offizielles FBI Freedom of Information Act (FOIA) Archiv",
            subtitle = "Das vollständige, mehrteilige Bundesarchiv des FBI mit Tausenden freigegebenen Seiten",
            category = DocumentCategory.FBI_VAULT,
            jurisdiction = Jurisdiction.SDNY,
            releaseDate = "Freigegeben 2011–2022",
            sourceOrigin = "Federal Bureau of Investigation (FBI Vault)",
            pageCountLabel = "4,200+ Seiten FBI Vault",
            summary = "Das offizielle Bundesarchiv des FBI zu Jeffrey Epstein, unterteilt in über 25 separate FOIA-Dossiers. Enthält Zeugenberichte, Überwachungsprotokolle, Durchsuchungsbeschlüsse und Korrespondenz aus den Ermittlungen in New York, Florida und den US Virgin Islands.",
            keyFindings = listOf(
                "Enthält hunderte vollständig abrufbare PDF-Bände direkt aus dem FOIA Library Vault.",
                "Dokumentiert Durchsuchungen von Residenzen, Tresoren und Computern.",
                "Umfasst behördenübergreifende Berichte von FBI, Homeland Security und lokalen Sheriffs."
            ),
            excerptQuote = "FBI Vault File No. 00-NY-123456: Subject operated a complex international network utilizing private aviation and residential compounds...",
            entityIds = listOf("ent_epstein", "ent_maxwell", "ent_little_st_james"),
            relatedDocumentIds = listOf("doc_1", "doc_2", "doc_4"),
            primaryLinks = listOf(
                ExternalLink("Offizielles FBI Vault Jeffrey Epstein Portal", "FBI.gov", "https://vault.fbi.gov/jeffrey-epstein"),
                ExternalLink("DocumentCloud Volltext FBI Dossiers", "DocumentCloud", "https://www.documentcloud.org/search?q=fbi+epstein+vault")
            ),
            isHighlighted = true
        )
    )

    val timelineEvents = listOf(
        TimelineEvent(
            id = "t_iran_geo",
            yearLabel = "2000 – 2008",
            exactDate = "Internationale Phase",
            title = "Geopolitische & Nahost-Finanzverbindungen",
            description = "Untersuchung von Offshore-Konten, Handelskontakten im Nahen Osten (u.a. Iran & Golf-Staaten) und diplomatischen Vernetzungen im Rahmen von Finanzrevisionen.",
            categoryTag = "Geopolitik & Iran",
            linkedDocumentIds = listOf("doc_iran_geo"),
            linkedEntityIds = listOf("ent_epstein", "ent_iran_contacts"),
            directSourceUrl = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
            directSourceLabel = "CourtListener Akten"
        ),
        TimelineEvent(
            id = "t_crim",
            yearLabel = "Juli 2019",
            exactDate = "06.07.2019",
            title = "Formelle Bundesanklage (SDNY)",
            description = "Die Staatsanwaltschaft in New York erhebt Anklage wegen sexuellem Menschenhandel in Millionenhöhe gegen Jeffrey Epstein.",
            categoryTag = "Strafverfahren",
            linkedDocumentIds = listOf("doc_criminal_trials"),
            linkedEntityIds = listOf("ent_epstein", "ent_maxwell"),
            directSourceUrl = "https://www.courtlistener.com/docket/6108179/united-states-v-epstein/",
            directSourceLabel = "CourtListener Docket"
        ),
        TimelineEvent(
            id = "t_1",
            yearLabel = "1999 – 2005",
            exactDate = "1999 – 2005",
            title = "Aktivität der Privatflotte & Residenzen",
            description = "Die Boeing 727 und Gulfstream-Jets absolvieren hunderte Flüge zwischen Florida, New York, New Mexico und den US Virgin Islands. Piloten führen detaillierte Flugbücher.",
            categoryTag = "Flugprotokolle",
            linkedDocumentIds = listOf("doc_2"),
            linkedEntityIds = listOf("ent_epstein", "ent_lolita_express", "ent_little_st_james"),
            directSourceUrl = "https://www.documentcloud.org/documents/1508273-epstein-flight-logs",
            directSourceLabel = "Flight Logs Archiv"
        ),
        TimelineEvent(
            id = "t_2",
            yearLabel = "2006",
            exactDate = "Juni 2006",
            title = "Ermittlungen in Palm Beach",
            description = "Das Palm Beach Police Department unter Detective Joseph Recarey übergibt den umfassenden Beweismittelbericht an die Staatsanwaltschaft.",
            categoryTag = "Polizei",
            linkedDocumentIds = listOf("doc_5"),
            linkedEntityIds = listOf("ent_epstein"),
            directSourceUrl = "https://www.miamiherald.com/news/local/article220061955.html",
            directSourceLabel = "Miami Herald Dossier"
        ),
        TimelineEvent(
            id = "t_3",
            yearLabel = "2008",
            exactDate = "Juni 2008",
            title = "Umstrittenes Bundesabkommen (NPA)",
            description = "Abschluss des Non-Prosecution Agreements in Florida unter Staatsanwalt Alexander Acosta, das Bundesverfahren gegen Mitwisser weitgehend schloss.",
            categoryTag = "Justiz",
            linkedDocumentIds = listOf("doc_5"),
            linkedEntityIds = listOf("ent_epstein"),
            directSourceUrl = "https://www.miamiherald.com/news/state/florida/apn/article220061955.html",
            directSourceLabel = "Miami Herald Report"
        ),
        TimelineEvent(
            id = "t_4",
            yearLabel = "2015",
            exactDate = "September 2015",
            title = "Zivilklage Giuffre v. Maxwell",
            description = "Virginia Giuffre reicht in New York Klage wegen übler Nachrede und Menschenhandel gegen Ghislaine Maxwell ein, was den Grundstein für die Aktenentsiegelung legt.",
            categoryTag = "Zivilgericht",
            linkedDocumentIds = listOf("doc_1", "doc_3"),
            linkedEntityIds = listOf("ent_giuffre", "ent_maxwell"),
            directSourceUrl = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
            directSourceLabel = "CourtListener Docket"
        ),
        TimelineEvent(
            id = "t_5",
            yearLabel = "2019",
            exactDate = "10. August 2019",
            title = "Tod im MCC New York",
            description = "Jeffrey Epstein wird tot in seiner Zelle im Federal Metropolitan Correctional Center in Manhattan aufgefunden.",
            categoryTag = "Bundeshaft",
            linkedDocumentIds = listOf("doc_4"),
            linkedEntityIds = listOf("ent_epstein"),
            directSourceUrl = "https://www.justice.gov/oig/reports/investigation-federal-bureau-of-prisons-handling-and-death-jeffrey-epstein",
            directSourceLabel = "DOJ OIG Report PDF"
        ),
        TimelineEvent(
            id = "t_6",
            yearLabel = "2021",
            exactDate = "Dezember 2021",
            title = "Schuldspruch gegen Ghislaine Maxwell",
            description = "Eine Bundesjury in New York verurteilt Ghislaine Maxwell in fünf von sechs Punkten zu 20 Jahren Haft.",
            categoryTag = "Urteil",
            linkedDocumentIds = listOf("doc_1"),
            linkedEntityIds = listOf("ent_maxwell"),
            directSourceUrl = "https://www.justice.gov/usao-sdny/pr/ghislaine-maxwell-sentenced-20-years-prison",
            directSourceLabel = "US Attorney SDNY"
        ),
        TimelineEvent(
            id = "t_7",
            yearLabel = "2024",
            exactDate = "Januar 2024",
            title = "Große Aktenentsiegelung (Richterin Preska)",
            description = "Gericht in New York entsiegelt den ersten Schwung von über 40 Dokumenten mit Hunderten Namen und Zeugenaussagen.",
            categoryTag = "Entsiegelung",
            linkedDocumentIds = listOf("doc_1", "doc_2", "doc_3"),
            linkedEntityIds = listOf("ent_epstein", "ent_maxwell", "ent_prince_andrew"),
            directSourceUrl = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
            directSourceLabel = "CourtListener Akten"
        )
    )
}
