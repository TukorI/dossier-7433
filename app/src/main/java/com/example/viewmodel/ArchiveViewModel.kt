package com.example.viewmodel

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BookmarkPreferences
import com.example.data.model.AppLanguage
import com.example.data.model.ArchiveDocument
import com.example.data.model.ArchiveEntity
import com.example.data.model.DocumentCategory
import com.example.data.model.EntityKind
import com.example.data.model.Jurisdiction
import com.example.data.repository.ArchiveRepository
import com.example.ui.strings.AppStrings
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface DetailDestination {
    data class Document(val document: ArchiveDocument) : DetailDestination
    data class Entity(val entity: ArchiveEntity) : DetailDestination
}

enum class EntityFilterGroup {
    ALL, PEOPLE, PLACES_FLEET, NETWORKS
}

class ArchiveViewModel(application: Application) : AndroidViewModel(application) {

    private val bookmarkPreferences = BookmarkPreferences(application.applicationContext)

    val bookmarkedDocIds: StateFlow<Set<String>> = bookmarkPreferences.bookmarkedDocIds
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = BookmarkPreferences.DEFAULT_BOOKMARKS
        )

    val appLanguage: StateFlow<AppLanguage> = bookmarkPreferences.appLanguage
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = AppLanguage.SYSTEM
        )

    val noticeDismissed: StateFlow<Boolean> = bookmarkPreferences.noticeDismissed
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    var showLanguageDialog by mutableStateOf(false)
        private set

    var showInfoSheet by mutableStateOf(false)
        private set

    var showFilterSheet by mutableStateOf(false)
        private set

    var selectedCategory by mutableStateOf(DocumentCategory.ALL)
        private set

    var selectedJurisdiction by mutableStateOf(Jurisdiction.ALL)
        private set

    var selectedEntityGroup by mutableStateOf(EntityFilterGroup.ALL)
        private set

    var showBookmarkedOnly by mutableStateOf(false)
        private set

    var searchQueryState by mutableStateOf("")
        private set

    val searchQuery: String
        get() = searchQueryState

    var selectedTabState by mutableStateOf(0)
        private set

    val selectedTab: Int
        get() = selectedTabState

    private val detailBackStack = mutableStateListOf<DetailDestination>()

    val currentDetail: DetailDestination?
        get() = detailBackStack.lastOrNull()

    val categories = DocumentCategory.entries.toList()
    val jurisdictions = Jurisdiction.entries.toList()

    val totalDocumentsCount = ArchiveRepository.documents.size
    val totalEntitiesCount = ArchiveRepository.entities.size
    val totalTimelineCount = ArchiveRepository.timelineEvents.size
    val totalPortalsCount = ArchiveRepository.sourcePortals.size

    fun filteredDocuments(bookmarks: Set<String>): List<ArchiveDocument> {
        val query = searchQueryState.trim().lowercase()
        return ArchiveRepository.documents.filter { doc ->
            val matchesCategory = selectedCategory == DocumentCategory.ALL || doc.category == selectedCategory
            val matchesJurisdiction = selectedJurisdiction == Jurisdiction.ALL || doc.jurisdiction == selectedJurisdiction
            val matchesBookmark = !showBookmarkedOnly || bookmarks.contains(doc.id)
            val matchesQuery = query.isEmpty() ||
                doc.docketCode.lowercase().contains(query) ||
                doc.title.de.lowercase().contains(query) ||
                doc.title.en.lowercase().contains(query) ||
                doc.subtitle.de.lowercase().contains(query) ||
                doc.subtitle.en.lowercase().contains(query) ||
                doc.summary.de.lowercase().contains(query) ||
                doc.summary.en.lowercase().contains(query) ||
                doc.keyFindings.any { it.de.lowercase().contains(query) || it.en.lowercase().contains(query) }
            matchesCategory && matchesJurisdiction && matchesBookmark && matchesQuery
        }
    }

    val entities: List<ArchiveEntity>
        get() {
            val query = searchQueryState.trim().lowercase()
            return ArchiveRepository.entities.filter { ent ->
                val matchesGroup = when (selectedEntityGroup) {
                    EntityFilterGroup.ALL -> true
                    EntityFilterGroup.PEOPLE -> ent.kind == EntityKind.PERSON
                    EntityFilterGroup.PLACES_FLEET -> ent.kind == EntityKind.LOCATION || ent.kind == EntityKind.AIRCRAFT_ORG
                    EntityFilterGroup.NETWORKS -> ent.kind == EntityKind.GEO_ACTOR
                }
                val matchesQuery = query.isEmpty() ||
                    ent.name.de.lowercase().contains(query) ||
                    ent.name.en.lowercase().contains(query) ||
                    ent.roleSummary.de.lowercase().contains(query) ||
                    ent.roleSummary.en.lowercase().contains(query) ||
                    ent.contextDescription.de.lowercase().contains(query) ||
                    ent.contextDescription.en.lowercase().contains(query) ||
                    ent.keyAliasesOrCodes.any { it.de.lowercase().contains(query) || it.en.lowercase().contains(query) }
                matchesGroup && matchesQuery
            }
        }

    val timelineEvents = ArchiveRepository.timelineEvents
    val sourcePortals = ArchiveRepository.sourcePortals
    val glossaryTerms = ArchiveRepository.glossaryTerms

    fun setCategory(category: DocumentCategory) {
        selectedCategory = category
    }

    fun setJurisdiction(jurisdiction: Jurisdiction) {
        selectedJurisdiction = jurisdiction
    }

    fun setEntityGroup(group: EntityFilterGroup) {
        selectedEntityGroup = group
    }

    fun resetFilters() {
        selectedCategory = DocumentCategory.ALL
        selectedJurisdiction = Jurisdiction.ALL
        showBookmarkedOnly = false
        searchQueryState = ""
    }

    fun toggleBookmarkedOnlyFilter() {
        showBookmarkedOnly = !showBookmarkedOnly
    }

    fun setSearchQuery(query: String) {
        searchQueryState = query
    }

    fun setSelectedTab(tab: Int) {
        selectedTabState = tab
    }

    fun openLanguageDialog() {
        showLanguageDialog = true
    }

    fun dismissLanguageDialog() {
        showLanguageDialog = false
    }

    fun openInfoSheet() {
        showInfoSheet = true
    }

    fun dismissInfoSheet() {
        showInfoSheet = false
    }

    fun openFilterSheet() {
        showFilterSheet = true
    }

    fun dismissFilterSheet() {
        showFilterSheet = false
    }

    fun dismissCompactNotice() {
        viewModelScope.launch {
            bookmarkPreferences.setNoticeDismissed(true)
        }
    }

    fun setAppLanguage(language: AppLanguage) {
        viewModelScope.launch {
            bookmarkPreferences.setAppLanguage(language)
        }
        showLanguageDialog = false
    }

    fun toggleBookmark(docId: String) {
        viewModelScope.launch {
            bookmarkPreferences.toggleBookmark(docId)
        }
    }

    fun openDocumentDetail(doc: ArchiveDocument) {
        detailBackStack.add(DetailDestination.Document(doc))
    }

    fun openEntityDetail(ent: ArchiveEntity) {
        detailBackStack.add(DetailDestination.Entity(ent))
    }

    fun navigateBackDetail() {
        if (detailBackStack.isNotEmpty()) {
            detailBackStack.removeAt(detailBackStack.lastIndex)
        }
    }

    fun getEntityById(entityId: String): ArchiveEntity? =
        ArchiveRepository.entities.firstOrNull { it.id == entityId }

    fun getDocumentById(docId: String): ArchiveDocument? =
        ArchiveRepository.documents.firstOrNull { it.id == docId }

    fun getDocumentsForEntity(entityId: String): List<ArchiveDocument> =
        ArchiveRepository.documents.filter { it.entityIds.contains(entityId) }

    fun openExternalUrl(context: Context, urlString: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(urlString))
            context.startActivity(intent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun shareLink(context: Context, title: String, urlString: String, isGerman: Boolean) {
        val strings = AppStrings.forLanguage(isGerman)
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TEXT, "$title\n$urlString\n${strings.sharedFromTag}")
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, strings.shareChooserTitle)
        try {
            context.startActivity(shareIntent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
