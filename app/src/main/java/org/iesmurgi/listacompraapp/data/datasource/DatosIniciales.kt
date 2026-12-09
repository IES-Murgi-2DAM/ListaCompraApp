package org.iesmurgi.listacompraapp.data.datasource

import org.iesmurgi.listacompraapp.data.model.Producto

object DatosIniciales {
    val listaProductos: List<Producto> = listOf(
        Producto(1, "Leche", 1, false),
        Producto(2, "Pan", 2, false),
        Producto(3, "Huevos", 12, false),
        Producto(4, "Arroz", 1, false),
        Producto(5, "Pasta", 1, false),
        Producto(6, "Tomate frito", 3, false),
        Producto(7, "Aceite de oliva", 1, false),
        Producto(8, "Azúcar", 1, true),
        Producto(9, "Sal", 1, false),
        Producto(10, "Café", 1, false),
        Producto(11, "Té", 1, false),
        Producto(12, "Galletas", 2, false),
        Producto(13, "Mantequilla", 1, false),
        Producto(14, "Queso", 1, true),
        Producto(15, "Jamón", 1, false),
    )
}