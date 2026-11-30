package com.example.cleanarchitecturesimplificada.domain.repository
import com.example.cleanarchitecturesimplificada.domain.model.EstadoHuerto

interface HuertoRepository {
    fun getEstadoHuerto(): EstadoHuerto

    fun saveEstadoHuerto(estadoHuerto: EstadoHuerto)
}