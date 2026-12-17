# AC207 · Lista de la compra

**Autor:** José A. González

## Descripción

Lista de la compra de una sola pantalla. Muestra productos iniciales y permite
añadir otros mediante un formulario. También permite aumentar o disminuir la
cantidad de los productos que no están marcados como comprados. En esta versión
se añade la eliminación individual de productos deslizándolos hacia la
izquierda.

## Qué se ha añadido respecto a AC206

- Eliminación de cada producto deslizándolo hacia la izquierda con
  `SwipeToDismissBox`.
- Al eliminar, solo desaparece el producto elegido y el resto permanece en la
  lista.
- Se mantienen la lista inicial, el alta mediante formulario, el cambio de
  cantidad y la `LazyColumn`.
- El campo `comprado` se conserva en el modelo y en la presentación, pero en
  esta versión no existe un control para marcarlo o desmarcarlo; se trabajará
  en AC208.

## Cómo funciona la eliminación

- Cada fila (`ProductoItem`) está envuelta en un `SwipeToDismissBox` con
  `rememberSwipeToDismissBoxState()`; solo se permite el gesto de derecha a
  izquierda (`enableDismissFromStartToEnd = false`).
- El fondo del gesto usa `MaterialTheme.colorScheme.errorContainer` y muestra
  el icono de eliminar.
- Cuando el estado del gesto llega a `SwipeToDismissBoxValue.EndToStart`, un
  `LaunchedEffect` que observa `settledValue` invoca `onEliminar`.
- `ListaProductos` propaga el `id` del producto hasta `ListaCompraScreen`, que
  localiza ese producto en la lista observable (`mutableStateListOf`) y lo
  elimina.
- La `LazyColumn` usa `key = { it.id }`, por lo que la interfaz se actualiza
  mostrando solo la eliminación del producto elegido.

## Cómo ejecutar

1. Abre el proyecto en IntelliJ IDEA Ultimate y espera a que se sincronice Gradle.
2. Selecciona un emulador Android o conecta un dispositivo compatible.
3. Ejecuta la configuración de la aplicación.
4. Pulsa el botón flotante para abrir el formulario y añadir un producto.
5. Desliza un producto hacia la izquierda para eliminarlo.

## Modelo y decisiones de diseño

- `Producto` contiene un identificador (`id`), un nombre (`nombre`), una
  `cantidad` y el indicador `comprado`. Estos datos permiten identificar y
  mostrar cada producto y su estado.
- `DatosIniciales` proporciona una lista de productos de ejemplo. La pantalla
  la copia a una lista observable con `mutableStateListOf`, guardada con
  `rememberSaveable` mediante un `Saver` propio, y usa un contador de `id` que
  no retrocede.
- La lista se muestra con `LazyColumn` y usa el identificador de cada producto
  como clave. El formulario solicita el nombre y crea el producto con cantidad
  inicial 1 y `comprado` en `false`.
- Los cambios se mantienen en memoria, sin almacenamiento persistente.
  `rememberSaveable` conserva la lista, el contador de `id` y el estado del
  formulario al girar la pantalla; al cerrar y volver a abrir la app se vuelven
  a cargar los datos iniciales.
- Para eliminar elegí `SwipeToDismissBox` en lugar de un botón visible en la
  fila: la acción queda asociada al producto y el icono y el fondo de error se
  muestran al deslizar.
- El estado del gesto de cada fila vive en `ProductoItem`; el estado de la lista
  y las altas y bajas se gestionan en `ListaCompraScreen`.
- Se separó `ProductoItemContent` para poder previsualizar el gesto parcial en
  los `@Preview`.

## Pruebas de humo

**Emulador:** Pixel 6a API 35.

| Comprobación | Resultado | Observaciones |
|---|---|---|
| Abrir la aplicación | Correcto | La aplicación se abre. |
| Comprobar los productos iniciales | Correcto | Se muestran los productos previstos. |
| Añadir un producto y cancelar | Correcto | Ambas acciones funcionan. |
| Comprobar que la lista se actualiza | Correcto | La lista muestra los cambios. |
| Repetir la acción de añadir | Correcto | Se puede añadir un segundo producto. |
| Girar la pantalla | Correcto | La aplicación sigue funcionando y conserva los cambios de la lista. |
| Desplazar la lista | Correcto | El scroll funciona y muestra la lista esperada. |
| Eliminar un producto | Correcto | Deslizar hacia la izquierda; desaparece solo el producto elegido. |
| Eliminar un producto añadido | Correcto | Añadir un producto, deslizarlo y comprobar que desaparece. |
| Comprobar que los demás permanecen | Correcto | Tras eliminar, el resto de productos sigue en la lista. |
| Repetir la acción de añadir y eliminar | Correcto | La app sigue permitiendo añadir y eliminar después de varias operaciones. |

## Problemas encontrados

- Se eliminó funcionalidad que correspondía a ejercicios posteriores.
- Primero se probó un campo para introducir la cantidad, pero no quedaba bien.
  Se decidió utilizar dos botones para aumentarla o disminuirla.
- Se valoraron distintas formas de añadir elementos a la lista y se optó por
  abrir un formulario mediante un botón flotante.
- Fue necesario configurar los previews para que mostraran correctamente los
  temas claro y oscuro.
- `confirmValueChange` de `rememberSwipeToDismissBoxState` está deprecado en
  Material 3 1.4 y no tiene reemplazo; se sustituyó por un `LaunchedEffect`
  sobre `settledValue` y por limitar la dirección con
  `enableDismissFromStartToEnd = false`.
- El fondo del gesto no ocupaba todo el ancho ni usaba el color de error; se
  usó `errorContainer` y se colocó `background` antes de `padding`.
- El `modifier` se aplicaba dos veces; ahora el del llamador se usa solo en
  `SwipeToDismissBox` y `ProductoItemContent` recibe el suyo para los previews.
- `AlertDialog` no se renderiza en `@Preview`; se creó una vista previa con
  `Surface` para representar el diálogo.
- Se retiró la interacción para marcar productos como comprados, que corresponde
  a AC208; el campo `comprado` se mantiene en el modelo.
- Al borrar el último producto y añadir otro, el nuevo recibía el mismo `id` y
  `LazyColumn` restauraba el estado del gesto, eliminándolo al instante. Se
  corrigió usando un contador de `id` que no retrocede.