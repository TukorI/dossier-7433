package com.example.data.repository

import com.example.data.model.ArchiveEntity
import com.example.data.model.EntityKind
import com.example.data.model.ExternalLink
import com.example.data.model.GlossaryTerm
import com.example.data.model.LocalizedText
import com.example.data.model.PrimarySourcePortal
import com.example.data.model.TimelineEvent

object ArchiveRepository {

    val documents = ArchiveDocumentsData.documents

    val sourcePortals = listOf(
        PrimarySourcePortal(
            id = "courtlistener",
            name = "CourtListener / RECAP",
            authority = LocalizedText(
                de = "Free Law Project · US-Bundesgerichte",
                en = "Free Law Project · U.S. Federal Courts"
            ),
            description = LocalizedText(
                de = "Öffentliches US-Gerichtsarchiv mit vollständigen Aktenzeichen, Dockets und PDFs aus Giuffre v. Maxwell (1:15-cv-07433) sowie United States v. Epstein (19 Cr. 490).",
                en = "Open-access U.S. federal court archive containing full dockets and filings from Giuffre v. Maxwell (1:15-cv-07433) and United States v. Epstein (19 Cr. 490)."
            ),
            badge = LocalizedText("Gerichtsarchiv", "Court Archive"),
            url = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/"
        ),
        PrimarySourcePortal(
            id = "courtlistener_maxwell",
            name = "CourtListener: US v. Maxwell",
            authority = LocalizedText(
                de = "US-Bezirksgericht SDNY · Akte 20 Cr. 330",
                en = "U.S. District Court SDNY · Case 20 Cr. 330"
            ),
            description = LocalizedText(
                de = "Vollständiges Strafprozess-Docket gegen Ghislaine Maxwell einschließlich Anklageschriften, Anträgen, Jury-Entscheidungen und Strafmaßbegründung.",
                en = "Complete criminal docket in United States v. Ghislaine Maxwell, including indictments, motions, trial filings, and sentencing records."
            ),
            badge = LocalizedText("Strafprozess", "Criminal Docket"),
            url = "https://www.courtlistener.com/docket/17318376/united-states-v-maxwell/"
        ),
        PrimarySourcePortal(
            id = "fbi_vault",
            name = "FBI FOIA Vault",
            authority = LocalizedText(
                de = "Federal Bureau of Investigation",
                en = "Federal Bureau of Investigation"
            ),
            description = LocalizedText(
                de = "Offizielle Freedom-of-Information-Act-Bibliothek des FBI mit den mehrteiligen Freigaben (Parts 01–22+) zu den Ermittlungen in Florida und New York.",
                en = "Official FBI Freedom of Information Act reading room containing multi-part releases (Parts 01–22+) from the Florida and New York investigations."
            ),
            badge = LocalizedText("FOIA-Archiv", "FOIA Vault"),
            url = "https://vault.fbi.gov/jeffrey-epstein"
        ),
        PrimarySourcePortal(
            id = "justice_gov",
            name = "US Department of Justice (DOJ OIG)",
            authority = LocalizedText(
                de = "Office of the Inspector General",
                en = "Office of the Inspector General"
            ),
            description = LocalizedText(
                de = "Offizielle Untersuchungsberichte des US-Justizministeriums, unter anderem zur Haftanstalt Metropolitan Correctional Center (MCC New York).",
                en = "Official U.S. Department of Justice oversight reports, including the 2023 investigation into the Metropolitan Correctional Center (MCC New York)."
            ),
            badge = LocalizedText("Behörde", "Government"),
            url = "https://www.justice.gov/oig/reports/investigation-federal-bureau-of-prisons-handling-and-death-jeffrey-epstein"
        ),
        PrimarySourcePortal(
            id = "documentcloud",
            name = "DocumentCloud Public Archive",
            authority = LocalizedText(
                de = "MuckRock / Investigative Reporters",
                en = "MuckRock / Investigative Reporters"
            ),
            description = LocalizedText(
                de = "Volltextdurchsuchbares Recherche-Archiv für entsiegelte Gerichtsbeilagen, digitalisierte Piloten-Flugprotokolle und Medien-Dossiers.",
                en = "Full-text searchable repository hosting unsealed litigation exhibits, digitized pilot flight logs, and investigative filings."
            ),
            badge = LocalizedText("Volltext-Index", "Full-Text Index"),
            url = "https://www.documentcloud.org/documents/1508273-epstein-flight-logs"
        ),
        PrimarySourcePortal(
            id = "faa_registry",
            name = "FAA Aircraft Registry",
            authority = LocalizedText(
                de = "Federal Aviation Administration (US-Luftfahrtbehörde)",
                en = "Federal Aviation Administration"
            ),
            description = LocalizedText(
                de = "Offizielles US-Luftfahrzeugregister zur Überprüfung historischer Registrierungs- und Halterdaten der Kennung N908JE.",
                en = "Official U.S. civil aircraft registry providing registration history and airframe records for tail number N908JE."
            ),
            badge = LocalizedText("Luftfahrtregister", "Aviation Registry"),
            url = "https://registry.faa.gov/aircraftinquiry/Search/NNumberResult?NNumberTxt=908JE"
        ),
        PrimarySourcePortal(
            id = "miami_herald",
            name = "Miami Herald: Perversion of Justice",
            authority = LocalizedText(
                de = "Investigative Redaktion (Julie K. Brown)",
                en = "Investigative Reporting (Julie K. Brown)"
            ),
            description = LocalizedText(
                de = "Preisgekrönte Recherche-Serie über das Non-Prosecution Agreement (2008) in Florida, die maßgeblich zur Wiederaufnahme der Bundesermittlungen beitrug.",
                en = "Pulitzer-finalist investigative series examining the 2008 Florida Non-Prosecution Agreement that helped prompt renewed federal scrutiny."
            ),
            badge = LocalizedText("Journalismus", "Journalism"),
            url = "https://www.miamiherald.com/news/state/florida/apn/article220061955.html"
        )
    )

