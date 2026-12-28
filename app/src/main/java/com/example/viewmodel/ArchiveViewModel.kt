package com.example.viewmodel

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.data.model.DocumentCategory
import com.example.data.model.ArchiveDocument
import com.example.data.model.ArchiveEntity
import com.example.data.repository.ArchiveRepository

class ArchiveViewModel : ViewModel() {

    var selectedCategory by mutableStateOf(DocumentCategory.ALL)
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

    val categories = DocumentCategory.values().toList()

    val documents: List<ArchiveDocument>
        get() {
            return ArchiveRepository.documents.filter { doc ->
                val matchesCategory = selectedCategory == DocumentCategory.ALL || doc.category == selectedCategory
                val query = searchQuery.trim().lowercase()
                val matchesQuery = query.isEmpty() ||
                        doc.title.lowercase().contains(query) ||
                        doc.subtitle.lowercase().contains(query) ||
                        doc.docketCode.lowercase().contains(query) ||
                        doc.summary.lowercase().contains(query) ||
                        doc.keyFindings.any { it.lowercase().contains(query) }
                matchesCategory && matchesQuery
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
            putExtra(Intent.EXTRA_TEXT, "$title\n$urlString\n(Geteilt aus Epstein Akten Archiv)")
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
