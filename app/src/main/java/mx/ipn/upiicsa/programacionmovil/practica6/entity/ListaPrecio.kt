package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable
import java.sql.Timestamp

data class ListaPrecio(
    val idListaPrecio: Int,
    val nombre: String,
    val inicio: Timestamp,
    val fin: Timestamp,
    // Relación: fk_id_estado
    val idEstado: Int
) : Serializable