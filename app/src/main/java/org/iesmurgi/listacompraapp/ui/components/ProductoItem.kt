package org.iesmurgi.listacompraapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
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
    onCompradoChange: () -> Unit,
    onCantidadChange: (AccionCantidad) -> Unit,
    onEliminar: () -> Unit,
    modifier: Modifier = Modifier
) {

    val cancelarEstado = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onEliminar()
                true
            } else {
                false
            }
        }
    )

    SwipeToDismissBox(
        state = cancelarEstado,
        modifier = modifier,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = delete,
                    contentDescription = "Botón de eliminar"
                )
            }
        }
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .toggleable(
                    value = producto.comprado,
                    role = Role.Checkbox,
                    onValueChange = { onCompradoChange.invoke() })
                .padding(horizontal = Dimens.espacioMediano, vertical = Dimens.espacioPequeno)
                .background(color = MaterialTheme.colorScheme.surfaceContainer),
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
}

@Preview(
    showBackground = true,
    name = "ProductoItemLight",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun ProductoItemLightPreview() {
    PreviewApp {
        ProductoItem(Producto(1, "Nombre", 1, false), onCompradoChange = {}, onCantidadChange = {}, onEliminar = {})
    }
}

// Versión tema oscuro
@Preview(
    showBackground = true,
    name = "ProductoItemDark",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ProductoItemDarkPreview() {
    PreviewApp {
        ProductoItem(Producto(1, "Nombre", 1, false), onCompradoChange = {}, onCantidadChange = {}, onEliminar = {})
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
        ProductoItem(Producto(1, "Nombre", 1, true), onCompradoChange = {}, onCantidadChange = {}, onEliminar = {})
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
        ProductoItem(Producto(1, "Nombre", 1, true), onCompradoChange = {}, onCantidadChange = {}, onEliminar = {})
    }
}