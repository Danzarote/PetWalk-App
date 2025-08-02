package com.tuapp.petwalk.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.tuapp.petwalk.data.repository.PetWalkRepository

class PetWalkViewModelFactory(
    private val repository: PetWalkRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(ClienteViewModel::class.java) -> {
                ClienteViewModel(repository) as T
            }
            modelClass.isAssignableFrom(MascotaViewModel::class.java) -> {
                MascotaViewModel(repository) as T
            }
            modelClass.isAssignableFrom(PaseoViewModel::class.java) -> {
                PaseoViewModel(repository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}