package com.example.cleanarchitecturesimplificada.data.repository

import com.example.cleanarchitecturesimplificada.domain.model.Deposito
import com.example.cleanarchitecturesimplificada.domain.model.EstadoHuerto
import com.example.cleanarchitecturesimplificada.domain.model.Planta
import com.example.cleanarchitecturesimplificada.domain.repository.HuertoRepository


class FakeHuertoRepository : HuertoRepository {

    private var estadoPlanta = EstadoHuerto(Planta("Rosa", 100, 40, 5), Deposito(4), 1)

    override fun getEstadoHuerto(): EstadoHuerto {
        return estadoPlanta
    }

    override fun saveEstadoHuerto(estadoHuerto: EstadoHuerto) {
        this.estadoPlanta = estadoHuerto
    }
}