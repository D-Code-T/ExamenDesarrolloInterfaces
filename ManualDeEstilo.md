# Manual de estilo — Clínica Veterinaria

Aplicación de escritorio JavaFX con tres ventanas: **principal**, **alta de mascota** y **ficha de mascota**. Todo el aspecto se define en `src/main/resources/cesur/dam/g1/style.css` y las tres vistas FXML lo cargan con `stylesheets="@../style.css"`.

## 1. Colores

| Uso | Color | Dónde se aplica |
|---|---|---|
| Principal (verde) | `#2E7D6B` | Cabecera, botones principales, cabeceras de tabla, subtítulos |
| Destacado (naranja) | `#F28C28` | Acciones destacadas (botón «Nueva mascota») y elementos seleccionados (fila de la tabla) |
| Fondo de ventana | `#FFFFFF` | Contenido |
| Gris claro | `#F2F4F5` | Barra de botones y filas alternas de la tabla |
| Gris medio | `#E5E7EA` | Pie con el nombre y chips del resumen |
| Gris botón secundario | `#D9DDE1` | Botones «Eliminar» y «Volver» |
| Texto | `#1F2933` | Todo el texto sobre fondos claros o naranja |
| Texto sobre verde | `#FFFFFF` | Títulos de cabecera, botones principales, cabeceras de tabla |

### Contraste (aproximado)

| Texto / fondo | Ratio |
|---|---|
| `#FFFFFF` sobre `#2E7D6B` | 4,9 : 1 |
| `#1F2933` sobre `#F28C28` | 6,0 : 1 |
| `#1F2933` sobre `#FFFFFF` | 14,7 : 1 |
| `#1F2933` sobre `#E5E7EA` | 11,8 : 1 |
| `#2E7D6B` sobre `#FFFFFF` (subtítulos) | 4,9 : 1 |

El texto sobre naranja es **oscuro**, no blanco: blanco sobre `#F28C28` solo da 2,4 : 1 y no se lee bien.

## 2. Tipografía

Una sola familia en toda la aplicación: **Arial**.

| Nivel | Tamaño | Estilo | Clase CSS |
|---|---|---|---|
| Título | 22 pt | Negrita | `.titulo` |
| Subtítulo | 16 pt | Normal | `.subtitulo` |
| Texto | 14 pt | Normal | (por defecto en `.root-pane`) |

Las etiquetas de formulario van en negrita con la clase `.etiqueta` (14 pt).

## 3. Nombre del autor

**Diego Benítez Muñoz** aparece en el **pie** de las tres ventanas: barra gris `#E5E7EA`, alineado a la derecha, texto de 14 pt.

## 4. Logo

- Ruta: `src/main/resources/cesur/dam/g1/img/logo.png`
- Hay un logo **provisional** (64×64 px). Para poner el tuyo, reemplaza ese archivo conservando el nombre `logo.png`.
- Altura máxima **64 px**: en las vistas el `ImageView` tiene `fitHeight="64.0"` y `preserveRatio="true"`, así que una imagen mayor también se escala a 64 px.
- Se usa en dos sitios con el mismo archivo:
  1. **Cabecera** de las tres ventanas, a la izquierda, antes del título.
  2. **Icono de la ventana**: `org.example.examendesarrollodeinterfaces.AppG1` lo añade con `stage.getIcons()`. Como las tres pantallas comparten el mismo `Stage`, el icono vale para todas.

## 5. Estructura común de las ventanas

Las tres vistas son un `BorderPane` de 900 × 720 con la misma estructura:

| Zona | Contenido |
|---|---|
| `top` | Cabecera verde: logo (izquierda) y título (a su derecha) |
| `center` | Contenido de la ventana, con 20 px de margen lateral |
| `bottom` | Barra de botones (gris claro, alineada a la derecha) y debajo el pie con el nombre |

### Botones

| Clase | Aspecto | Uso |
|---|---|---|
| `.btn-principal` | Fondo verde, texto blanco | Acción principal de la ventana: **Ver ficha**, **Guardar**, **Registrar visita** |
| `.btn-destacado` | Fondo naranja, texto oscuro | Acción destacada: **Nueva mascota** |
| `.btn-secundario` | Fondo gris, texto oscuro | **Eliminar**, **Volver** |

El botón principal siempre es el **último de la barra, abajo a la derecha**. «Volver» va justo a su izquierda en las ventanas de alta y ficha.

### Tablas

Cabecera verde con texto blanco en negrita, filas alternas blanco y gris claro, fila seleccionada en naranja con texto oscuro.

### Otros elementos

- Los chips del resumen de especies (`.chip`) son etiquetas con fondo gris medio y bordes redondeados.
- El foco de los campos de texto usa el verde principal.

## 6. Títulos por ventana

| Ventana | Título de cabecera |
|---|---|
| Principal | Mascotas de la clínica |
| Alta | Alta de mascota |
| Ficha | Ficha de *nombre de la mascota* |
