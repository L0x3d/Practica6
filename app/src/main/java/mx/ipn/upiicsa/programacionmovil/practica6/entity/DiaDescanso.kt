package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable
import java.util.Date

data class DiaDescanso(
    val idDiaDescanso: Int,
    val descanso: Date,
    // Relación: fk_id_empleado (normalmente es el idPersona del empleado)
    val idEmpleado: Int
) : Serializable