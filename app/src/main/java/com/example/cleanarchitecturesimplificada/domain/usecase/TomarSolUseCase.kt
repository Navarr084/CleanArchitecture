package com.example.cleanarchitecturesimplificada.domain.usecase

import com.example.cleanarchitecturesimplificada.domain.model.EstadoHuerto
import com.example.cleanarchitecturesimplificada.domain.repository.HuertoRepository

class TomarSolUseCase(private val huertoRepository: HuertoRepository) {

    operator fun invoke(): EstadoHuerto {
        val estado = huertoRepository.getEstadoHuerto()

        if (estado.planta.plantaSeca) {
            return estado
        }

        val sedNueva = (estado.planta.sed + 15).coerceAtMost(100)
        val nuevaPlanta = estado.planta.copy(sed = sedNueva)
        val nuevoEstado = estado.copy(planta = nuevaPlanta)
        huertoRepository.saveEstadoHuerto(nuevoEstado)
        return nuevoEstado
    }

}