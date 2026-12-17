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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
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

private val listaProductosSaver = Saver<SnapshotStateList<Producto>, Any>(
    save = { productos ->
        arrayListOf<Any>().apply {
            productos.forEach { producto ->
                add(producto.id)
                add(producto.nombre)
                add(producto.cantidad)
                add(producto.comprado)
            }
        }
    },
    restore = { datos ->
        val valores = datos as List<*>
        mutableStateListOf<Producto>().apply {
            for (indice in valores.indices step 4) {
                add(
                    Producto(
                        id = valores[indice] as Int,
                        nombre = valores[indice + 1] as String,
                        cantidad = valores[indice + 2] as Int,
                        comprado = valores[indice + 3] as Boolean
                    )
                )
            }
        }
    }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaCompraScreen() {
    val productos = rememberSaveable(saver = listaProductosSaver) {
        mutableStateListOf<Producto>().apply { addAll(DatosIniciales.listaProductos) }
    }
    var siguienteId by rememberSaveable { mutableIntStateOf((productos.maxOfOrNull { it.id } ?: 0) + 1) }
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
                        id = siguienteId,
                        nombre = nombreProducto,
                        cantidad = 1,
                        comprado = false
                    )
                    productos.add(nuevoProducto)
                    siguienteId++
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