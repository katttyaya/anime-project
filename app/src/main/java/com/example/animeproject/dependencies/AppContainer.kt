package com.example.animeproject.dependencies

import android.content.Context
import com.example.animeproject.core.data.local.SettingsDataStore
import com.example.animeproject.core.data.local.database.AnimeDao
import com.example.animeproject.core.data.local.database.AppDatabase
import com.example.animeproject.core.data.network.RetrofitClient
import com.example.animeproject.core.data.repository.AnimeRepositoryImpl
import com.example.animeproject.core.domain.repository.AnimeRepository
import com.example.animeproject.core.domain.usecase.GetAnimeListUseCase
import com.example.animeproject.core.data.repository.ProfileRepositoryImpl
import com.example.animeproject.core.domain.repository.ProfileRepository

interface AppContainer {
    val settingsDataStore: SettingsDataStore
    val filterCache: FilterCache
    val animeDao: AnimeDao
    val animeRepository: AnimeRepository
    val getAnimeListUseCase: GetAnimeListUseCase
    val profileRepository: ProfileRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {
    override val settingsDataStore: SettingsDataStore by lazy { SettingsDataStore(context) }
    override val filterCache: FilterCache by lazy { FilterCache() }

    private val database: AppDatabase by lazy { AppDatabase.getDatabase(context) }
    override val animeDao: AnimeDao by lazy { database.animeDao() }

    private val api by lazy { RetrofitClient.api }

    override val animeRepository: AnimeRepository by lazy {
        AnimeRepositoryImpl(api, animeDao)
    }

    override val getAnimeListUseCase: GetAnimeListUseCase by lazy {
        GetAnimeListUseCase(animeRepository)
    }

    override val profileRepository: ProfileRepository by lazy {
        ProfileRepositoryImpl(context)
    }
}