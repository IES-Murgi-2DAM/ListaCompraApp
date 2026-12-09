package org.iesmurgi.listacompraapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.iesmurgi.listacompraapp.data.model.Producto
import org.iesmurgi.listacompraapp.ui.preview.PreviewApp
import org.iesmurgi.listacompraapp.ui.theme.Dimens
import org.iesmurgi.listacompraapp.ui.theme.icons.add_circle
import org.iesmurgi.listacompraapp.ui.theme.icons.remove_circle

enum class AccionCantidad {
    AUMENTAR,
    DISMINUIR
}

@Composable
fun ProductoItem(producto: Producto, onCantidadChange: (AccionCantidad) -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.espacioMediano, vertical = Dimens.espacioPequeno)
            .background(color = MaterialTheme.colorScheme.surfaceContainer),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
    ) {
        Text(
            text = producto.nombre,
            fontSize = MaterialTheme.typography.headlineMedium.fontSize,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = producto.cantidad.toString(),
            fontSize = MaterialTheme.typography.headlineSmall.fontSize,
            color = MaterialTheme.colorScheme.secondary
        )
        IconButton(onClick = { onCantidadChange(AccionCantidad.AUMENTAR) }) {
            Icon(
                imageVector = add_circle,
                contentDescription = "Botón de añadir",
                tint = MaterialTheme.colorScheme.tertiary
            )
        }
        IconButton(onClick = { onCantidadChange(AccionCantidad.DISMINUIR) }) {
            Icon(
                imageVector = remove_circle,
                contentDescription = "Botón de eliminar",
                tint = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

@Preview(
    showBackground = true,
    name = "ProductoItemLight",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun ProductoItemLightPreview() {
    PreviewApp {
        ProductoItem(Producto(1, "Nombre", 1, false), onCantidadChange = {})
    }
}

// Versión tema oscuro
@Preview(
    showBackground = true,
    name = "ProductoItemDark",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ProductoItemDarkPreview() {
    PreviewApp {
        ProductoItem(Producto(1, "Nombre", 1, false), onCantidadChange = {})
    }
}