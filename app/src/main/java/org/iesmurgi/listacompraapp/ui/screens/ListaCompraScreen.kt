package org.iesmurgi.listacompraapp.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.iesmurgi.listacompraapp.data.datasource.DatosIniciales
import org.iesmurgi.listacompraapp.data.model.Producto
import org.iesmurgi.listacompraapp.ui.components.AccionCantidad
import org.iesmurgi.listacompraapp.ui.components.ListaProductos
import org.iesmurgi.listacompraapp.ui.components.ProductoItem
import org.iesmurgi.listacompraapp.ui.preview.PreviewApp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaCompraScreen() {
    val productos = remember { mutableStateListOf<Producto>().apply { addAll(DatosIniciales.listaProductos) } }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text(text = "Lista Compra") })
        }) { innerPadding ->
        ListaProductos(
            productos = productos,
            onCantidadChange = { id, accion ->
                val index = productos.indexOfFirst { it.id == id }
                if (index != -1) {
                    val producto = productos[index]
                    val nuevaCantidad = when (accion) {
                        AccionCantidad.AUMENTAR -> producto.cantidad + 1
                        AccionCantidad.DISMINUIR -> producto.cantidad - 1
                    }.coerceAtLeast(0)
                    // Debemos usar una copia para forzar la recomposición, ya que los elementos de la lista son inmutables
                    productos[index] = producto.copy(cantidad = nuevaCantidad)
                }
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO,
    name = "ListaCompraScreenLight"
)
@Composable
fun ListaCompraScreenLightPreview() {
    PreviewApp {
        ListaCompraScreen()
    }

}

@Preview(
    showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
    name = "ListaCompraScreenDark"
)
@Composable
fun ListaCompraScreenDarkPreview() {
    PreviewApp {
        ListaCompraScreen()
    }
}