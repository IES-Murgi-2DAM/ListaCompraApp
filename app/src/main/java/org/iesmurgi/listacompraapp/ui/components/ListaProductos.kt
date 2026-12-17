package org.iesmurgi.listacompraapp.ui.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.iesmurgi.listacompraapp.data.datasource.DatosIniciales
import org.iesmurgi.listacompraapp.data.model.Producto
import org.iesmurgi.listacompraapp.ui.preview.PreviewApp

@Composable
fun ListaProductos(
    productos: List<Producto>,
    onCantidadChange: (Int, AccionCantidad) -> Unit,
    onEliminar: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(items = productos, key = { it.id }) { producto ->
            ProductoItem(
                producto,
                onCantidadChange = { accion -> onCantidadChange(producto.id, accion) },
                onEliminar = { onEliminar(producto.id) })
            HorizontalDivider()
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO,
    name = "ListaProductos"
)
@Composable
fun ListaProductosLightPreview() {
    PreviewApp {
        ListaProductos(
            productos = DatosIniciales.listaProductos,
            onCantidadChange = { _, _ -> },
            onEliminar = {},
            modifier = Modifier
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
    name = "ListaProductos"
)
@Composable
fun ListaProductosDarkPreview() {
    PreviewApp {
        ListaProductos(
            productos = DatosIniciales.listaProductos,
            onCantidadChange = { _, _ -> },
            onEliminar = {},
            modifier = Modifier
        )
    }
}