package mx.ipn.upiicsa.programacionmovil.practica6.data

import java.util.Date

object DataSource {

    // 1. LISTA DE RUBROS (Categorías)
    val rubros = listOf(
        Rubro(1, "Abarrotes"),
        Rubro(2, "Lácteos"),
        Rubro(3, "Limpieza"),
        Rubro(4, "Botanas")
    )

    // 2. LISTA DE CLIENTES
    val clientes = listOf(
        Cliente(1, "Juan Pérez", "PEJU800101", "juan@gmail.com"),
        Cliente(2, "Maria Lopez", "LOMA900202", "maria@hotmail.com"),
        Cliente(3, "Carlos Tienda", "TICA950505", "carlos@store.com")
    )

    // 3. LISTA DE ARTICULOS
    // Nota como usamos el ID del rubro para categorizarlos
    val articulos = listOf(
        Articulo(101, "Aceite 1L", 45.50, 38.00, 100.0, 1),      // Rubro 1 (Abarrotes)
        Articulo(102, "Arroz 1kg", 28.00, 22.00, 50.0, 1),       // Rubro 1
        Articulo(201, "Leche 1L", 26.00, 21.00, 20.0, 2),        // Rubro 2 (Lácteos)
        Articulo(202, "Yogurt Fresa", 12.50, 9.00, 30.0, 2),     // Rubro 2
        Articulo(301, "Detergente 1kg", 35.00, 28.00, 40.0, 3),  // Rubro 3 (Limpieza)
        Articulo(401, "Papas Fritas", 18.00, 14.00, 15.0, 4)     // Rubro 4 (Botanas)
    )

    // 4. VENTAS (Opcional, por si queremos mostrar historial)
    val ventas = mutableListOf<Venta>()
}