# Clínica Veterinaria

Aplicación de escritorio en JavaFX para gestionar las mascotas de una clínica veterinaria y su historial de visitas. Los datos viven **solo en memoria**: no hay base de datos ni ficheros, y al cerrar la aplicación se pierden.

Autor: **Diego Benítez Muñoz**

## Requisitos

- JDK 21 o superior
- Maven (o IntelliJ, que lo incluye)
- JavaFX 21.0.6 (se descarga solo con Maven)

## Cómo ejecutarla

- **IntelliJ:** abrir la carpeta como proyecto Maven y ejecutar la clase `Launcher`. No se ejecuta `AppG1` directamente.
- **Maven:** `mvn javafx:run`

No hay `module-info.java`, igual que en la plantilla del profesor.

## Ventanas

| Ventana | Vista | Controlador | Qué permite |
|---|---|---|---|
| Principal | `main-view.fxml` | `MainController` | Listado, búsqueda por nombre y especie, baja con confirmación y resumen |
| Alta de mascota | `alta-view.fxml` | `AltaController` | Formulario de alta con validación |
| Ficha de mascota | `ficha-view.fxml` | `FichaController` | Datos, historial de visitas, registro de visitas y totales |

La aplicación usa un único `Stage`. `SceneNavigator` cambia de escena y pasa el `ClinicaService` a cada controlador por el constructor (`setControllerFactory`). La mascota seleccionada viaja de la principal a la ficha mediante `AppContext`, con la clave `"mascota"`.

## Historias de usuario

| Historia | Dónde | Cómo se resuelve |
|---|---|---|
| H1 Listado | Principal | Tabla con nombre, especie y dueño al abrir |
| H2 Búsqueda | Principal | Campo de texto y filtro de especie; la tabla se actualiza al escribir o elegir |
| H3 Baja | Principal | Botón «Eliminar» con `Alert` de confirmación |
| H4 Resumen | Principal | Mascotas por especie y total facturado |
| H5 Alta | Alta | Nombre, especie y dueño obligatorios; teléfono solo números; fecha de nacimiento opcional |
| H6 Ficha | Ficha | Datos de la mascota, historial (fecha, motivo, importe) y coste total |
| H7 Registrar visita | Ficha | Fecha, motivo e importe; aparece al momento en el historial |
| H8 Totales | Ficha | Número de visitas y coste total, actualizados al registrar |

Cómo abrir la ficha: seleccionar una mascota y pulsar «Ver ficha», o hacer doble clic en la fila.

## Modelo de datos

```
Mascota (id, nombre, especie, fechaNacimiento, nombreDueno, telefonoDueno, ultimaVisita)
   │ 1
   │
   │ N
Visita (id, fecha, motivo, importe)
```

Una mascota tiene muchas visitas y cada visita pertenece a una única mascota. `ultimaVisita` se actualiza sola al registrar una visita.

Las especies disponibles están en `ClinicaService.ESPECIES`: Perro, Gato, Ave, Conejo, Reptil y Otro.

## Estructura del proyecto

```
ClinicaVeterinaria
├── pom.xml
├── README.md
├── ManualDeEstilo.md
└── src/main
    ├── java/cesur/dam/g1
    │   ├── Launcher.java
    │   ├── AppG1.java
    │   ├── common         AppContext, SceneNavigator
    │   ├── controllers    MainController, AltaController, FichaController
    │   ├── models         Mascota, Visita
    │   └── service        ClinicaService (datos en memoria)
    └── resources/cesur/dam/g1
        ├── img/logo.png
        └── views          main-view, alta-view, ficha-view (.fxml) y style.css
```

## Datos de ejemplo

Al arrancar, `ClinicaService` carga cinco mascotas con algunas visitas para que haya algo que ver. Para empezar sin datos, vacía el constructor de `ClinicaService`.

El total facturado suma las visitas de las mascotas que existen: al borrar una mascota, sus visitas dejan de contar.

## Estilo y logo

- Colores, tipografía, botones y estructura común de las ventanas: ver [ManualDeEstilo.md](ManualDeEstilo.md).
- Todo el aspecto está en `src/main/resources/cesur/dam/g1/views/style.css`, que cada vista carga con `stylesheets="@style.css"`.
- El logo es `src/main/resources/cesur/dam/g1/img/logo.png` (máximo 64 px de alto). Se muestra en la cabecera de las tres ventanas y como icono de la ventana. Para cambiarlo, basta con reemplazar ese archivo conservando el nombre.