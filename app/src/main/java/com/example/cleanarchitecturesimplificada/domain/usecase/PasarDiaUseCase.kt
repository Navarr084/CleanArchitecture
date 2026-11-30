package com.example.cleanarchitecturesimplificada.domain.usecase

import com.example.cleanarchitecturesimplificada.domain.model.EstadoHuerto
import com.example.cleanarchitecturesimplificada.domain.repository.HuertoRepository

class PasarDiaUseCase(private val huertoRepository: HuertoRepository) {

    operator fun invoke(): EstadoHuerto {

        val estado = huertoRepository.getEstadoHuerto()

        if (estado.planta.plantaSeca) {
            return estado
        }
        val nuevaSed = (estado.planta.sed + 10).coerceAtMost(100)
        val nuevaSalud = if (nuevaSed == 100) {
            (estado.planta.salud - 20).coerceAtLeast(0)
        } else {
            estado.planta.salud
        }
        val nuevaAltura = if (nuevaSed < 50 && nuevaSalud > 0) {
            estado.planta.altura + 2
        } else {
            estado.planta.altura
        }
        val nuevaPlanta = estado.planta.copy(sed = nuevaSed, salud = nuevaSalud, altura = nuevaAltura)
        val estadoNuevo = estado.copy(planta = nuevaPlanta, dia = estado.dia + 1)
        huertoRepository.saveEstadoHuerto(estadoNuevo)
        return estadoNuevo
    }
}