    val entities = listOf(
        ArchiveEntity(
            id = "ent_epstein",
            name = LocalizedText("Jeffrey Epstein", "Jeffrey Epstein"),
            roleSummary = LocalizedText(
                de = "Finanzier & Hauptangeklagter (SDNY 19 Cr. 490)",
                en = "Financier & Principal Defendant (SDNY 19 Cr. 490)"
            ),
            kind = EntityKind.PERSON,
            hasArtisticIllustration = true,
            contextDescription = LocalizedText(
                de = "Zentraler Beschuldigter des Bundesstrafverfahrens in New York (2019). Verstarb am 10. August 2019 in Bundeshaft im Metropolitan Correctional Center (MCC) vor Beginn des Hauptverfahrens. Besaß u. a. Anwesen in Manhattan (9 East 71st St), Palm Beach (El Brillo Way), New Mexico (Zorro Ranch) und den USVI.",
                en = "Central defendant in the 2019 Manhattan federal prosecution. Died on August 10, 2019 in federal custody at the Metropolitan Correctional Center (MCC) prior to trial. Held properties in Manhattan (9 East 71st St), Palm Beach (El Brillo Way), New Mexico (Zorro Ranch), and the USVI."
            ),
            dossierHighlights = listOf(
                LocalizedText(
                    de = "2008: Schuldbekenntnis nach Florida-Landesrecht im Rahmen eines umstrittenen Non-Prosecution Agreements (NPA).",
                    en = "2008: State guilty plea in Florida under a controversial federal Non-Prosecution Agreement (NPA)."
                ),
                LocalizedText(
                    de = "Juli 2019: Erneute Anklage durch die US-Bundesstaatsanwaltschaft (SDNY) wegen Verschwörung zum sexuellen Menschenhandel an Minderjährigen.",
                    en = "July 2019: Indicted by Manhattan federal prosecutors (SDNY) on minor sex trafficking and conspiracy counts."
                ),
                LocalizedText(
                    de = "August 2019: Tod in Untersuchungshaft; laut Gerichtsmedizin Suizid, begleitet von schweren Sicherheitsmängeln laut DOJ-OIG-Bericht (2023).",
                    en = "August 2019: Died in custody; ruled suicide by the medical examiner amid severe guard and camera failures documented by DOJ OIG (2023)."
                ),
                LocalizedText(
                    de = "2020–2022: Über den Nachlass wurden mehr als 121 Mio. USD über das EVCP sowie weitere 105+ Mio. USD an die US Virgin Islands gezahlt.",
                    en = "2020–2022: Estate funds distributed $121M+ through the EVCP and $105M+ under the USVI Attorney General settlement."
                )
            ),
            keyAliasesOrCodes = listOf(
                LocalizedText("JE", "JE"),
                LocalizedText("19 Cr. 490", "19 Cr. 490"),
                LocalizedText("Palm Beach / Manhattan / Zorro Ranch", "Palm Beach / Manhattan / Zorro Ranch")
            ),
            externalLinks = listOf(
                ExternalLink(
                    title = LocalizedText("CourtListener Strafverfahren (19 Cr. 490)", "CourtListener Criminal Case (19 Cr. 490)"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/6108179/united-states-v-epstein/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                ),
                ExternalLink(
                    title = LocalizedText("CourtListener Zivilakte (15-cv-07433)", "CourtListener Civil Case (15-cv-07433)"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                )
            )
        ),
        ArchiveEntity(
            id = "ent_maxwell",
            name = LocalizedText("Ghislaine Maxwell", "Ghislaine Maxwell"),
            roleSummary = LocalizedText(
                de = "Verurteilte Mitangeklagte (20 Jahre Bundeshaft)",
                en = "Convicted Co-Conspirator (20-Year Federal Sentence)"
            ),
            kind = EntityKind.PERSON,
            hasArtisticIllustration = true,
            contextDescription = LocalizedText(
                de = "Britisch-amerikanische Unternehmerin und langjährige Vertraute Epsteins. Wurde im Dezember 2021 von einer Bundesjury in New York in fünf von sechs Anklagepunkten schuldig gesprochen.",
                en = "British-American socialite and longtime Epstein associate. Convicted by a federal jury in Manhattan in December 2021 on five of six criminal counts."
            ),
            dossierHighlights = listOf(
                LocalizedText(
                    de = "Dezember 2021: Schuldspruch u. a. wegen sexuellen Menschenhandels zur Ausbeutung Minderjähriger.",
                    en = "December 2021: Convicted of sex trafficking of a minor and conspiracy offenses."
                ),
                LocalizedText(
                    de = "Juni 2022: Verurteilung zu 20 Jahren Bundeshaft sowie 750.000 USD Geldstrafe durch Richterin Alison Nathan.",
                    en = "June 2022: Sentenced by Judge Alison J. Nathan to 20 years in federal prison and a $750,000 fine."
                ),
                LocalizedText(
                    de = "September 2024: Bestätigung des Urteils durch das US-Berufungsgericht (2nd Circuit).",
                    en = "September 2024: Conviction and sentence fully affirmed by the U.S. Court of Appeals (2nd Circuit)."
                )
            ),
            keyAliasesOrCodes = listOf(
                LocalizedText("GM", "GM"),
                LocalizedText("20 Cr. 330", "20 Cr. 330"),
                LocalizedText("Verurteilt 2021", "Convicted 2021")
            ),
            externalLinks = listOf(
                ExternalLink(
                    title = LocalizedText("DOJ-Pressemitteilung zum Strafmaß (20 Jahre)", "DOJ Press Release: 20-Year Sentence"),
                    publisher = "US DOJ",
                    url = "https://www.justice.gov/usao-sdny/pr/ghislaine-maxwell-sentenced-20-years-prison",
                    formatBadge = LocalizedText("BEHÖRDE", "AGENCY")
                ),
                ExternalLink(
                    title = LocalizedText("CourtListener Strafakte (20 Cr. 330)", "CourtListener Criminal Docket (20 Cr. 330)"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/17318376/united-states-v-maxwell/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                )
            )
        ),
        ArchiveEntity(
            id = "ent_giuffre",
            name = LocalizedText("Virginia Giuffre (geb. Roberts)", "Virginia Giuffre (née Roberts)"),
            roleSummary = LocalizedText(
                de = "Klägerin & Hauptzeugin (Giuffre v. Maxwell)",
                en = "Plaintiff & Key Witness (Giuffre v. Maxwell)"
            ),
            kind = EntityKind.PERSON,
            hasArtisticIllustration = true,
            contextDescription = LocalizedText(
                de = "Ihre 2015 eingereichte Zivilklage gegen Ghislaine Maxwell (1:15-cv-07433) war der juristische Auslöser für die gerichtliche Entsiegelung tausender Seiten an Vernehmungsprotokollen und Beweismitteln.",
                en = "Her 2015 civil lawsuit against Ghislaine Maxwell (1:15-cv-07433) became the legal catalyst for unsealing thousands of pages of sworn depositions and litigation exhibits."
            ),
            dossierHighlights = listOf(
                LocalizedText(
                    de = "2015–2017: Zivilprozess gegen Ghislaine Maxwell vor dem US-Bezirksgericht (SDNY), beigelegt durch Vergleich.",
                    en = "2015–2017: Civil suit against Ghislaine Maxwell in SDNY, resolved via confidential settlement."
                ),
                LocalizedText(
                    de = "2016: Ausführliche eidesstattliche Vernehmung (Deposition), später in großen Teilen gerichtlich entsiegelt.",
                    en = "2016: Extensive sworn deposition testimony, later largely unsealed by federal court order."
                ),
                LocalizedText(
                    de = "2024: Gerichtliche Freigabe zahlreicher weiterer Prozessbeilagen durch Richterin Loretta Preska.",
                    en = "2024: Further batches of exhibits released under orders issued by Judge Loretta A. Preska."
                )
            ),
            keyAliasesOrCodes = listOf(
                LocalizedText("Klägerin", "Plaintiff"),
                LocalizedText("1:15-cv-07433", "1:15-cv-07433"),
                LocalizedText("Vernehmung 2016", "2016 Deposition")
            ),
            externalLinks = listOf(
                ExternalLink(
                    title = LocalizedText("Giuffre v. Maxwell Prozessakte", "Giuffre v. Maxwell Civil Docket"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                )
            )
        ),
        ArchiveEntity(
            id = "ent_prince_andrew",
            name = LocalizedText("Prinz Andrew (Duke of York)", "Prince Andrew (Duke of York)"),
            roleSummary = LocalizedText(
                de = "In Zivilakten genannter Beteiligter · Zivilvergleich 2022",
                en = "Named in Civil Filings · 2022 Out-of-Court Settlement"
            ),
            kind = EntityKind.PERSON,
            hasArtisticIllustration = true,
            contextDescription = LocalizedText(
                de = "In den entsiegelten Zivilakten von Giuffre v. Maxwell mehrfach namentlich erwähnt. Bestritt die erhobenen Vorwürfe durchgehend und schloss Anfang 2022 in der separaten Zivilklage (21-cv-06702) einen außergerichtlichen Vergleich ohne Schuldeingeständnis.",
                en = "Named repeatedly in unsealed Giuffre v. Maxwell civil exhibits. Consistently denied all allegations and entered into an out-of-court settlement in February 2022 in separate civil litigation (21-cv-06702) without admission of liability."
            ),
            dossierHighlights = listOf(
                LocalizedText(
                    de = "Keine strafrechtliche Anklage in den USA oder in Großbritannien.",
                    en = "No criminal charges brought in the United States or the United Kingdom."
                ),
                LocalizedText(
                    de = "August 2021: Zivilklage durch Virginia Giuffre in New York nach dem Child Victims Act eingereicht.",
                    en = "August 2021: Civil action filed by Virginia Giuffre in New York under the Child Victims Act."
                ),
                LocalizedText(
                    de = "Februar 2022: Außergerichtliche Einigung (Settlement) ohne formelles Schuldanerkenntnis.",
                    en = "February 2022: Out-of-court settlement reached without formal admission of liability."
                )
            ),
            keyAliasesOrCodes = listOf(
                LocalizedText("Zivilvergleich 2022", "2022 Settlement"),
                LocalizedText("Keine Strafanklage", "No Criminal Charges"),
                LocalizedText("Entsiegelung 2024", "2024 Unsealing")
            ),
            externalLinks = listOf(
                ExternalLink(
                    title = LocalizedText("CourtListener Giuffre v. Prince Andrew (21-cv-06702)", "CourtListener: Giuffre v. Prince Andrew (21-cv-06702)"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/60138700/giuffre-v-prince-andrew/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                ),
                ExternalLink(
                    title = LocalizedText("CourtListener Giuffre v. Maxwell Docket", "CourtListener: Giuffre v. Maxwell Docket"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                )
            )
        ),
        ArchiveEntity(
            id = "ent_iran_contacts",
            name = LocalizedText("Internationale & Nahost-Finanzkontakte", "Cross-Border & Middle East Contacts"),
            roleSummary = LocalizedText(
                de = "Grenzüberschreitende Zahlungsströme & Banken-Compliance",
                en = "Cross-Border Transfers, Offshore Trusts & Bank Compliance"
            ),
            kind = EntityKind.GEO_ACTOR,
            hasArtisticIllustration = true,
            contextDescription = LocalizedText(
                de = "Dokumentierte internationale Finanzströme, Offshore-Trusts auf den US Virgin Islands sowie veröffentlichte Korrespondenz zu Epsteins Kontakten im Nahen Osten (einschließlich Gesprächskontakten mit politischen und wirtschaftlichen Akteuren sowie behördlichen Compliance-Prüfungen).",
                en = "Documented cross-border financial flows, U.S. Virgin Islands offshore trusts, and released correspondence concerning Epstein's Middle East contacts alongside regulatory compliance lawsuits."
            ),
            dossierHighlights = listOf(
                LocalizedText(
                    de = "2023: Zivilklagen der US Virgin Islands gegen JPMorgan Chase & Deutsche Bank deckten jahrelange Warnsignale bei internationalen Geldtransfers auf.",
                    en = "2023: USVI lawsuits against JPMorgan Chase and Deutsche Bank revealed years of missed red flags on large international wire transfers."
                ),
                LocalizedText(
                    de = "Öffentliche Berichte und veröffentlichte Terminkalender dokumentieren Epsteins Versuche, als Vermittler bei Nahost- und Golfstaaten-Kontakten aufzutreten.",
                    en = "Public reporting and released schedules document Epstein's efforts to position himself as an intermediary in Middle East and Gulf contacts."
                ),
                LocalizedText(
                    de = "Unterschiedliche Aktenlage: Banken-Compliance und Millionen-Vergleiche sind gerichtlich protokolliert; politische Kontakte stammen überwiegend aus veröffentlichter Korrespondenz.",
                    en = "Source distinction: bank compliance failures and settlements are court-documented; political contacts derive mainly from published correspondence."
                )
            ),
            keyAliasesOrCodes = listOf(
                LocalizedText("USVI-Bankenklagen", "USVI Bank Suits"),
                LocalizedText("Offshore-Trusts", "Offshore Trusts"),
                LocalizedText("Nahost-Kontakte", "Middle East Contacts")
            ),
            externalLinks = listOf(
                ExternalLink(
                    title = LocalizedText("CourtListener Suche: USVI v. JPMorgan", "CourtListener Search: USVI v. JPMorgan"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/?q=1%3A22-cv-10904",
                    formatBadge = LocalizedText("DOCKET-SUCHE", "DOCKET SEARCH")
                ),
                ExternalLink(
                    title = LocalizedText("DocumentCloud Suche: Finanz- & Bankbelege", "DocumentCloud Search: Financial & Bank Records"),
                    publisher = "DocumentCloud",
                    url = "https://www.documentcloud.org/search?q=epstein+jpmorgan",
                    formatBadge = LocalizedText("SUCHINDEX", "SEARCH INDEX")
                )
            )
        ),
        ArchiveEntity(
            id = "ent_lolita_express",
            name = LocalizedText("Privatflotte (N908JE / Boeing 727 & Gulfstream)", "Private Fleet (N908JE / Boeing 727 & Gulfstream)"),
            roleSummary = LocalizedText(
                de = "Dokumentierte Flugzeuge & Piloten-Flugbücher",
                en = "Registered Aircraft & Handwritten Pilot Flight Logs"
            ),
            kind = EntityKind.AIRCRAFT_ORG,
            hasArtisticIllustration = true,
            contextDescription = LocalizedText(
                de = "Die handschriftlichen Flugbücher der Piloten Larry Visoski und David Rodgers dokumentieren Flüge zwischen Palm Beach, Teterboro, Santa Fe, den US Virgin Islands und Europa zwischen 1995 und 2005.",
                en = "Handwritten pilot logbooks kept by Larry Visoski and David Rodgers record private flights between Palm Beach, Teterboro, Santa Fe, the U.S. Virgin Islands, and Europe from 1995 to 2005."
            ),
            dossierHighlights = listOf(
                LocalizedText(
                    de = "Boeing 727-31 (Kennung N908JE) und Gulfstream-Jets (u. a. N120JE) im offiziellen Luftfahrzeugregister der FAA erfasst.",
                    en = "Boeing 727-31 (tail N908JE) and Gulfstream jets (including N120JE) recorded in the official FAA civil aircraft registry."
                ),
                LocalizedText(
                    de = "Original-Flugmanifeste wurden als Beweismittel sowohl in Zivilklagen als auch im Strafverfahren gegen Ghislaine Maxwell herangezogen.",
                    en = "Original flight manifests were introduced as exhibits in both civil litigation and the federal trial of Ghislaine Maxwell."
                ),
                LocalizedText(
                    de = "Eine Eintragung als Passagier belegt ausschließlich eine Mitreise, kein Fehlverhalten.",
                    en = "A passenger entry establishes only travel on the aircraft, not wrongdoing."
                )
            ),
            keyAliasesOrCodes = listOf(
                LocalizedText("N908JE", "N908JE"),
                LocalizedText("Boeing 727", "Boeing 727"),
                LocalizedText("N120JE", "N120JE")
            ),
            externalLinks = listOf(
                ExternalLink(
                    title = LocalizedText("Digitalisierte Original-Flugprotokolle", "Digitized Original Flight Logs"),
                    publisher = "DocumentCloud",
                    url = "https://www.documentcloud.org/documents/1508273-epstein-flight-logs",
                    formatBadge = LocalizedText("PDF / DOKUMENT", "PDF / DOCUMENT")
                ),
                ExternalLink(
                    title = LocalizedText("FAA-Luftfahrzeugregister N908JE", "FAA Aircraft Registry N908JE"),
                    publisher = "FAA",
                    url = "https://registry.faa.gov/aircraftinquiry/Search/NNumberResult?NNumberTxt=908JE",
                    formatBadge = LocalizedText("REGISTER", "REGISTRY")
                )
            )
        ),
        ArchiveEntity(
            id = "ent_little_st_james",
            name = LocalizedText("Little St. James (US Virgin Islands)", "Little St. James (U.S. Virgin Islands)"),
            roleSummary = LocalizedText(
                de = "Privatinsel & Schauplatz in Gerichtsakten",
                en = "Private Island & Central Property in Court Filings"
            ),
            kind = EntityKind.LOCATION,
            hasArtisticIllustration = true,
            contextDescription = LocalizedText(
                de = "Epsteins Hauptwohnsitz in den US Virgin Islands (erworben 1998; 2016 erweitert durch Nachbarinsel Great St. James), häufiger Zielort der Privatflüge sowie zentraler Gegenstand von Durchsuchungen und Zivilklagen des Generalstaatsanwalts der USVI.",
                en = "Epstein's primary residence in the U.S. Virgin Islands (acquired 1998, joined by neighboring Great St. James in 2016), a frequent flight destination, and a central focus of federal searches and USVI enforcement litigation."
            ),
            dossierHighlights = listOf(
                LocalizedText(
                    de = "August 2019: Gegenstand von Durchsuchungen durch FBI- und NYPD-Ermittler nach Epsteins Verhaftung.",
                    en = "August 2019: Searched by FBI and NYPD investigators following Epstein's federal arrest."
                ),
                LocalizedText(
                    de = "Verwaltet über Offshore-Gesellschaften (u. a. Southern Trust Company) auf St. Thomas, USVI.",
                    en = "Administered through offshore holding entities (including Southern Trust Company) based on St. Thomas, USVI."
                ),
                LocalizedText(
                    de = "2022–2023: Verkaufserlöse flossen im Rahmen des USVI-Vergleichs anteilig in Entschädigungs- und Hilfsprogramme.",
                    en = "2022–2023: Sale proceeds were allocated in part to compensation and survivor support under the USVI settlement."
                )
            ),
            keyAliasesOrCodes = listOf(
                LocalizedText("St. Thomas / USVI", "St. Thomas / USVI"),
                LocalizedText("Southern Trust", "Southern Trust"),
                LocalizedText("Great St. James", "Great St. James")
            ),
            externalLinks = listOf(
                ExternalLink(
                    title = LocalizedText("FBI FOIA Vault (inkl. Ermittlungsakten)", "FBI FOIA Vault (Investigative Records)"),
                    publisher = "FBI.gov",
                    url = "https://vault.fbi.gov/jeffrey-epstein",
                    formatBadge = LocalizedText("FOIA-ARCHIV", "FOIA ARCHIVE")
                )
            )
        )
    )

    val timelineEvents = listOf(
        TimelineEvent(
            id = "t_1",
            yearLabel = "1995 – 2005",
            exactDate = LocalizedText("1995 – 2005", "1995 – 2005"),
            title = LocalizedText(
                de = "Aufzeichnungen der Privatflotte (N908JE)",
                en = "Private Fleet Flight Logs (N908JE)"
            ),
            description = LocalizedText(
                de = "Piloten führen detaillierte Flugbücher für die Boeing 727 und Gulfstream-Jets zwischen Florida, New York, New Mexico und St. Thomas (USVI).",
                en = "Pilots maintain handwritten flight logbooks for the Boeing 727 and Gulfstream jets flying between Florida, New York, New Mexico, and St. Thomas (USVI)."
            ),
            categoryTag = LocalizedText("Flugprotokolle", "Flight Logs"),
            linkedDocumentIds = listOf("doc_2"),
            linkedEntityIds = listOf("ent_epstein", "ent_maxwell", "ent_lolita_express", "ent_little_st_james"),
            directSourceUrl = "https://www.documentcloud.org/documents/1508273-epstein-flight-logs",
            directSourceLabel = LocalizedText("Flugprotokolle öffnen", "Open Flight Logs"),
            destinationNote = LocalizedText(
                de = "Öffnet die digitalisierten Original-Flugbücher auf DocumentCloud (öffentliches Volltextarchiv).",
                en = "Opens the digitized original pilot flight logs on DocumentCloud (public full-text archive)."
            )
        ),
        TimelineEvent(
            id = "t_iran_geo",
            yearLabel = "2000 – 2019",
            exactDate = LocalizedText("Internationale Transfers", "Cross-Border Transfers"),
            title = LocalizedText(
                de = "Offshore-Strukturen & Nahost-Kontakte",
                en = "Offshore Trusts & Middle East Contacts"
            ),
            description = LocalizedText(
                de = "Offshore-Trusts auf den USVI sowie internationale Kontakte im Nahen Osten rücken später in Banken-Compliance-Klagen in den Fokus.",
                en = "USVI offshore trust structures and international Middle East contacts later become central to major bank compliance lawsuits."
            ),
            categoryTag = LocalizedText("Finanzen & Geopolitik", "Finance & Geopolitics"),
            linkedDocumentIds = listOf("doc_iran_geo"),
            linkedEntityIds = listOf("ent_epstein", "ent_iran_contacts"),
            directSourceUrl = "https://www.documentcloud.org/search?q=epstein+jpmorgan",
            directSourceLabel = LocalizedText("Finanz-Index", "Financial Index"),
            destinationNote = LocalizedText(
                de = "Öffnet die Suche zu den Banken- und Compliance-Klagen (JPMorgan / USVI) auf DocumentCloud.",
                en = "Opens DocumentCloud search results covering the USVI and JPMorgan compliance filings."
            )
        ),
        TimelineEvent(
            id = "t_2",
            yearLabel = "2006 – 2008",
            exactDate = LocalizedText("2006 – 2008", "2006 – 2008"),
            title = LocalizedText(
                de = "Palm Beach Ermittlungen & Bundesdeal (NPA)",
                en = "Palm Beach Investigation & 2008 Federal Deal (NPA)"
            ),
            description = LocalizedText(
                de = "Nach polizeilichen Ermittlungen in Florida endet das Verfahren 2008 mit einem umstrittenen Non-Prosecution Agreement (NPA) ohne Bundesanklage.",
                en = "Following the Palm Beach police investigation, federal prosecutors sign a controversial 2008 Non-Prosecution Agreement (NPA) resolving the probe with a state plea."
            ),
            categoryTag = LocalizedText("Polizei & Justiz", "Police & Justice"),
            linkedDocumentIds = listOf("doc_5", "doc_cvra_florida", "doc_fbi_vault"),
            linkedEntityIds = listOf("ent_epstein"),
            directSourceUrl = "https://www.miamiherald.com/news/state/florida/apn/article220061955.html",
            directSourceLabel = LocalizedText("Miami Herald Dossier", "Miami Herald Series"),
            destinationNote = LocalizedText(
                de = "Öffnet die investigative Rechercheserie „Perversion of Justice“ des Miami Herald zum NPA von 2008.",
                en = "Opens the Miami Herald's investigative series \"Perversion of Justice\" examining the 2008 NPA."
            )
        ),
        TimelineEvent(
            id = "t_4",
            yearLabel = "2015",
            exactDate = LocalizedText("September 2015", "September 2015"),
            title = LocalizedText(
                de = "Zivilklage Giuffre v. Maxwell (1:15-cv-07433)",
                en = "Civil Suit Filed: Giuffre v. Maxwell (1:15-cv-07433)"
            ),
            description = LocalizedText(
                de = "Virginia Giuffre reicht in Manhattan Zivilklage gegen Ghislaine Maxwell ein – die Grundlage für alle späteren Aktenentsiegelungen.",
                en = "Virginia Giuffre files a civil defamation lawsuit against Ghislaine Maxwell in Manhattan — laying the legal foundation for future unsealings."
            ),
            categoryTag = LocalizedText("Zivilgericht", "Civil Court"),
            linkedDocumentIds = listOf("doc_1", "doc_3"),
            linkedEntityIds = listOf("ent_giuffre", "ent_maxwell"),
            directSourceUrl = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
            directSourceLabel = LocalizedText("CourtListener Docket", "CourtListener Docket"),
            destinationNote = LocalizedText(
                de = "Öffnet das vollständige öffentliche Bundesgerichts-Docket (1:15-cv-07433) auf CourtListener.",
                en = "Opens the full public federal docket (1:15-cv-07433) on CourtListener."
            )
        ),
        TimelineEvent(
            id = "t_cvra",
            yearLabel = "Februar 2019",
            exactDate = LocalizedText("21.02.2019", "Feb 21, 2019"),
            title = LocalizedText(
                de = "CVRA-Urteil: Geheim-NPA verletzte Opferrechte",
                en = "CVRA Ruling: Secret Florida NPA Violated Victims' Rights"
            ),
            description = LocalizedText(
                de = "Bundesrichter Kenneth Marra stellt in Florida fest, dass die Staatsanwaltschaft Opfer entgegen dem Crime Victims' Rights Act (CVRA) nicht über das NPA von 2008 informiert hatte.",
                en = "Federal Judge Kenneth Marra rules in Florida that prosecutors violated the Crime Victims' Rights Act by concealing the 2008 NPA from victims."
            ),
            categoryTag = LocalizedText("Opferrechte", "Victims' Rights"),
            linkedDocumentIds = listOf("doc_cvra_florida", "doc_5"),
            linkedEntityIds = listOf("ent_epstein"),
            directSourceUrl = "https://www.courtlistener.com/docket/4215928/jane-doe-1-v-united-states/",
            directSourceLabel = LocalizedText("CVRA-Docket", "CVRA Docket"),
            destinationNote = LocalizedText(
                de = "Öffnet die Bundesgerichtsakte Doe v. United States (9:08-cv-80736) auf CourtListener.",
                en = "Opens the federal court docket Doe v. United States (9:08-cv-80736) on CourtListener."
            )
        ),
        TimelineEvent(
            id = "t_crim",
            yearLabel = "Juli 2019",
            exactDate = LocalizedText("08.07.2019", "July 8, 2019"),
            title = LocalizedText(
                de = "Formelle Bundesanklage (SDNY 19 Cr. 490)",
                en = "Federal Sex Trafficking Indictment (SDNY 19 Cr. 490)"
            ),
            description = LocalizedText(
                de = "Die Bundesstaatsanwaltschaft in New York erhebt Anklage wegen sexuellen Menschenhandels an Minderjährigen gegen Jeffrey Epstein.",
                en = "Federal prosecutors in Manhattan indict Jeffrey Epstein on charges of sex trafficking of minors and conspiracy."
            ),
            categoryTag = LocalizedText("Strafverfahren", "Criminal Case"),
            linkedDocumentIds = listOf("doc_criminal_trials", "doc_fbi_vault"),
            linkedEntityIds = listOf("ent_epstein", "ent_maxwell"),
            directSourceUrl = "https://www.courtlistener.com/docket/6108179/united-states-v-epstein/",
            directSourceLabel = LocalizedText("Straf-Docket öffnen", "Open Criminal Docket"),
            destinationNote = LocalizedText(
                de = "Öffnet das Strafverfahren United States v. Epstein (19 Cr. 490) direkt auf CourtListener.",
                en = "Opens the criminal docket United States v. Epstein (19 Cr. 490) directly on CourtListener."
            )
        ),
        TimelineEvent(
            id = "t_5",
            yearLabel = "August 2019",
            exactDate = LocalizedText("10.08.2019", "Aug 10, 2019"),
            title = LocalizedText(
                de = "Tod im MCC New York & OIG-Untersuchung",
                en = "Death at MCC New York & DOJ OIG Investigation"
            ),
            description = LocalizedText(
                de = "Jeffrey Epstein wird tot in seiner Zelle im Metropolitan Correctional Center aufgefunden; der DOJ-OIG-Bericht (2023) dokumentiert schwere Sicherheitsmängel.",
                en = "Jeffrey Epstein is found dead in his cell at the Metropolitan Correctional Center; a 2023 DOJ OIG review later documents severe institutional failures."
            ),
            categoryTag = LocalizedText("Bundeshaft", "Federal Custody"),
            linkedDocumentIds = listOf("doc_4"),
            linkedEntityIds = listOf("ent_epstein"),
            directSourceUrl = "https://www.justice.gov/oig/reports/investigation-federal-bureau-of-prisons-handling-and-death-jeffrey-epstein",
            directSourceLabel = LocalizedText("DOJ-OIG-Bericht", "DOJ OIG Report"),
            destinationNote = LocalizedText(
                de = "Öffnet den offiziellen Prüfbericht des US-Justizministeriums (Office of the Inspector General).",
                en = "Opens the official U.S. Department of Justice Office of the Inspector General report."
            )
        ),
        TimelineEvent(
            id = "t_6",
            yearLabel = "2021 – 2022",
            exactDate = LocalizedText("Dezember 2021 / Juni 2022", "Dec 2021 / June 2022"),
            title = LocalizedText(
                de = "Schuldspruch & Verurteilung von Ghislaine Maxwell",
                en = "Conviction & Sentencing of Ghislaine Maxwell"
            ),
            description = LocalizedText(
                de = "Eine Bundesjury in New York spricht Ghislaine Maxwell in fünf Punkten schuldig; im Juni 2022 folgt das Strafmaß von 20 Jahren Bundeshaft.",
                en = "A federal jury in Manhattan convicts Ghislaine Maxwell on five counts; in June 2022 she is sentenced to 20 years in federal prison."
            ),
            categoryTag = LocalizedText("Urteil", "Conviction"),
            linkedDocumentIds = listOf("doc_maxwell_criminal", "doc_1", "doc_criminal_trials"),
            linkedEntityIds = listOf("ent_maxwell"),
            directSourceUrl = "https://www.justice.gov/usao-sdny/pr/ghislaine-maxwell-sentenced-20-years-prison",
            directSourceLabel = LocalizedText("DOJ-Urteilsmeldung", "DOJ Release"),
            destinationNote = LocalizedText(
                de = "Öffnet die offizielle Mitteilung der US-Staatsanwaltschaft SDNY zum Strafmaß.",
                en = "Opens the official U.S. Attorney's Office (SDNY) sentencing press release."
            )
        ),
        TimelineEvent(
            id = "t_andrew",
            yearLabel = "Februar 2022",
            exactDate = LocalizedText("15.02.2022", "Feb 15, 2022"),
            title = LocalizedText(
                de = "Zivilvergleich Giuffre v. Prince Andrew",
                en = "Civil Settlement: Giuffre v. Prince Andrew"
            ),
            description = LocalizedText(
                de = "Die im August 2021 in New York eingereichte Zivilklage (21-cv-06702) endet mit einem außergerichtlichen Vergleich ohne formelles Schuldeingeständnis.",
                en = "The August 2021 civil lawsuit in New York (21-cv-06702) concludes via an out-of-court settlement without admission of liability."
            ),
            categoryTag = LocalizedText("Zivilvergleich", "Civil Settlement"),
            linkedDocumentIds = listOf("doc_andrew_civil", "doc_1"),
            linkedEntityIds = listOf("ent_giuffre", "ent_prince_andrew"),
            directSourceUrl = "https://www.courtlistener.com/docket/60138700/giuffre-v-prince-andrew/",
            directSourceLabel = LocalizedText("Zivil-Docket", "Civil Docket"),
            destinationNote = LocalizedText(
                de = "Öffnet das öffentliche Gerichts-Docket 1:21-cv-06702 auf CourtListener.",
                en = "Opens the public court docket 1:21-cv-06702 on CourtListener."
            )
        ),
        TimelineEvent(
            id = "t_banks",
            yearLabel = "2023",
            exactDate = LocalizedText("Mai – November 2023", "May – Nov 2023"),
            title = LocalizedText(
                de = "Millionen-Vergleiche von JPMorgan & Deutscher Bank",
                en = "JPMorgan & Deutsche Bank Civil Settlements"
            ),
            description = LocalizedText(
                de = "Im Rahmen von Sammelklagen und USVI-Verfahren einigen sich JPMorgan Chase (290 Mio. + 75 Mio. USD) und die Deutsche Bank (75 Mio. USD) auf umfassende Zivilvergleiche.",
                en = "In class actions and USVI enforcement litigation, JPMorgan Chase ($290M + $75M) and Deutsche Bank ($75M) reach major civil settlements without admitting liability."
            ),
            categoryTag = LocalizedText("Banken-Compliance", "Bank Compliance"),
            linkedDocumentIds = listOf("doc_iran_geo", "doc_victims_fund"),
            linkedEntityIds = listOf("ent_iran_contacts", "ent_little_st_james"),
            directSourceUrl = "https://www.documentcloud.org/search?q=epstein+jpmorgan",
            directSourceLabel = LocalizedText("Banken-Dokumente", "Bank Records"),
            destinationNote = LocalizedText(
                de = "Öffnet recherchierte Prozessbeilagen und Vergleichsdokumente auf DocumentCloud.",
                en = "Opens indexed banking litigation filings and settlement documents on DocumentCloud."
            )
        ),
        TimelineEvent(
            id = "t_7",
            yearLabel = "Januar 2024",
            exactDate = LocalizedText("03.01.2024", "Jan 3, 2024"),
            title = LocalizedText(
                de = "Entsiegelung weiterer Prozessbeilagen",
                en = "Major Unsealing of Giuffre v. Maxwell Exhibits"
            ),
            description = LocalizedText(
                de = "Auf Anordnung von Richterin Loretta Preska veröffentlicht das Bundesgericht in New York schrittweise hunderte zuvor versiegelte Dokumente.",
                en = "Under orders from Judge Loretta A. Preska, the Manhattan federal court sequentially releases hundreds of previously sealed litigation exhibits."
            ),
            categoryTag = LocalizedText("Entsiegelung", "Unsealing"),
            linkedDocumentIds = listOf("doc_1", "doc_3"),
            linkedEntityIds = listOf("ent_epstein", "ent_maxwell", "ent_giuffre", "ent_prince_andrew"),
            directSourceUrl = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
            directSourceLabel = LocalizedText("Entsiegelte Akten", "Unsealed Filings"),
            destinationNote = LocalizedText(
                de = "Öffnet das CourtListener-Docket mit den freigegebenen Dokumentenpaketen aus 2024.",
                en = "Opens the CourtListener docket containing the 2024 unsealed document releases."
            )
        ),
        TimelineEvent(
            id = "t_8",
            yearLabel = "September 2024",
            exactDate = LocalizedText("17.09.2024", "Sept 17, 2024"),
            title = LocalizedText(
                de = "Berufungsgericht bestätigt Urteil gegen Maxwell",
                en = "Second Circuit Affirms Maxwell Conviction"
            ),
            description = LocalizedText(
                de = "Das US-Berufungsgericht (2nd Circuit) weist Maxwells Berufung zurück und bestätigt die 20-jährige Bundeshaftstrafe rechtskräftig.",
                en = "The U.S. Court of Appeals for the Second Circuit rejects Maxwell's appeal and affirms her 20-year federal prison sentence."
            ),
            categoryTag = LocalizedText("Berufungsurteil", "Appellate Ruling"),
            linkedDocumentIds = listOf("doc_maxwell_criminal"),
            linkedEntityIds = listOf("ent_maxwell"),
            directSourceUrl = "https://www.courtlistener.com/docket/17318376/united-states-v-maxwell/",
            directSourceLabel = LocalizedText("Prozess-Docket", "Trial Docket"),
            destinationNote = LocalizedText(
                de = "Öffnet das Strafverfahren United States v. Maxwell (20 Cr. 330) auf CourtListener.",
                en = "Opens United States v. Maxwell (20 Cr. 330) on CourtListener."
            )
        )
    )

    val glossaryTerms = listOf(
        GlossaryTerm(
            term = "Docket",
            fullTitle = LocalizedText("Gerichtsregister / Verfahrensakte", "Official Court Docket"),
            explanation = LocalizedText(
                de = "Chronologisches amtliches Verzeichnis eines US-Gerichts, in dem jeder Antrag, Beschluss, jede Klage und jede entsiegelte Anlage mit laufender Nummer registriert wird.",
                en = "The official chronological court record tracking every motion, order, filing, and unsealed exhibit under a federal case number."
            )
        ),
        GlossaryTerm(
            term = "Deposition",
            fullTitle = LocalizedText("Eidesstattliche Zeugenvernehmung", "Sworn Out-of-Court Testimony"),
            explanation = LocalizedText(
                de = "Befragung von Zeugen oder Prozessparteien unter Eid vor Prozessbeginn in Anwesenheit der Anwälte, die protokolliert und teils später entsiegelt wird.",
                en = "Sworn testimony given under oath outside the courtroom prior to trial, transcribed verbatim and sometimes unsealed by later court order."
            )
        ),
        GlossaryTerm(
            term = "NPA (Non-Prosecution Agreement)",
            fullTitle = LocalizedText("Vereinbarung über den Verzicht auf Strafverfolgung", "Non-Prosecution Agreement"),
            explanation = LocalizedText(
                de = "Schriftliche Vereinbarung der US-Staatsanwaltschaft von 2007/2008 in Florida, unter bestimmten Auflagen auf eine Bundesanklage zu verzichten.",
                en = "A 2007/2008 agreement by federal prosecutors in Florida to refrain from federal prosecution in exchange for a state-level plea."
            )
        ),
        GlossaryTerm(
            term = "CVRA (Crime Victims' Rights Act)",
            fullTitle = LocalizedText("US-Bundesgesetz über Opferrechte", "Crime Victims' Rights Act (18 U.S.C. § 3771)"),
            explanation = LocalizedText(
                de = "Bundesgesetz von 2004, das Betroffenen von Straftaten u. a. ein Recht auf rechtzeitige Information und Anhörung vor staatsanwaltschaftlichen Einigungen einräumt.",
                en = "A 2004 federal statute granting crime victims enforceable rights to timely notice and conferral before prosecutorial agreements."
            )
        ),
        GlossaryTerm(
            term = "FOIA (b)(6) & (b)(7)(C)",
            fullTitle = LocalizedText("Datenschutz-Ausnahmen im Informationsfreiheitsgesetz", "FOIA Privacy Exemptions"),
            explanation = LocalizedText(
                de = "Gesetzliche Rechtsgrundlagen, mit denen das FBI in öffentlichen Vault-PDFs Namen und Kontaktdaten unbeteiligter Personen oder Betroffener schwärzt.",
                en = "Statutory privacy exemptions used by the FBI in Vault PDFs to redact identifying details of victims, witnesses, and third parties."
            )
        ),
        GlossaryTerm(
            term = "Nolle Prosequi",
            fullTitle = LocalizedText("Formelle Verfahrenseinstellung", "Formal Dismissal of Charges"),
            explanation = LocalizedText(
                de = "Verfahrensrechtliche Erklärung der Staatsanwaltschaft zur Beendigung einer Strafanklage – im Verfahren 19 Cr. 490 im August 2019 infolge des Todes des Angeklagten.",
                en = "A formal notice by prosecutors abandoning criminal charges — entered in 19 Cr. 490 in August 2019 following the defendant's death."
            )
        ),
        GlossaryTerm(
            term = "SAR (Suspicious Activity Report)",
            fullTitle = LocalizedText("Geldwäsche-Verdachtsmeldung", "Suspicious Activity Report"),
            explanation = LocalizedText(
                de = "Vertrauliche Meldung von Banken an die US-Finanzaufsicht FinCEN bei ungewöhnlichen oder potenziell rechtswidrigen Transaktionen.",
                en = "A confidential regulatory report filed by banks with FinCEN when transactions trigger anti-money-laundering red flags."
            )
        )
    )
}
