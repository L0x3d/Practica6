package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable
import java.util.Date

data class Persona(
    val idPersona: Int,
    val nombre: String,
    val primerApellido: String,
    val segundoApellido: String,
    val nacimiento: Date,
    // Relación: fk_id_genero
    val idGenero: Int
) : Serializable