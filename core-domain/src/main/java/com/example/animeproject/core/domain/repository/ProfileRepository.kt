package com.example.animeproject.core.domain.repository

import com.example.animeproject.core.domain.model.Profile
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    fun getProfileFlow(): Flow<Profile>

    suspend fun saveProfile(profile: Profile)

    suspend fun clearProfile()
}