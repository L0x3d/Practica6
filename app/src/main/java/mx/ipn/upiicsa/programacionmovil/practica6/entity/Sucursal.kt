package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable

data class Sucursal(
    val idSucursal: Int,
    val nombre: String,
    val ubicacion: Int,
    // Relación: fk_id_establecimiento
    val idEstablecimiento: Int
) : Serializable