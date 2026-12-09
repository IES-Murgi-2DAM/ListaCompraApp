package org.iesmurgi.listacompraapp.data.datasource

import org.iesmurgi.listacompraapp.data.model.Producto

object DatosIniciales {
    val listaProductos: List<Producto> = listOf(
        Producto("Leche", 1, false),
        Producto("Pan", 2, false),
        Producto("Huevos", 12, false),
        Producto("Arroz", 1, false),
        Producto("Pasta", 1, false),
        Producto("Tomate frito", 3, false),
        Producto("Aceite de oliva", 1, false),
        Producto("Azúcar", 1, false),
        Producto("Sal", 1, false),
        Producto("Café", 1, false)
    )
}