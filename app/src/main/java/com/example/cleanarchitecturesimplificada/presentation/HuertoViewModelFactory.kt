package com.example.cleanarchitecturesimplificada.presentation


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cleanarchitecturesimplificada.di.AppContainer

class HuertoViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        @Suppress("UNCHECKED_CAST")
        return HuertoViewModel(
            AppContainer.getEstadoUseCase,
            AppContainer.pasarDiaUseCase,
            AppContainer.regarUseCase,
            AppContainer.tomarSolUseCase

        ) as T
    }
}
