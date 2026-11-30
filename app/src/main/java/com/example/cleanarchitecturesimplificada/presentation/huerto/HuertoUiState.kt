package com.example.cleanarchitecturesimplificada.presentation.huerto

data class HuertoUiState(
    val nombre: String,
    val salud: Int,
    val sed: Int,
    val altura: Int,
    val litros: Int,
    val dia: Int,
    val plantaSeca: Boolean,
    val listaParaCosechar: Boolean,
    val puedeRegar: Boolean
)


