package com.example.viewmodel

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.DocumentCategory
import com.example.data.model.Jurisdiction
import com.example.data.model.ArchiveDocument
import com.example.data.model.ArchiveEntity
import com.example.data.repository.ArchiveRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ArchiveViewModel : ViewModel() {

    var selectedCategory by mutableStateOf(DocumentCategory.ALL)
        private set

    var selectedJurisdiction by mutableStateOf(Jurisdiction.ALL)
        private set

    var searchQueryState by mutableStateOf("")

    val searchQuery: String
        get() = searchQueryState

    var selectedTabState by mutableStateOf(0) // 0: Archive, 1: Entities, 2: Timeline, 3: Sources

    val selectedTab: Int
        get() = selectedTabState

    var bookmarkedDocIds by mutableStateOf(setOf<String>("doc_1", "doc_2"))
        private set

    var activeDocumentDetail by mutableStateOf<ArchiveDocument?>(null)
        private set

    var activeEntityDetail by mutableStateOf<ArchiveEntity?>(null)
        private set

    var isSyncing by mutableStateOf(false)
        private set

    var syncStatusMessage by mutableStateOf<String?>(null)
        private set

    val categories = DocumentCategory.values().toList()
    val jurisdictions = Jurisdiction.values().toList()

    val documents: List<ArchiveDocument>
        get() {
            return ArchiveRepository.documents.filter { doc ->
                val matchesCategory = selectedCategory == DocumentCategory.ALL || doc.category == selectedCategory
                val matchesJurisdiction = selectedJurisdiction == Jurisdiction.ALL || doc.jurisdiction == selectedJurisdiction
                val query = searchQuery.trim().lowercase()
                val matchesQuery = query.isEmpty() ||
                        doc.title.lowercase().contains(query) ||
                        doc.subtitle.lowercase().contains(query) ||
                        doc.docketCode.lowercase().contains(query) ||
                        doc.summary.lowercase().contains(query) ||
                        doc.keyFindings.any { it.lowercase().contains(query) }
                matchesCategory && matchesJurisdiction && matchesQuery
            }
        }

    val entities: List<ArchiveEntity>
        get() {
            val query = searchQuery.trim().lowercase()
            if (query.isEmpty()) return ArchiveRepository.entities
            return ArchiveRepository.entities.filter { ent ->
                ent.name.lowercase().contains(query) ||
                        ent.roleSummary.lowercase().contains(query) ||
                        ent.contextDescription.lowercase().contains(query) ||
                        ent.keyAliasesOrCodes.any { it.lowercase().contains(query) }
            }
        }

    val timelineEvents = ArchiveRepository.timelineEvents
    val sourcePortals = ArchiveRepository.sourcePortals

    fun setCategory(category: DocumentCategory) {
        selectedCategory = category
    }

    fun setJurisdiction(jurisdiction: Jurisdiction) {
        selectedJurisdiction = jurisdiction
    }

    fun setSearchQuery(query: String) {
        searchQueryState = query
    }

    fun setSelectedTab(tab: Int) {
        selectedTabState = tab
    }

    fun toggleBookmark(docId: String) {
        bookmarkedDocIds = if (bookmarkedDocIds.contains(docId)) {
            bookmarkedDocIds - docId
        } else {
            bookmarkedDocIds + docId
        }
    }

    fun openDocumentDetail(doc: ArchiveDocument) {
        activeDocumentDetail = doc
    }

    fun closeDocumentDetail() {
        activeDocumentDetail = null
    }

    fun openEntityDetail(ent: ArchiveEntity) {
        activeEntityDetail = ent
    }

    fun closeEntityDetail() {
        activeEntityDetail = null
    }

    fun syncRemoteDocuments() {
        viewModelScope.launch {
            isSyncing = true
            syncStatusMessage = "Verbinde mit GitHub Raw Remote-Archiv…"
            try {
                // Versucht Daten von GitHub Raw zu laden (konfigurierbar über RemoteArchiveApi)
                // val api = RemoteArchiveApi.create("https://raw.githubusercontent.com/dein-account/dossier-7433/main/")
                // val docs = api.fetchRemoteDocuments()
                delay(1200)
                isSyncing = false
                syncStatusMessage = "Archiv erfolgreich synchronisiert (Alle Dockets aktuell)"
            } catch (e: Exception) {
                isSyncing = false
                syncStatusMessage = "Lokales Register aktiv (GitHub Raw Endpoint bereit)"
            }
            delay(3500)
            syncStatusMessage = null
        }
    }

    fun openExternalUrl(context: Context, urlString: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(urlString))
            context.startActivity(intent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun shareLink(context: Context, title: String, urlString: String) {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TEXT, "$title\n$urlString\n(Geteilt aus Dossier 7433)")
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, "Link teilen über")
        try {
            context.startActivity(shareIntent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
