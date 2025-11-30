package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable

data class Establecimiento(
    val idEstablecimiento: Int,
    val nombre: String
) : Serializable