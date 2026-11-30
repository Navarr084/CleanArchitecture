package com.example.cleanarchitecturesimplificada.domain.usecase

import com.example.cleanarchitecturesimplificada.domain.model.EstadoHuerto
import com.example.cleanarchitecturesimplificada.domain.repository.HuertoRepository

class GetEstadoUseCase(private val huertoRepository: HuertoRepository) {

    operator fun invoke(): EstadoHuerto {
        return huertoRepository.getEstadoHuerto()
    }

}