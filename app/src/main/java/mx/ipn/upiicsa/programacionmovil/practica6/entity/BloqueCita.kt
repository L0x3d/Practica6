package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable
import java.sql.Timestamp

data class BloqueCita(
    val inicio: Timestamp,
    val fin: Timestamp,
    // Relación: fk_id_sucursal
    val idSucursal: Int
) : Serializable