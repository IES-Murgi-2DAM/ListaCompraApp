package org.iesmurgi.listacompraapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.iesmurgi.listacompraapp.ui.screens.ListaCompraScreen
import org.iesmurgi.listacompraapp.ui.theme.ListaCompraAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListaCompraAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ListaCompraScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Preview (
    showBackground = true,
    showSystemUi = true,
    name = "MainActivity")
@Composable
fun MainActivityPreview() {
    ListaCompraAppTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            ListaCompraScreen(modifier = Modifier.padding(innerPadding))
        }
    }
}