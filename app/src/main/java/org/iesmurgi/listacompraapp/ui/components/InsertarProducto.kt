package org.iesmurgi.listacompraapp.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import org.iesmurgi.listacompraapp.data.model.Producto

@Composable
fun InsertarProducto(
    nombreProducto: String,
    onNombreProductoChange: (String) -> Unit,
    onInsertarProducto: () -> Unit,
    onCancel: () -> Unit,

) {
    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text(text = "Añadir producto") },
        text = {
            TextField(
                value = nombreProducto,
                onValueChange = onNombreProductoChange,
                label = { Text("Nombre del producto") }
            )
        },
        confirmButton = {
            Button(
                onClick = onInsertarProducto
            ) {
                Text("Añadir")
            }
        },
        dismissButton = {
            Button(
                onClick = onCancel
            ) {
                Text("Cancelar")
            }
        }
    )
}