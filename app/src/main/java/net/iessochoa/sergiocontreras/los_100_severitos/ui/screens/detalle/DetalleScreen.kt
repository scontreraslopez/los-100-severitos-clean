package net.iessochoa.sergiocontreras.los_100_severitos.ui.screens.detalle

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Producto
import net.iessochoa.sergiocontreras.los_100_severitos.ui.components.PrecioText

@Composable
fun DetalleScreen(
    producto: Producto?,
    modifier: Modifier = Modifier
) {
    if (producto == null) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Producto no encontrado", color = MaterialTheme.colorScheme.error)
        }
    } else {
        Column(
            modifier = modifier.verticalScroll(rememberScrollState())
        ) {
            AsyncImage(
                model = producto.imageUrl,
                contentDescription = producto.nombre,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                producto.numero?.let {
                    Text("Nº $it", style = MaterialTheme.typography.labelLarge)
                }
                producto.subcategoria?.let {
                    Text(
                        it,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(producto.nombre, style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(8.dp))
                Text(producto.descripcion, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(12.dp))
                PrecioText(precio = producto.precio, style = MaterialTheme.typography.titleLarge)
                if (producto.vegetariano) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Vegetariano",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
                if (producto.alergenos.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Alérgenos:", style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = producto.alergenos.joinToString(", "),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
