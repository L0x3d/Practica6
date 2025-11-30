package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable

data class Servicio(
    val idServicio: Int,
    val nombre: String,
    val descripcion: String,
    val activo: Int, // Pediste int aquí, no boolean
    val duracion: Int
) : Serializable