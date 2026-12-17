# AC206 · Lista de la compra

**Autor:** José A. González

## Descripción

Lista de la compra de una sola pantalla. Muestra productos iniciales y permite
añadir otros mediante un formulario. También permite aumentar o disminuir la
cantidad de los productos que no están marcados como comprados.

## Cómo ejecutar

1. Abre el proyecto en IntelliJ IDEA Ultimate y espera a que se sincronice Gradle.
2. Selecciona un emulador Android o conecta un dispositivo compatible.
3. Ejecuta la configuración de la aplicación.
4. Pulsa el botón flotante para abrir el formulario y añadir un producto.

## Modelo y decisiones de diseño

- `Producto` contiene un identificador (`id`), un nombre (`nombre`), una
  `cantidad` y el indicador `comprado`. Estos datos permiten identificar y
  mostrar cada producto y su estado.
- `DatosIniciales` proporciona una lista de productos de ejemplo. La pantalla
  la copia a una lista observable con `remember` y `mutableStateListOf`.
- La lista se muestra con `LazyColumn` y usa el identificador de cada producto
  como clave. El formulario solicita el nombre y crea el producto con cantidad
  inicial 1 y `comprado` en `false`.
- Los cambios se mantienen en memoria, sin almacenamiento persistente. Al
  recrear la actividad, por ejemplo al girar la pantalla, se vuelven a cargar
  los datos iniciales.

## Pruebas de humo

**Emulador:** Pixel 6a API 35.

| Comprobación | Resultado | Observaciones |
|---|---|---|
| Abrir la aplicación | Correcto | La aplicación se abre. |
| Comprobar los productos iniciales | Correcto | Se muestran los productos previstos. |
| Añadir un producto y cancelar | Correcto | Ambas acciones funcionan. |
| Comprobar que la lista se actualiza | Correcto | La lista muestra los cambios. |
| Repetir la acción de añadir | Correcto | Se puede añadir un segundo producto. |
| Girar la pantalla | Correcto | La aplicación sigue funcionando y recarga los datos iniciales. |
| Desplazar la lista | Correcto | El scroll funciona y muestra la lista esperada. |

## Problemas encontrados

- Se eliminó funcionalidad que correspondía a ejercicios posteriores.
- Primero se probó un campo para introducir la cantidad, pero no quedaba bien.
  Se decidió utilizar dos botones para aumentarla o disminuirla.
- Se valoraron distintas formas de añadir elementos a la lista y se optó por
  abrir un formulario mediante un botón flotante.
- Fue necesario configurar los previews para que mostraran correctamente los
  temas claro y oscuro.