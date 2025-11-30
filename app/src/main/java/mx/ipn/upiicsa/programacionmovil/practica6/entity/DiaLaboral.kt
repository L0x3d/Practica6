package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable

data class DiaLaboral(
    val idDia: Int,
    val nombre: String,
    val descripcion: String,
    val activo: Int, // Pediste int
    // Relación: fk_id_sucursal
    val idSucursal: Int
) : Serializable