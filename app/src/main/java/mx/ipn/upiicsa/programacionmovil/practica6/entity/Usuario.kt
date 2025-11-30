package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable

data class Usuario(
    val login: String,
    val password: String,
    val activo: Boolean,
    // Relaciones
    val idRol: Int,
    val idPersona: Int
) : Serializable