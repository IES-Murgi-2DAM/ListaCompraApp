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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.iesmurgi.listacompraapp.data.datasource.DatosIniciales
import org.iesmurgi.listacompraapp.ui.components.ListaProductos
import org.iesmurgi.listacompraapp.ui.components.ProductoItem
import org.iesmurgi.listacompraapp.ui.preview.PreviewApp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaCompraScreen() {
    Scaffold(modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text(text = "Lista Compra") },)
        }) { innerPadding ->
        ListaProductos(
            productos = DatosIniciales.listaProductos,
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