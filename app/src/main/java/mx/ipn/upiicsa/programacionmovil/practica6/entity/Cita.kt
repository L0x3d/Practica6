package mx.ipn.upiicsa.programacionmovil.practica6.entity

import java.io.Serializable

data class Cita(
    val idCita: Int,
    val idCitaTh: Int, // fk_id_citath (0..*)

    // Todas las relaciones FK
    val idListaPrecio: Int,
    // Para relacionar con BloqueCita, necesitaríamos su ID o sus campos clave.
    // Asumiremos un ID genérico o referencia al bloque:
    val idBloqueCita: Int, // Opcional según cómo manejes la PK de BloqueCita
    val idHorario: Int,
    val idSucursal: Int,
    val idPersona: Int
) : Serializable