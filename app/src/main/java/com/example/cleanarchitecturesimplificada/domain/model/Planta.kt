package com.example.cleanarchitecturesimplificada.domain.model

data class Planta(val nombre: String, val salud: Int, val sed: Int, val altura: Int) {

    val plantaSeca: Boolean get() = salud < 0

    val listaParaCosechar: Boolean get() = altura >= 20
}

