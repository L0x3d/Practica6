package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable
import java.sql.Time

data class Horario(
    val idHorario: Int,
    val inicio: Time,
    val fin: Time,
    // Relación: fk_id_dia
    val idDia: Int
) : Serializable