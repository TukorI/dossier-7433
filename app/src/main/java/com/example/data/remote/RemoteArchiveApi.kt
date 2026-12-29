package com.example.data.remote

import com.example.data.model.ArchiveDocument
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET

interface RemoteArchiveApi {
    @GET("documents.json")
    suspend fun fetchRemoteDocuments(): List<ArchiveDocument>

    companion object {
        private const val DEFAULT_BASE_URL = "https://raw.githubusercontent.com/"

        fun create(baseUrl: String = DEFAULT_BASE_URL): RemoteArchiveApi {
            return Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(MoshiConverterFactory.create())
                .build()
                .create(RemoteArchiveApi::class.java)
        }
    }
}
