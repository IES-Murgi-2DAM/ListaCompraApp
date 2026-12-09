package org.iesmurgi.listacompraapp.ui.components

import androidx.compose.foundation.layout.padding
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
fun ListaProductos(productos: List<Producto>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items = DatosIniciales.listaProductos, key = { it.id }) { producto ->
            ProductoItem(producto, onCompradoChange = { }, onCantidadChange = {})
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
            modifier = Modifier
        )
    }
}