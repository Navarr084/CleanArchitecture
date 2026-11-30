package com.example.cleanarchitecturesimplificada.di

import com.example.cleanarchitecturesimplificada.data.repository.FakeHuertoRepository
import com.example.cleanarchitecturesimplificada.domain.repository.HuertoRepository
import com.example.cleanarchitecturesimplificada.domain.usecase.GetEstadoUseCase
import com.example.cleanarchitecturesimplificada.domain.usecase.PasarDiaUseCase
import com.example.cleanarchitecturesimplificada.domain.usecase.RegarUseCase
import com.example.cleanarchitecturesimplificada.domain.usecase.TomarSolUseCase


object AppContainer {
    private val repository: HuertoRepository = FakeHuertoRepository()

    val getEstadoUseCase = GetEstadoUseCase(repository)
    val regarUseCase = RegarUseCase(repository)
    val tomarSolUseCase = TomarSolUseCase(repository)
    val pasarDiaUseCase = PasarDiaUseCase(repository)

}