package com.example.usolistas

object ProductoData {
    val lista: MutableList<Producto> = mutableListOf()
}

data class Producto(
    val nombre: String,
    val precio: Double,
    val tipo: String,
    val emoji: String   // usamos emoji en vez de drawable para evitar crear imágenes
)