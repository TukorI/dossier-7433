package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "dossier7433_bookmarks")

class BookmarkPreferences(private val context: Context) {

    companion object {
        private val BOOKMARKED_IDS_KEY = stringSetPreferencesKey("bookmarked_doc_ids")
        private val APP_LANGUAGE_KEY = stringPreferencesKey("app_language")
        private val NOTICE_DISMISSED_KEY = booleanPreferencesKey("notice_dismissed")
        val DEFAULT_BOOKMARKS = setOf("doc_1", "doc_criminal_trials", "doc_maxwell_criminal")
    }

    val bookmarkedDocIds: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[BOOKMARKED_IDS_KEY] ?: DEFAULT_BOOKMARKS
    }

    val appLanguage: Flow<AppLanguage> = context.dataStore.data.map { prefs ->
        AppLanguage.fromCode(prefs[APP_LANGUAGE_KEY])
    }

    val noticeDismissed: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[NOTICE_DISMISSED_KEY] ?: false
    }

    suspend fun toggleBookmark(docId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[BOOKMARKED_IDS_KEY] ?: DEFAULT_BOOKMARKS
            val updated = if (current.contains(docId)) {
                current - docId
            } else {
                current + docId
            }
            prefs[BOOKMARKED_IDS_KEY] = updated
        }
    }

    suspend fun setAppLanguage(language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[APP_LANGUAGE_KEY] = language.code
        }
    }

    suspend fun setNoticeDismissed(dismissed: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[NOTICE_DISMISSED_KEY] = dismissed
        }
    }
}
