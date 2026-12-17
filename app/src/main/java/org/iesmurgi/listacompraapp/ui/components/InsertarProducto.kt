package org.iesmurgi.listacompraapp.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.iesmurgi.listacompraapp.ui.preview.AlertDialogPreview
import org.iesmurgi.listacompraapp.ui.preview.PreviewApp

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

@Preview(
    showBackground = true,
    name = "InsertarProductoLight",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun InsertarProductoLightPreview() {
    PreviewApp {
        AlertDialogPreview()
    }
}

@Preview(
    showBackground = true,
    name = "InsertarProductoDark",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun InsertarProductoDarkPreview() {
    PreviewApp {
        AlertDialogPreview()
    }
}

