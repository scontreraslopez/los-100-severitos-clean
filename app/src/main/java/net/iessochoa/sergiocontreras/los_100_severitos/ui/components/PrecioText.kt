package net.iessochoa.sergiocontreras.los_100_severitos.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle

@Composable
fun PrecioText(
    precio: Double,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodyMedium
) {
    Text(
        text = "%.2f €".format(precio),
        style = style,
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier
    )
}
