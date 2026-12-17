package org.iesmurgi.listacompraapp.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import org.iesmurgi.listacompraapp.ui.components.InsertarProducto
import org.iesmurgi.listacompraapp.ui.components.ListaProductos
import org.iesmurgi.listacompraapp.ui.components.ProductoItem
import org.iesmurgi.listacompraapp.ui.preview.PreviewApp
import org.iesmurgi.listacompraapp.ui.theme.icons.add

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaCompraScreen() {
    val productos = remember { mutableStateListOf<Producto>().apply { addAll(DatosIniciales.listaProductos) } }
    var insertarProducto by rememberSaveable { mutableStateOf(false) }
    var nombreProducto by rememberSaveable { mutableStateOf("") }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text(text = "Lista Compra") })
        },
        floatingActionButton = {
            FloatingActionButton(
                shape = MaterialTheme.shapes.medium,
                onClick = {
                    nombreProducto = ""
                    insertarProducto = true
                }
            ) {
                Icon(imageVector = add, contentDescription = "Añadir producto")
            }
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
            onEliminar = { id ->
                val producto = productos.find { it.id == id }
                if (producto != null) {
                    productos.remove(producto)
                }
            },
            modifier = Modifier.padding(innerPadding)
        )
    }

    if (insertarProducto) {
        InsertarProducto(
            nombreProducto = nombreProducto,
            onNombreProductoChange = { nombreProducto = it },
            onInsertarProducto = {
                if (nombreProducto.isNotBlank()) {
                    val nuevoProducto = Producto(
                        id = (productos.lastOrNull()?.id ?: 0) + 1,
                        nombre = nombreProducto,
                        cantidad = 1,
                        comprado = false
                    )
                    productos.add(nuevoProducto)
                    insertarProducto = false
                }
            },
            onCancel = { insertarProducto = false }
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