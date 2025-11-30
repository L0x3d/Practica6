package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable

data class Empleado(
    // Como no tiene atributos propios, suele usarse el ID de persona como PK
    val idPersona: Int,
    // Relación: fk_id_establecimiento
    val idEstablecimiento: Int
) : Serializable