package com.example.cleanarchitecturesimplificada.domain.usecase

import com.example.cleanarchitecturesimplificada.domain.model.EstadoHuerto
import com.example.cleanarchitecturesimplificada.domain.repository.HuertoRepository

class RegarUseCase(private val huertoRepository: HuertoRepository) {

    operator fun invoke(): EstadoHuerto {
        val estado = huertoRepository.getEstadoHuerto()

        if (estado.planta.plantaSeca || estado.deposito.litros <= 0 || estado.planta.sed == 0) {
            return estado
        }

        val litrosRestantes = estado.deposito.litros - 1
        val nuevoDeposito = estado.deposito.copy(litros = litrosRestantes)
        val nuevaSed = (estado.planta.sed - 40).coerceAtLeast(0)
        val nuevaPlanta = estado.planta.copy(sed = nuevaSed)
        val nuevoEstado = estado.copy(planta = nuevaPlanta, deposito = nuevoDeposito)
        huertoRepository.saveEstadoHuerto(nuevoEstado)
        return nuevoEstado
    }
}