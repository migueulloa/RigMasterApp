package com.rigmaster.app.models

data class Ensamble(
    val id: Int,
    val nombre: String,
    val subtitulo: String,
    val presupuesto: Double,
    val colorHex: String = "#00D4FF",
    val componentes: MutableList<Componente> = mutableListOf()
)
