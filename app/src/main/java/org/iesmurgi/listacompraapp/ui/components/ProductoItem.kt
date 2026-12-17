package org.iesmurgi.listacompraapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import org.iesmurgi.listacompraapp.data.model.Producto
import org.iesmurgi.listacompraapp.ui.preview.PreviewApp
import org.iesmurgi.listacompraapp.ui.theme.Dimens
import org.iesmurgi.listacompraapp.ui.theme.icons.add_circle
import org.iesmurgi.listacompraapp.ui.theme.icons.delete
import org.iesmurgi.listacompraapp.ui.theme.icons.remove_circle

enum class AccionCantidad {
    AUMENTAR,
    DISMINUIR
}

@Composable
fun ProductoItem(
    producto: Producto,
    onCantidadChange: (AccionCantidad) -> Unit,
    onEliminar: () -> Unit,
    modifier: Modifier = Modifier
) {

    val cancelarEstado = rememberSwipeToDismissBoxState()

    LaunchedEffect(cancelarEstado.settledValue) {
        if (cancelarEstado.settledValue == SwipeToDismissBoxValue.EndToStart) {
            onEliminar()
        }
    }

    SwipeToDismissBox(
        state = cancelarEstado,
        modifier = modifier,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = MaterialTheme.colorScheme.errorContainer)
                    .padding(Dimens.espacioMediano),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = delete,
                    contentDescription = "Botón de eliminar"
                )
            }
        }
    ) {
        ProductoItemContent(producto, onCantidadChange)
    }
}

@Composable
private fun ProductoItemContent(
    producto: Producto,
    onCantidadChange: (AccionCantidad) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = MaterialTheme.colorScheme.surfaceContainer)
            .padding(horizontal = Dimens.espacioMediano, vertical = Dimens.espacioPequeno),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
    ) {
        Text(
            text = producto.nombre,
            textDecoration = if (producto.comprado) {
                TextDecoration.LineThrough
            } else {
                TextDecoration.None
            },
            fontSize = MaterialTheme.typography.headlineMedium.fontSize,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = producto.cantidad.toString(),
            fontSize = MaterialTheme.typography.headlineSmall.fontSize,
            color = if (producto.comprado) {
                MaterialTheme.colorScheme.outline
            } else {
                MaterialTheme.colorScheme.secondary
            }
        )
        IconButton(
            enabled = !producto.comprado,
            colors = IconButtonDefaults.iconButtonColors(contentColor = MaterialTheme.colorScheme.tertiary),
            onClick = { onCantidadChange(AccionCantidad.AUMENTAR) }) {
            Icon(
                imageVector = add_circle,
                contentDescription = "Botón de añadir"
            )
        }
        IconButton(
            enabled = !producto.comprado,
            colors = IconButtonDefaults.iconButtonColors(contentColor = MaterialTheme.colorScheme.tertiary),
            onClick = { onCantidadChange(AccionCantidad.DISMINUIR) }) {
            Icon(
                imageVector = remove_circle,
                contentDescription = "Botón de disminuir"
            )
        }
    }
}

@Preview(
    showBackground = true,
    name = "ProductoItemLight",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun ProductoItemLightPreview() {
    PreviewApp {
        ProductoItem(Producto(1, "Nombre", 1, false), onCantidadChange = {}, onEliminar = {})
    }
}

@Preview(
    showBackground = true,
    name = "ProductoItemDark",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ProductoItemDarkPreview() {
    PreviewApp {
        ProductoItem(Producto(1, "Nombre", 1, false), onCantidadChange = {}, onEliminar = {})
    }
}

@Preview(
    showBackground = true,
    name = "ProductoItemPurchasedLight",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun ProductoItemPurchasedLightPreview() {
    PreviewApp {
        ProductoItem(Producto(1, "Nombre", 1, true), onCantidadChange = {}, onEliminar = {})
    }
}

@Preview(
    showBackground = true,
    name = "ProductoItemPurchasedDark",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ProductoItemPurchasedDarkPreview() {
    PreviewApp {
        ProductoItem(Producto(1, "Nombre", 1, true), onCantidadChange = {}, onEliminar = {})
    }
}

@Preview(
    showBackground = true,
    name = "ProductoItemSwippedLight",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun ProductoItemSwippedLightPreview() {
    PreviewApp {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(MaterialTheme.colorScheme.errorContainer),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = delete,
                    contentDescription = "Botón de eliminar",
                    tint = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(end = Dimens.espacioMediano)
                )
            }
            ProductoItemContent(
                producto = Producto(1, "Nombre", 1, false),
                onCantidadChange = {},
                modifier = Modifier.graphicsLayer { translationX = -size.width * 0.35f }
            )
        }
    }
}

@Preview(
    showBackground = true,
    name = "ProductoItemSwippedDark",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ProductoItemSwippedDarkPreview() {
    PreviewApp {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(MaterialTheme.colorScheme.errorContainer),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = delete,
                    contentDescription = "Botón de eliminar",
                    tint = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(end = Dimens.espacioMediano)
                )
            }
            ProductoItemContent(
                producto = Producto(1, "Nombre", 1, false),
                onCantidadChange = {},
                modifier = Modifier.graphicsLayer { translationX = -size.width * 0.35f }
            )
        }
    }
}