package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable

data class ServicioListaPrecio(
    val precio: Int,
    // Relaciones
    val idServicio: Int,
    val idListaPrecio: Int
) : Serializable