package com.example.cleanarchitecturesimplificada.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.cleanarchitecturesimplificada.domain.model.EstadoHuerto
import com.example.cleanarchitecturesimplificada.domain.usecase.GetEstadoUseCase
import com.example.cleanarchitecturesimplificada.domain.usecase.PasarDiaUseCase
import com.example.cleanarchitecturesimplificada.domain.usecase.RegarUseCase
import com.example.cleanarchitecturesimplificada.domain.usecase.TomarSolUseCase
import com.example.cleanarchitecturesimplificada.presentation.huerto.HuertoUiState

class HuertoViewModel(
    private val getEstadoUseCase: GetEstadoUseCase,
    private val pasarDiaUseCase: PasarDiaUseCase,
    private val regarUseCase: RegarUseCase,
    private val tomarSolUseCase: TomarSolUseCase
) : ViewModel() {

    // Privada y mutable: solo el ViewModel cambia el estado
    private val _uiState = MutableLiveData<HuertoUiState>()

    // Pública y de solo lectura: la Activity solo puede observarla
    val uiState: LiveData<HuertoUiState>
        get() = _uiState

    // Al crearse el ViewModel, se carga el estado inicial
    init {
        actualizarIU(getEstadoUseCase())
    }

    private fun actualizarIU(estadoHuerto: EstadoHuerto) {
        _uiState.value = HuertoUiState(
            nombre = estadoHuerto.planta.nombre,
            salud = estadoHuerto.planta.salud,
            sed = estadoHuerto.planta.sed,
            altura = estadoHuerto.planta.altura,
            litros = estadoHuerto.deposito.litros,
            dia = estadoHuerto.dia,
            plantaSeca = estadoHuerto.planta.plantaSeca,
            listaParaCosechar = estadoHuerto.planta.listaParaCosechar,
            puedeRegar = !estadoHuerto.planta.plantaSeca && estadoHuerto.deposito.litros > 0 && estadoHuerto.planta.sed > 0
        )
    }

    fun onRegar() {
        actualizarIU(regarUseCase())
    }

    fun onTomarSol() {
        actualizarIU(tomarSolUseCase())
    }

    fun onPasarDia() {
        actualizarIU(pasarDiaUseCase())
    }
}
