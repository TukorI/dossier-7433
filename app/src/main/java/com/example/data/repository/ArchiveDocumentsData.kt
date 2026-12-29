package com.example.data.repository

import com.example.data.model.ArchiveDocument
import com.example.data.model.DocumentCategory
import com.example.data.model.ExternalLink
import com.example.data.model.Jurisdiction
import com.example.data.model.LocalizedText

object ArchiveDocumentsData {

    val documents = listOf(
        ArchiveDocument(
            id = "doc_1",
            docketCode = "Case 1:15-cv-07433-LAP",
            title = LocalizedText(
                de = "Entsiegelte Prozessakten: Giuffre v. Maxwell (2024)",
                en = "Unsealed Civil Filings: Giuffre v. Maxwell (2024)"
            ),
            subtitle = LocalizedText(
                de = "Gerichtlich angeordnete Freigabe von Zeugenprotokollen & Beilagen durch Richterin Loretta Preska",
                en = "Court-ordered release of deposition transcripts & exhibits by Judge Loretta Preska"
            ),
            category = DocumentCategory.COURT_FILINGS,
            jurisdiction = Jurisdiction.SDNY,
            verificationLabel = LocalizedText(
                de = "Gerichtsakte · SDNY Zivilkammer",
                en = "Court Record · SDNY Civil Division"
            ),
            releaseDate = LocalizedText("Januar 2024", "January 2024"),
            sourceOrigin = LocalizedText(
                de = "US-Bezirksgericht, Southern District of New York",
                en = "U.S. District Court, Southern District of New York"
            ),
            pageCountLabel = LocalizedText(
                de = "943+ Seiten in Teilbänden",
                en = "943+ pages across unsealed batches"
            ),
            summary = LocalizedText(
                de = "Im Januar 2024 entsiegelte das Bundesgericht in Manhattan auf Anordnung von Richterin Loretta Preska schrittweise hunderte Prozessbeilagen aus dem Zivilverfahren Giuffre v. Maxwell, darunter Vernehmungsprotokolle, E-Mails und Namensverzeichnisse.",
                en = "In January 2024, the federal court in Manhattan unsealed hundreds of litigation exhibits in Giuffre v. Maxwell under orders from Judge Loretta A. Preska, including deposition excerpts, emails, and witness lists."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Umfasst über 150 in den Akten erwähnte Personen – darunter Zeugen, Bedienstete, Ermittler und prominente Bekannte.",
                    en = "References over 150 named individuals across filings — including witnesses, staff, investigators, and public figures."
                ),
                LocalizedText(
                    de = "Die bloße Nennung in einem Protokoll bedeutet ausdrücklich keine Anschuldigung und keinen Schuldnachweis.",
                    en = "Being named in a court exhibit or transcript does not by itself indicate an accusation or wrongdoing."
                ),
                LocalizedText(
                    de = "Enthält zentrale Aussagen von Betroffenen sowie Befragungen von Ghislaine Maxwell und Privatpiloten.",
                    en = "Contains sworn statements from survivors alongside testimony from Ghislaine Maxwell and private pilots."
                )
            ),
            excerptQuote = LocalizedText(
                de = "Beschluss von Richterin Loretta A. Preska (18.12.2023): Anordnung zur Entsiegelung definierter Aktenbestandteile im Verfahren 15-cv-07433 nach vorheriger Benachrichtigung betroffener Nicht-Parteien.",
                en = "Order of Judge Loretta A. Preska (Dec 18, 2023): Directing the unsealing of specific docket entries in Case No. 15-cv-07433 following individual notice to non-parties."
            ),
            entityIds = listOf("ent_epstein", "ent_maxwell", "ent_giuffre", "ent_prince_andrew"),
            relatedDocumentIds = listOf("doc_3", "doc_2", "doc_criminal_trials", "doc_andrew_civil"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("Gesamtes Gerichts-Docket auf CourtListener", "Full Court Docket on CourtListener"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                ),
                ExternalLink(
                    title = LocalizedText("DocumentCloud-Suche: Entsiegelte PDFs", "DocumentCloud Search: Unsealed PDFs"),
                    publisher = "DocumentCloud",
                    url = "https://www.documentcloud.org/search?q=giuffre+maxwell+unsealed",
                    formatBadge = LocalizedText("SUCHINDEX", "SEARCH INDEX")
                )
            ),
            isHighlighted = true
        ),
        ArchiveDocument(
            id = "doc_criminal_trials",
            docketCode = "Indictment 19 Cr. 490 (RMB / LJL)",
            title = LocalizedText(
                de = "Bundesstrafverfahren: United States v. Epstein (2019)",
                en = "Federal Criminal Case: United States v. Epstein (2019)"
            ),
            subtitle = LocalizedText(
                de = "Formelle Anklageschrift der US-Bundesstaatsanwaltschaft Manhattan (SDNY)",
                en = "Formal federal indictment filed by the U.S. Attorney's Office (SDNY)"
            ),
            category = DocumentCategory.CRIMINAL_CASES,
            jurisdiction = Jurisdiction.SDNY,
            verificationLabel = LocalizedText(
                de = "Bundesanklage · Strafgericht",
                en = "Federal Indictment · Criminal Court"
            ),
            releaseDate = LocalizedText("08.07.2019", "July 8, 2019"),
            sourceOrigin = LocalizedText(
                de = "US-Bundesstaatsanwaltschaft, Southern District of New York",
                en = "U.S. Attorney's Office, Southern District of New York"
            ),
            pageCountLabel = LocalizedText(
                de = "14 Seiten Anklageschrift (+ Docket-Verlauf)",
                en = "14-page indictment (+ full docket history)"
            ),
            summary = LocalizedText(
                de = "Nach der Festnahme Jeffrey Epsteins am Flughafen Teterboro (New Jersey) am 6. Juli 2019 erhob die Bundesstaatsanwaltschaft in Manhattan Anklage wegen Verschwörung zum sexuellen Menschenhandel an Minderjährigen (Tatzeitraum 2002–2005).",
                en = "Following Jeffrey Epstein's arrest at Teterboro Airport (New Jersey) on July 6, 2019, federal prosecutors in Manhattan charged him with sex trafficking conspiracy and substantive sex trafficking of minors between 2002 and 2005."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Anklagepunkt 1: Verschwörung zum sexuellen Menschenhandel an Minderjährigen (18 U.S.C. § 371).",
                    en = "Count 1: Conspiracy to commit sex trafficking of minors (18 U.S.C. § 371)."
                ),
                LocalizedText(
                    de = "Anklagepunkt 2: Sexueller Menschenhandel an Minderjährigen (18 U.S.C. § 1591).",
                    en = "Count 2: Sex trafficking of minors (18 U.S.C. § 1591)."
                ),
                LocalizedText(
                    de = "Nach Epsteins Tod wurde das Strafverfahren am 29. August 2019 per Nolle Prosequi formal eingestellt; weitere Ermittlungen führten 2020 zur Anklage gegen Ghislaine Maxwell.",
                    en = "Following Epstein's death, the criminal case was formally dismissed via nolle prosequi on August 29, 2019; continuing investigations led to the 2020 indictment of Ghislaine Maxwell."
                )
            ),
            excerptQuote = LocalizedText(
                de = "United States v. Jeffrey Epstein (19 Cr. 490): Bundesanklage wegen Verschwörung zum sexuellen Menschenhandel sowie schwerem Menschenhandel in Manhattan und Palm Beach (2002–2005).",
                en = "United States v. Jeffrey Epstein (19 Cr. 490): Charging sex trafficking conspiracy and substantive sex trafficking offenses in Manhattan and Palm Beach (2002–2005)."
            ),
            entityIds = listOf("ent_epstein", "ent_maxwell"),
            relatedDocumentIds = listOf("doc_maxwell_criminal", "doc_1", "doc_4", "doc_fbi_vault"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("CourtListener Strafverfahren United States v. Epstein", "CourtListener Criminal Case: United States v. Epstein"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/6108179/united-states-v-epstein/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                ),
                ExternalLink(
                    title = LocalizedText("DOJ-Pressemitteilung zum Urteil gegen Ghislaine Maxwell", "DOJ Press Release on Ghislaine Maxwell Sentencing"),
                    publisher = "US DOJ",
                    url = "https://www.justice.gov/usao-sdny/pr/ghislaine-maxwell-sentenced-20-years-prison",
                    formatBadge = LocalizedText("BEHÖRDE", "AGENCY")
                )
            ),
            isHighlighted = true
        ),
        ArchiveDocument(
            id = "doc_maxwell_criminal",
            docketCode = "Case 1:20-cr-00330-AJN",
            title = LocalizedText(
                de = "Bundesstrafverfahren & Urteil: United States v. Maxwell",
                en = "Federal Trial & Conviction: United States v. Maxwell"
            ),
            subtitle = LocalizedText(
                de = "Jury-Schuldspruch (2021), 20 Jahre Haft (2022) und Berufungsbestätigung (2024)",
                en = "Jury conviction (2021), 20-year sentence (2022), and Second Circuit affirmation (2024)"
            ),
            category = DocumentCategory.CRIMINAL_CASES,
            jurisdiction = Jurisdiction.SDNY,
            verificationLabel = LocalizedText(
                de = "Rechtskräftiges Bundesurteil · SDNY / 2nd Circuit",
                en = "Federal Conviction · SDNY / 2nd Circuit"
            ),
            releaseDate = LocalizedText("2020 – September 2024", "2020 – September 2024"),
            sourceOrigin = LocalizedText(
                de = "US-Bezirksgericht SDNY & US-Berufungsgericht (2nd Circuit)",
                en = "U.S. District Court (SDNY) & U.S. Court of Appeals (2nd Circuit)"
            ),
            pageCountLabel = LocalizedText(
                de = "700+ Docket-Einträge & Verhandlungsprotokolle",
                en = "700+ docket entries & trial transcripts"
            ),
            summary = LocalizedText(
                de = "Nach ihrer Festnahme in New Hampshire im Juli 2020 stand Ghislaine Maxwell Ende 2021 in New York vor Gericht. Eine Bundesjury befand sie in fünf von sechs Anklagepunkten für schuldig; Richterin Alison Nathan verhängte im Juni 2022 eine Haftstrafe von 20 Jahren.",
                en = "Following her July 2020 arrest in New Hampshire, Ghislaine Maxwell stood trial in Manhattan in late 2021. A federal jury convicted her on five of six counts, and Judge Alison J. Nathan sentenced her to 20 years in federal prison in June 2022."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Schuldspruch vom 29.12.2021 u. a. wegen Sexhandels mit einer Minderjährigen sowie Beihilfe zum Transport Minderjähriger zu rechtswidrigen Zwecken.",
                    en = "Convicted on December 29, 2021 on counts including sex trafficking of a minor and transporting a minor with intent to engage in criminal sexual activity."
                ),
                LocalizedText(
                    de = "Verteidigung berief sich auf Epsteins Florida-NPA von 2007/2008 – sowohl SDNY als auch das Berufungsgericht wiesen diesen Einwand zurück.",
                    en = "Defense argued immunity under Epstein's 2007/2008 Florida NPA; both the district court and the Second Circuit rejected the claim."
                ),
                LocalizedText(
                    de = "Im September 2024 bestätigte das US-Berufungsgericht (2nd Circuit) die Verurteilung und das Strafmaß vollumfänglich.",
                    en = "In September 2024, the U.S. Court of Appeals for the Second Circuit fully affirmed the conviction and sentence."
                )
            ),
            excerptQuote = LocalizedText(
                de = "United States v. Ghislaine Maxwell (20 Cr. 330): Verurteilung zu 240 Monaten Bundeshaft, 5 Jahren Führungsaufsicht und 750.000 USD Geldstrafe (Juni 2022).",
                en = "United States v. Ghislaine Maxwell (20 Cr. 330): Sentenced to 240 months' imprisonment, five years' supervised release, and a $750,000 fine (June 2022)."
            ),
            entityIds = listOf("ent_maxwell", "ent_epstein", "ent_lolita_express"),
            relatedDocumentIds = listOf("doc_criminal_trials", "doc_1", "doc_5"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("CourtListener Strafakte United States v. Maxwell", "CourtListener Docket: United States v. Maxwell"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/17318376/united-states-v-maxwell/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                ),
                ExternalLink(
                    title = LocalizedText("US-Justizministerium: Pressemitteilung zum Strafmaß", "U.S. DOJ Press Release: 20-Year Sentence"),
                    publisher = "US DOJ",
                    url = "https://www.justice.gov/usao-sdny/pr/ghislaine-maxwell-sentenced-20-years-prison",
                    formatBadge = LocalizedText("BEHÖRDE", "AGENCY")
                )
            ),
            isHighlighted = true
        ),
        ArchiveDocument(
            id = "doc_iran_geo",
            docketCode = "USVI v. JPMorgan (1:22-cv-10904) & Deutsche Bank",
            title = LocalizedText(
                de = "Internationale Finanzströme, Bankenklagen & Nahost-Kontakte",
                en = "Cross-Border Banking Litigation & Middle East Contacts"
            ),
            subtitle = LocalizedText(
                de = "Zivilklagen der US Virgin Islands (USVI), Compliance-Prüfungen und internationale Vernetzung",
                en = "USVI Attorney General enforcement actions, AML compliance failures & international contacts"
            ),
            category = DocumentCategory.GEO_IRAN,
            jurisdiction = Jurisdiction.INTERNATIONAL,
            verificationLabel = LocalizedText(
                de = "Zivilklagen & Finanzakten · SDNY / USVI",
                en = "Civil Enforcement & Banking Filings · SDNY / USVI"
            ),
            releaseDate = LocalizedText("2022 – 2023", "2022 – 2023"),
            sourceOrigin = LocalizedText(
                de = "Generalstaatsanwaltschaft der US Virgin Islands & US-Bezirksgericht SDNY",
                en = "USVI Attorney General Litigation & U.S. District Court (SDNY)"
            ),
            pageCountLabel = LocalizedText(
                de = "Gerichtsklagen & Vergleichsvereinbarungen",
                en = "Civil complaints & settlement filings"
            ),
            summary = LocalizedText(
                de = "Die Klagen der US Virgin Islands gegen JPMorgan Chase und die Deutsche Bank legten jahrelange Warnsignale bei hohen Geldtransfers, Bargeldabhebungen und Offshore-Trusts offen. Ergänzende veröffentlichte Terminkalender beleuchten Epsteins Kontakte zu Akteuren im Nahen Osten.",
                en = "Civil actions brought by the U.S. Virgin Islands against JPMorgan Chase and Deutsche Bank detailed years of missed anti-money-laundering red flags, large wire transfers, and offshore trust structures, alongside released schedules documenting contacts in the Middle East."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "2023 zahlte JPMorgan Chase 290 Mio. USD in einem Sammelvergleich mit Betroffenen sowie 75 Mio. USD im Vergleich mit den US Virgin Islands; die Deutsche Bank einigte sich auf einen Vergleich über 75 Mio. USD (jeweils ohne Schuldeingeständnis).",
                    en = "In 2023, JPMorgan Chase agreed to a $290M class settlement with victims and $75M with the USVI; Deutsche Bank agreed to a $75M victim settlement (all without admission of liability)."
                ),
                LocalizedText(
                    de = "Gerichtsakten dokumentieren verspätet gemeldete Verdachtsanzeigen (SARs) zu Offshore-Gesellschaften auf den US Virgin Islands.",
                    en = "Court filings documented delayed Suspicious Activity Reports (SARs) involving offshore entities registered in the U.S. Virgin Islands."
                ),
                LocalizedText(
                    de = "Klare Quellenabgrenzung: Bankenvergleiche sind gerichtlich protokolliert; politische Kontakte im Nahen Osten stammen überwiegend aus veröffentlichter Korrespondenz.",
                    en = "Clear source distinction: banking settlements are formally court-filed, while Middle East political contacts are primarily documented in released correspondence and schedules."
                )
            ),
            excerptQuote = LocalizedText(
                de = "USVI v. JPMorgan Chase (1:22-cv-10904): Zivilrechtliches Durchsetzungsverfahren zu Compliance-Versäumnissen, Verdachtsmeldungen (SARs) und grenzüberschreitenden Zahlungsströmen.",
                en = "USVI v. JPMorgan Chase (1:22-cv-10904): Civil enforcement action detailing compliance failures, Suspicious Activity Reports (SARs), and cross-border wire monitoring."
            ),
            entityIds = listOf("ent_epstein", "ent_iran_contacts", "ent_little_st_james"),
            relatedDocumentIds = listOf("doc_victims_fund", "doc_1", "doc_2"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("CourtListener Suche: USVI v. JPMorgan Chase", "CourtListener Search: USVI v. JPMorgan Chase"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/?q=1%3A22-cv-10904",
                    formatBadge = LocalizedText("DOCKET-SUCHE", "DOCKET SEARCH")
                ),
                ExternalLink(
                    title = LocalizedText("DocumentCloud-Suche: Finanz- & Bankenakten", "DocumentCloud Search: USVI & Bank Filings"),
                    publisher = "DocumentCloud",
                    url = "https://www.documentcloud.org/search?q=epstein+jpmorgan",
                    formatBadge = LocalizedText("SUCHINDEX", "SEARCH INDEX")
                )
            ),
            isHighlighted = true
        ),
        ArchiveDocument(
            id = "doc_victims_fund",
            docketCode = "EVCP & USVI Estate Settlement (2020–2022)",
            title = LocalizedText(
                de = "Opferentschädigungsfonds (EVCP) & USVI-Nachlassvergleich",
                en = "Epstein Victims' Compensation Program & USVI Estate Settlement"
            ),
            subtitle = LocalizedText(
                de = "Unabhängiger Entschädigungsfonds und Vergleich des USVI-Generalstaatsanwalts mit dem Nachlass",
                en = "Independent estate compensation program and USVI Attorney General settlement"
            ),
            category = DocumentCategory.CIVIL_CLAIMS,
            jurisdiction = Jurisdiction.USVI,
            verificationLabel = LocalizedText(
                de = "Nachlass- & Vergleichsberichte · USVI",
                en = "Estate & Settlement Records · USVI"
            ),
            releaseDate = LocalizedText("2020 – November 2022", "2020 – November 2022"),
            sourceOrigin = LocalizedText(
                de = "Superior Court of the Virgin Islands / Unabhängige Fondsverwaltung",
                en = "Superior Court of the Virgin Islands / Independent Program Administrator"
            ),
            pageCountLabel = LocalizedText(
                de = "Abschlussberichte & USVI-Vergleichsvereinbarung",
                en = "Program final reports & USVI settlement agreement"
            ),
            summary = LocalizedText(
                de = "Nach Epsteins Tod wurde 2020 ein unabhängiges Entschädigungsprogramm (EVCP) eingerichtet, über das mehr als 121 Millionen US-Dollar an über 150 Anspruchsberechtigte ausgezahlt wurden. 2022 folgte ein weiterer Vergleich zwischen dem Nachlass und den US Virgin Islands über mehr als 105 Millionen US-Dollar.",
                en = "Established in 2020 following Epstein's death, the independent Epstein Victims' Compensation Program (EVCP) distributed over $121 million across more than 150 claims. In November 2022, the USVI Attorney General reached an additional $105M+ settlement with the estate."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Über 121 Mio. USD wurden über das unabhängige EVCP-Verfahren unter Leitung von Jordana Feldman ausgezahlt.",
                    en = "Over $121 million was distributed through the independent EVCP administered by Jordana Feldman."
                ),
                LocalizedText(
                    de = "Im November 2022 einigte sich der USVI-Generalstaatsanwalt mit dem Nachlass auf Zahlungen über 105 Mio. USD sowie die Veräußerung von Little St. James und Great St. James.",
                    en = "In November 2022, the USVI Attorney General settled with the estate for over $105M and proceeds from the sale of Little St. James and Great St. James."
                ),
                LocalizedText(
                    de = "Der Vergleich schuf finanzielle Mittel für lokale Opferhilfe- und Präventionsprogramme auf den US Virgin Islands.",
                    en = "Settlement terms directed funds toward local victim services and support initiatives in the U.S. Virgin Islands."
                )
            ),
            excerptQuote = LocalizedText(
                de = "EVCP-Abschlussbericht (2021) & USVI-Nachlassvergleich (Nov. 2022): Unabhängige Entschädigung von über 150 Betroffenen und Verwertung der Karibik-Liegenschaften.",
                en = "EVCP Final Report (2021) & USVI Estate Settlement (Nov 2022): Independent resolution of 150+ claims and liquidation of Virgin Islands properties."
            ),
            entityIds = listOf("ent_epstein", "ent_little_st_james"),
            relatedDocumentIds = listOf("doc_iran_geo", "doc_1"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("DocumentCloud-Suche: Nachlass & EVCP-Berichte", "DocumentCloud Search: Estate & EVCP Records"),
                    publisher = "DocumentCloud",
                    url = "https://www.documentcloud.org/search?q=epstein+victims+compensation+program",
                    formatBadge = LocalizedText("SUCHINDEX", "SEARCH INDEX")
                )
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_andrew_civil",
            docketCode = "Case 1:21-cv-06702-LAK",
            title = LocalizedText(
                de = "Zivilverfahren: Giuffre v. Prince Andrew (2021–2022)",
                en = "Civil Action: Giuffre v. Prince Andrew (2021–2022)"
            ),
            subtitle = LocalizedText(
                de = "Zivilklage nach dem New York Child Victims Act und außergerichtliche Einigung",
                en = "Civil lawsuit under New York's Child Victims Act and out-of-court settlement"
            ),
            category = DocumentCategory.CIVIL_CLAIMS,
            jurisdiction = Jurisdiction.SDNY,
            verificationLabel = LocalizedText(
                de = "Zivilakte · SDNY",
                en = "Civil Docket · SDNY"
            ),
            releaseDate = LocalizedText("August 2021 – März 2022", "August 2021 – March 2022"),
            sourceOrigin = LocalizedText(
                de = "US-Bezirksgericht, Southern District of New York",
                en = "U.S. District Court, Southern District of New York"
            ),
            pageCountLabel = LocalizedText(
                de = "Klageschrift, Gerichtsbeschlüsse & Einstellungsantrag",
                en = "Complaint, judicial orders & stipulation of dismissal"
            ),
            summary = LocalizedText(
                de = "Im August 2021 reichte Virginia Giuffre vor dem Bundesgericht in New York eine Zivilklage gegen Prinz Andrew (Duke of York) ein. Nachdem Richterin Lewis A. Kaplan einen Abweisungsantrag im Januar 2022 ablehnte, einigten sich die Parteien im Februar 2022 außergerichtlich.",
                en = "In August 2021, Virginia Giuffre filed a civil lawsuit against Prince Andrew (Duke of York) in Manhattan federal court. After Judge Lewis A. Kaplan denied a motion to dismiss in January 2022, the parties reached an out-of-court settlement in February 2022."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Richter Lewis A. Kaplan wies im Januar 2022 den Einwand zurück, ein früherer Vergleich aus 2009 schütze Drittbeklagte automatisch vor dieser Klage.",
                    en = "Judge Lewis A. Kaplan ruled in January 2022 that Epstein's 2009 civil settlement did not automatically bar the lawsuit against non-party defendants."
                ),
                LocalizedText(
                    de = "Am 15. Februar 2022 schlossen die Parteien einen Vergleich einschließlich einer Spende an eine Opferschutz-Organisation – ohne formelles Schuldeingeständnis.",
                    en = "On February 15, 2022, the parties announced a settlement including a charitable donation to a victims' rights organization, without any formal admission of liability."
                ),
                LocalizedText(
                    de = "Gegen Prinz Andrew wurde weder in den USA noch in Großbritannien eine Strafanklage erhoben.",
                    en = "No criminal charges have been filed against Prince Andrew in either the United States or the United Kingdom."
                )
            ),
            excerptQuote = LocalizedText(
                de = "Giuffre v. Prince Andrew (21-cv-06702): Einvernehmliche Beendigung des Zivilverfahrens am 8. März 2022 nach vorherigem Vergleich (15.02.2022).",
                en = "Giuffre v. Prince Andrew (21-cv-06702): Stipulation of discontinuance with prejudice entered March 8, 2022 following February 15 settlement."
            ),
            entityIds = listOf("ent_giuffre", "ent_prince_andrew"),
            relatedDocumentIds = listOf("doc_1", "doc_3"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("CourtListener Zivilakte Giuffre v. Prince Andrew", "CourtListener Docket: Giuffre v. Prince Andrew"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/60138700/giuffre-v-prince-andrew/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                )
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_2",
            docketCode = "Flight Logs N908JE (1995–2005)",
            title = LocalizedText(
                de = "Offizielle Piloten-Flugprotokolle der Privatjets",
                en = "Official Pilot Flight Logs (Private Aircraft)"
            ),
            subtitle = LocalizedText(
                de = "Handschriftliche Flugbücher (Boeing 727 & Gulfstream) zu Routen und Passagieren",
                en = "Handwritten pilot logbooks (Boeing 727 & Gulfstream) recording routes and passengers"
            ),
            category = DocumentCategory.FLIGHT_LOGS,
            jurisdiction = Jurisdiction.USVI,
            verificationLabel = LocalizedText(
                de = "Gerichtsbeilage · Flugregister",
                en = "Litigation Exhibit · FAA Registry"
            ),
            releaseDate = LocalizedText("Veröffentlicht 2015 / 2019", "Released 2015 / 2019"),
            sourceOrigin = LocalizedText(
                de = "Beilagen aus Zivilprozessen & FAA-Luftfahrzeugregister",
                en = "Civil litigation exhibits & FAA Aircraft Registry"
            ),
            pageCountLabel = LocalizedText(
                de = "73 Seiten Original-Scans",
                en = "73 pages of original scans"
            ),
            summary = LocalizedText(
                de = "Digitalisierte Original-Flugbücher der Piloten David Rodgers und Larry Visoski, die als Beilagen in Zivilklagen veröffentlicht wurden. Sie dokumentieren Abflug- und Zielflughäfen (u. a. Palm Beach, Teterboro, St. Thomas/USVI, Paris) sowie Passagiernamen.",
                en = "Digitized original logbooks kept by pilots David Rodgers and Larry Visoski and released as civil litigation exhibits, documenting departures, destinations (including Palm Beach, Teterboro, St. Thomas/USVI, and Paris), and passenger manifests."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Protokollierung hunderter Privatflüge zwischen Florida, New York, New Mexico, der Karibik und Europa.",
                    en = "Chronicles hundreds of private flights across Florida, New York, New Mexico, the Caribbean, and Europe."
                ),
                LocalizedText(
                    de = "Nennung von Besatzungsmitgliedern, Datum, Flugzeugkennung (N908JE / N120JE) und mitreisenden Passagieren.",
                    en = "Records crew, flight dates, aircraft tail numbers (N908JE / N120JE), and passenger names."
                ),
                LocalizedText(
                    de = "Wichtiger Hinweis: Ein Eintrag in der Passagierliste beweist ausschließlich einen Mitflug, keine Beteiligung an Straftaten.",
                    en = "Important context: Being listed as a passenger proves only presence on a flight, not knowledge of or participation in crimes."
                )
            ),
            excerptQuote = LocalizedText(
                de = "Piloten-Flugbücher (N908JE): Chronologische handschriftliche Verzeichnisse der Strecken zwischen Palm Beach (PBI), Teterboro (TEB) und St. Thomas (STT).",
                en = "Pilot Flight Logs (N908JE): Chronological handwritten manifests recording routes between Palm Beach (PBI), Teterboro (TEB), and St. Thomas (STT)."
            ),
            entityIds = listOf("ent_epstein", "ent_maxwell", "ent_lolita_express", "ent_little_st_james"),
            relatedDocumentIds = listOf("doc_1", "doc_3"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("Original-Flugprotokolle auf DocumentCloud ansehen", "View Original Flight Logs on DocumentCloud"),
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
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_3",
            docketCode = "Giuffre v. Maxwell · Depositions 2016",
            title = LocalizedText(
                de = "Eidesstattliche Zeugenaussagen (Depositions)",
                en = "Sworn Witness Depositions (2016)"
            ),
            subtitle = LocalizedText(
                de = "Entsiegelte Vernehmungsprotokolle aus dem Zivilverfahren in New York",
                en = "Unsealed sworn testimony transcripts from the New York civil litigation"
            ),
            category = DocumentCategory.DEPOSITIONS,
            jurisdiction = Jurisdiction.SDNY,
            verificationLabel = LocalizedText(
                de = "Gerichtsakte · Beeidete Aussage",
                en = "Court Record · Sworn Testimony"
            ),
            releaseDate = LocalizedText("Freigegeben 2019–2024", "Unsealed 2019–2024"),
            sourceOrigin = LocalizedText(
                de = "US-Bezirksgericht, Southern District of New York",
                en = "U.S. District Court, Southern District of New York"
            ),
            pageCountLabel = LocalizedText(
                de = "Mehrere Transkripte (100+ Seiten)",
                en = "Multiple transcripts (100+ pages)"
            ),
            summary = LocalizedText(
                de = "Beeidete Befragungen von Klägerin Virginia Giuffre, Ghislaine Maxwell sowie weiteren Zeugen im Rahmen des New Yorker Zivilprozesses. Diese Protokolle bildeten die juristische Grundlage für die späteren umfangreichen Aktenentsiegelungen.",
                en = "Sworn depositions of plaintiff Virginia Giuffre, defendant Ghislaine Maxwell, and multiple witnesses in the Manhattan civil case, forming the evidentiary core behind subsequent judicial unsealing orders."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Detaillierte Schilderungen zu Ereignissen in Florida, New York, London und auf den US Virgin Islands.",
                    en = "Detailed testimony concerning events in Florida, New York, London, and the U.S. Virgin Islands."
                ),
                LocalizedText(
                    de = "Gegenüberstellung von Aussagen unter Eid und rechtlichen Einwänden der jeweiligen Verteidigung.",
                    en = "Presents sworn questioning alongside counsel objections and responses under oath."
                ),
                LocalizedText(
                    de = "Enthält gezielte Schwärzungen zum Schutz der Privatsphäre unbeteiligter Personen.",
                    en = "Includes targeted redactions to protect the privacy of non-party individuals."
                )
            ),
            excerptQuote = LocalizedText(
                de = "Vernehmungsauszüge (Giuffre v. Maxwell, 15-cv-07433): Unter Strafandrohung beeidete Aussagen, die später auf richterliche Anordnung entsiegelt wurden.",
                en = "Deposition Excerpts (Giuffre v. Maxwell, 15-cv-07433): Sworn testimony taken under penalty of perjury and later unsealed by court order."
            ),
            entityIds = listOf("ent_giuffre", "ent_epstein", "ent_maxwell", "ent_prince_andrew"),
            relatedDocumentIds = listOf("doc_1", "doc_5", "doc_andrew_civil"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("CourtListener Akte Giuffre v. Maxwell", "CourtListener Docket: Giuffre v. Maxwell"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                )
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_fbi_vault",
            docketCode = "FBI FOIA Vault · Jeffrey Epstein",
            title = LocalizedText(
                de = "Offizielles FBI-FOIA-Archiv (Parts 01–22+)",
                en = "Official FBI FOIA Vault (Parts 01–22+)"
            ),
            subtitle = LocalizedText(
                de = "Mehrteilige Bundesakten-Freigabe des FBI aus Florida- und New-York-Ermittlungen",
                en = "Multi-part FBI Freedom of Information Act releases covering Florida and New York probes"
            ),
            category = DocumentCategory.FBI_VAULT,
            jurisdiction = Jurisdiction.SDNY,
            verificationLabel = LocalizedText(
                de = "Behördenakte · FBI FOIA",
                en = "Agency Release · FBI FOIA"
            ),
            releaseDate = LocalizedText("Freigegeben 2011–2022", "Released 2011–2022"),
            sourceOrigin = LocalizedText(
                de = "Federal Bureau of Investigation (FBI Vault)",
                en = "Federal Bureau of Investigation (FBI Vault)"
            ),
            pageCountLabel = LocalizedText(
                de = "22+ PDF-Teile (Tausende Seiten)",
                en = "22+ PDF parts (thousands of pages)"
            ),
            summary = LocalizedText(
                de = "Die offizielle öffentliche Sammlung des FBI im Rahmen des Freedom of Information Act (FOIA). Enthält geschwärzte Ermittlungsberichte (FD-302), Durchsuchungsprotokolle und Korrespondenz zwischen Bundesbehörden.",
                en = "The FBI's official public collection under the Freedom of Information Act (FOIA), containing redacted FD-302 investigative memos, search documentation, and interagency correspondence."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Dokumentiert frühe Ermittlungsschritte und die Zusammenarbeit zwischen Palm Beach Police und FBI.",
                    en = "Documents early investigative steps and coordination between Palm Beach Police and the FBI."
                ),
                LocalizedText(
                    de = "Enthält standardmäßige FOIA-Schwärzungen nach (b)(6) und (b)(7)(C) zum Schutz von Betroffenen und Zeugen.",
                    en = "Contains standard FOIA privacy exemptions ((b)(6), (b)(7)(C)) to protect victims and third parties."
                ),
                LocalizedText(
                    de = "Direkt über das offizielle Regierungsportal vault.fbi.gov abrufbar.",
                    en = "Directly accessible through the official government portal at vault.fbi.gov."
                )
            ),
            excerptQuote = LocalizedText(
                de = "FBI-Akten „The Vault — Jeffrey Epstein“ (Teile 01 bis 22+): Veröffentlicht auf Grundlage des Freedom of Information Act mit gesetzlichen Datenschutzschwärzungen.",
                en = "FBI Records: The Vault — Jeffrey Epstein (Parts 01 through 22+). Released pursuant to the Freedom of Information Act with privacy exemptions."
            ),
            entityIds = listOf("ent_epstein", "ent_maxwell", "ent_little_st_james"),
            relatedDocumentIds = listOf("doc_criminal_trials", "doc_4", "doc_5"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("Offizielles FBI-Vault-Portal (Teil 01–22+)", "Official FBI Vault Portal (Parts 01–22+)"),
                    publisher = "FBI.gov",
                    url = "https://vault.fbi.gov/jeffrey-epstein",
                    formatBadge = LocalizedText("FOIA-ARCHIV", "FOIA ARCHIVE")
                ),
                ExternalLink(
                    title = LocalizedText("DocumentCloud-Suche: FBI-Vault-Dateien", "DocumentCloud Search: FBI Vault Files"),
                    publisher = "DocumentCloud",
                    url = "https://www.documentcloud.org/search?q=fbi+epstein+vault",
                    formatBadge = LocalizedText("SUCHINDEX", "SEARCH INDEX")
                )
            ),
            isHighlighted = true
        ),
        ArchiveDocument(
            id = "doc_4",
            docketCode = "DOJ OIG Report 23-085 (Juni 2023)",
            title = LocalizedText(
                de = "US-Justizministerium: OIG-Bericht zum MCC New York",
                en = "US DOJ OIG Report: MCC New York Custody & Death"
            ),
            subtitle = LocalizedText(
                de = "Offizieller Prüfbericht zu Haftumständen und Sicherheitsversäumnissen im August 2019",
                en = "Inspector General investigation into Bureau of Prisons custody and August 2019 failures"
            ),
            category = DocumentCategory.FBI_DOJ,
            jurisdiction = Jurisdiction.SDNY,
            verificationLabel = LocalizedText(
                de = "Behördenbericht · US DOJ OIG",
                en = "Government Report · US DOJ OIG"
            ),
            releaseDate = LocalizedText("27.06.2023", "June 27, 2023"),
            sourceOrigin = LocalizedText(
                de = "Office of the Inspector General, US-Justizministerium",
                en = "Office of the Inspector General, U.S. Department of Justice"
            ),
            pageCountLabel = LocalizedText(
                de = "128 Seiten Prüfbericht",
                en = "128-page official report"
            ),
            summary = LocalizedText(
                de = "Der offizielle Abschlussbericht des Generalinspekteurs (OIG) des US-Justizministeriums über die Abläufe im Metropolitan Correctional Center (MCC) rund um Jeffrey Epsteins Tod am 10. August 2019.",
                en = "The U.S. Department of Justice Inspector General's comprehensive review of operations and failures at the Metropolitan Correctional Center (MCC New York) surrounding Jeffrey Epstein's death on August 10, 2019."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Dokumentiert gravierende Pflichtverletzungen, unterlassene Kontrollgänge und gefälschte Wachprotokolle durch Vollzugsbeamte.",
                    en = "Documents severe staff misconduct, missed overnight cell checks, and falsified count records."
                ),
                LocalizedText(
                    de = "Stellt erhebliche technische Ausfälle beim digitalen Videoüberwachungssystem der Haftanstalt fest.",
                    en = "Identifies major technical malfunctions across the facility's digital surveillance camera system."
                ),
                LocalizedText(
                    de = "Bestätigt das Ergebnis von FBI und Gerichtsmedizin: keine Hinweise auf Fremdeinwirkung in der Einzelzelle.",
                    en = "Reaffirms FBI and medical examiner findings of no evidence of foul play or third-party involvement."
                )
            ),
            excerptQuote = LocalizedText(
                de = "DOJ OIG Prüfbericht (Juni 2023): Feststellung zahlreicher schwerwiegender Dienstpflicht- und Führungsverstöße durch Personal des Bureau of Prisons im MCC New York.",
                en = "DOJ OIG Review (June 2023): Identifying numerous serious job performance and management failures by Bureau of Prisons personnel at MCC New York."
            ),
            entityIds = listOf("ent_epstein"),
            relatedDocumentIds = listOf("doc_criminal_trials", "doc_fbi_vault"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("Offizieller DOJ-OIG-Bericht (Justice.gov)", "Official DOJ OIG Report (Justice.gov)"),
                    publisher = "US DOJ",
                    url = "https://www.justice.gov/oig/reports/investigation-federal-bureau-of-prisons-handling-and-death-jeffrey-epstein",
                    formatBadge = LocalizedText("BEHÖRDE", "AGENCY")
                )
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_5",
            docketCode = "Palm Beach Police & NPA (2006–2008)",
            title = LocalizedText(
                de = "Palm Beach Polizeiakten & Non-Prosecution Agreement",
                en = "Palm Beach Police Records & 2008 Non-Prosecution Agreement"
            ),
            subtitle = LocalizedText(
                de = "Frühe Ermittlungen in Florida und das umstrittene Bundesabkommen von 2008",
                en = "Early Florida investigation and the controversial 2008 federal plea deal"
            ),
            category = DocumentCategory.FINANCE_CONTACTS,
            jurisdiction = Jurisdiction.FLORIDA,
            verificationLabel = LocalizedText(
                de = "Polizei- & Justizakten · Florida",
                en = "Police & State Court Records · Florida"
            ),
            releaseDate = LocalizedText("Freigegeben 2018–2019", "Released 2018–2019"),
            sourceOrigin = LocalizedText(
                de = "Palm Beach Police Department / Recherche-Archiv Miami Herald",
                en = "Palm Beach Police Department / Miami Herald Archive"
            ),
            pageCountLabel = LocalizedText(
                de = "450+ Seiten Polizeiakten",
                en = "450+ pages of police records"
            ),
            summary = LocalizedText(
                de = "Die ursprünglichen polizeilichen Ermittlungen in Palm Beach (2005–2006) sowie die Unterlagen rund um das Non-Prosecution Agreement (NPA) von 2007/2008, das ein Bundesverfahren in Florida ohne vorherige Unterrichtung der Opfer beendete.",
                en = "The original Palm Beach police investigation (2005–2006) and records surrounding the 2007/2008 Non-Prosecution Agreement (NPA), which resolved potential federal charges in Florida without notifying victims."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Umfassende Beweisaufnahme durch die Polizei von Palm Beach mit Dutzenden Zeugenvernehmungen.",
                    en = "Extensive evidentiary investigation by Palm Beach Police including dozens of witness interviews."
                ),
                LocalizedText(
                    de = "Dokumentation des umstrittenen NPA unter US-Staatsanwalt Alexander Acosta sowie eines 18-monatigen Landesgefängnis-Urteils mit Freigang.",
                    en = "Documents the controversial NPA approved under U.S. Attorney Alexander Acosta alongside an 18-month state jail term with work release."
                ),
                LocalizedText(
                    de = "Spätere gerichtliche Feststellung, dass Betroffene entgegen dem Crime Victims' Rights Act (CVRA) nicht informiert wurden.",
                    en = "Subsequent federal judicial finding that victims were not notified as required under the Crime Victims' Rights Act (CVRA)."
                )
            ),
            excerptQuote = LocalizedText(
                de = "Ermittlungen in Florida & Palm Beach (2006–2008): Polizeiliche Hinreichend-Verdacht-Protokolle und das nachfolgende Non-Prosecution Agreement auf Bundesebene.",
                en = "Florida State & Palm Beach Investigation (2006–2008): Police probable cause affidavits and the subsequent federal Non-Prosecution Agreement."
            ),
            entityIds = listOf("ent_epstein", "ent_maxwell", "ent_little_st_james"),
            relatedDocumentIds = listOf("doc_cvra_florida", "doc_1", "doc_fbi_vault"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("Recherche-Dossier des Miami Herald", "Miami Herald Investigative Series"),
                    publisher = "Miami Herald",
                    url = "https://www.miamiherald.com/news/state/florida/apn/article220061955.html",
                    formatBadge = LocalizedText("RECHERCHE", "INVESTIGATION")
                )
            ),
            isHighlighted = false
        ),
        ArchiveDocument(
            id = "doc_cvra_florida",
            docketCode = "Case 9:08-cv-80736-KAM (S.D. Fla.)",
            title = LocalizedText(
                de = "Opferrechte-Verfahren: Doe v. United States (CVRA)",
                en = "Crime Victims' Rights Act Action: Doe v. United States"
            ),
            subtitle = LocalizedText(
                de = "Mehrjähriges Bundesverfahren zur Rechtmäßigkeit des geheimen Florida-NPA",
                en = "Multi-year federal litigation challenging the secret 2008 Florida NPA"
            ),
            category = DocumentCategory.FINANCE_CONTACTS,
            jurisdiction = Jurisdiction.FLORIDA,
            verificationLabel = LocalizedText(
                de = "Bundesgerichtsakte · S.D. Florida",
                en = "Federal Docket · S.D. Florida"
            ),
            releaseDate = LocalizedText("2008 – 2021", "2008 – 2021"),
            sourceOrigin = LocalizedText(
                de = "US-Bezirksgericht Southern District of Florida / 11th Circuit",
                en = "U.S. District Court (S.D. Fla.) / 11th Circuit Court of Appeals"
            ),
            pageCountLabel = LocalizedText(
                de = "500+ Docket-Einträge & Gerichtsbeschlüsse",
                en = "500+ docket entries & appellate opinions"
            ),
            summary = LocalizedText(
                de = "Seit 2008 klagten Betroffene (als „Jane Doe 1 & 2“) gegen die US-Regierung, weil Staatsanwälte das Non-Prosecution Agreement im Geheimen abgeschlossen hatten. 2019 urteilte Bezirksrichter Kenneth Marra, dass dadurch gegen den Crime Victims' Rights Act (CVRA) verstoßen wurde.",
                en = "Beginning in 2008, victims (proceeding as Jane Doe 1 & 2) sued the federal government over the secret negotiation of the Florida NPA. In February 2019, Judge Kenneth Marra ruled prosecutors violated the Crime Victims' Rights Act (CVRA)."
            ),
            keyFindings = listOf(
                LocalizedText(
                    de = "Februar 2019: Bundesrichter Kenneth Marra stellt fest, dass Bundesstaatsanwälte die Pflicht zur Benachrichtigung der Opfer verletzt haben.",
                    en = "February 2019: Judge Kenneth Marra held that federal prosecutors violated statutory duties to confer with victims."
                ),
                LocalizedText(
                    de = "Nach Epsteins Tod lehnte das US-Berufungsgericht (11th Circuit) eine nachträgliche Aufhebung des NPA ab, da keine formelle Anklage im Verfahren vorlag.",
                    en = "After Epstein's death, the 11th Circuit declined to rescind the NPA, reasoning the CVRA did not create a standalone pre-charge remedy."
                ),
                LocalizedText(
                    de = "Führte 2020 zusätzlich zu einem internen Prüfbericht des DOJ Office of Professional Responsibility (OPR).",
                    en = "Prompted the 2020 DOJ Office of Professional Responsibility (OPR) review into prosecutorial handling."
                )
            ),
            excerptQuote = LocalizedText(
                de = "Doe v. United States (08-cv-80736): Gerichtsbeschluss vom 21.02.2019 zur Verletzung von Benachrichtigungspflichten nach dem Crime Victims' Rights Act.",
                en = "Doe v. United States (08-cv-80736): Opinion and Order (Feb 21, 2019) finding a violation of the Crime Victims' Rights Act notification provisions."
            ),
            entityIds = listOf("ent_epstein"),
            relatedDocumentIds = listOf("doc_5", "doc_criminal_trials"),
            primaryLinks = listOf(
                ExternalLink(
                    title = LocalizedText("CourtListener Akte Doe v. United States", "CourtListener Docket: Doe v. United States"),
                    publisher = "CourtListener",
                    url = "https://www.courtlistener.com/docket/4215928/jane-doe-1-v-united-states/",
                    formatBadge = LocalizedText("DOCKET", "DOCKET")
                )
            ),
            isHighlighted = false
        )
    )
}
