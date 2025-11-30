package mx.ipn.upiicsa.programacionmovil.practica6.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mx.ipn.upiicsa.programacionmovil.practica6.data.DataSource

@Composable
fun CatalogoScreen() {
    // Obtenemos la lista de artículos de nuestra fuente de datos falsa
    val listaArticulos = DataSource.articulos

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Catálogo de Productos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // LazyColumn es la lista eficiente (solo dibuja lo que se ve en pantalla)
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // "items" recorre nuestra lista y crea un componente por cada articulo
            items(listaArticulos) { articulo ->
                ArticuloItem(articulo)
            }
        }
    }
}

// Este es el diseño de CADA renglón (cada tarjetita)
@Composable
fun ArticuloItem(articulo: Articulo) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = articulo.descripcion,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Precio: $${articulo.precioVenta}")
                Text(text = "Stock: ${articulo.existencia}")
            }
        }
    }
}