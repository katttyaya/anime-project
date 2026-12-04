package com.example.animeproject.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.animeproject.dependencies.AppContainer
import com.example.animeproject.feature.profile.viewmodel.EditProfileViewModel
import com.example.animeproject.feature.profile.viewmodel.ProfileViewModel

class ProfileViewModelFactory(
    private val container: AppContainer
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T = when {
        modelClass.isAssignableFrom(ProfileViewModel::class.java) ->
            ProfileViewModel(container.profileRepository) as T

        modelClass.isAssignableFrom(EditProfileViewModel::class.java) ->
            EditProfileViewModel(container.profileRepository) as T

        else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}