package org.iesmurgi.listacompraapp.ui.preview

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import org.iesmurgi.listacompraapp.ui.theme.ListaCompraAppTheme

@Composable
fun PreviewApp(content: @Composable () -> Unit) {
    ListaCompraAppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            content()
        }
    }
}