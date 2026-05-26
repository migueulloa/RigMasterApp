package com.rigmaster.app.models

data class Componente(
    val id: Int,
    val nombre: String,
    val categoria: String,
    val precio: Double,
    val especificaciones: List<String>,
    val compatible: Boolean = true,
    val mensajeCompatibilidad: String = "✓ Compatible"
)
