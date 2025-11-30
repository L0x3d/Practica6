package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable

data class Rol(
    val idRol: Int,
    val nombre: String,
    val descripcion: String,
    val activo: Boolean
) : Serializable