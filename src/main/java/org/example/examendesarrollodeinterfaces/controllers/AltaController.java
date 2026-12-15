package org.example.examendesarrollodeinterfaces.controllers;

import org.example.examendesarrollodeinterfaces.classes.SceneNavigator;
import org.example.examendesarrollodeinterfaces.service.ClinicaService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controlador de la vista de alta de mascota. Gestiona la entrada de datos,
 * la validación de campos obligatorios y el registro de nuevas mascotas en la clínica.
 */
public class AltaController implements Initializable {

    /**
     * Campo de texto para el nombre de la mascota.
     */
    @FXML
    private TextField txtNombre;

    /**
     * Selector desplegable con las especies disponibles.
     */
    @FXML
    private ChoiceBox<String> choiceEspecie;

    /**
     * Selector de fecha para la fecha de nacimiento de la mascota.
     */
    @FXML
    private DatePicker dateNacimiento;

    /**
     * Campo de texto para el nombre del dueño.
     */
    @FXML
    private TextField txtDueno;

    /**
     * Campo de texto para el teléfono de contacto del dueño.
     */
    @FXML
    private TextField txtTelefono;

    /**
     * Servicio de negocio utilizado para registrar la mascota.
     */
    private final ClinicaService service;

    /**
     * Construye el controlador inyectando el servicio de la clínica.
     *
     * @param service servicio encargado de gestionar las mascotas en memoria
     */
    public AltaController(ClinicaService service) {
        this.service = service;
    }

    /**
     * Inicializa el selector de especies y configura el filtro numérico en el campo de teléfono.
     *
     * @param location ubicación utilizada para resolver rutas relativas del objeto raíz, o {@code null}
     * @param resources recursos utilizados para localizar el objeto raíz, o {@code null}
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        choiceEspecie.getItems().addAll(ClinicaService.ESPECIES);

        txtTelefono.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                txtTelefono.setText(newValue.replaceAll("\\D", ""));
            }
        });
    }

    /**
     * Valida los datos introducidos, crea la mascota en el servicio y regresa a la vista principal.
     *
     * @param actionEvent evento disparado al pulsar el botón de guardar
     */
    @FXML
    public void guardar(ActionEvent actionEvent) {
        String nombre = txtNombre.getText().trim();
        String especie = choiceEspecie.getValue();
        String dueno = txtDueno.getText().trim();
        String telefono = txtTelefono.getText().trim();

        if (nombre.isEmpty() || especie == null || dueno.isEmpty()) {
            aviso("Nombre, especie y dueño son obligatorios");
            return;
        }
        if (!telefono.matches("\\d*")) {
            aviso("El teléfono solo puede contener números");
            return;
        }

        service.crearMascota(nombre, especie, dateNacimiento.getValue(), dueno,
                telefono.isEmpty() ? null : telefono);
        SceneNavigator.navigateToInjection("main-view.fxml", "Clínica Veterinaria");
    }

    /**
     * Vuelve a la ventana principal sin guardar cambios.
     *
     * @param actionEvent evento disparado al pulsar el botón de volver
     */
    @FXML
    public void volver(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Clínica Veterinaria");
    }

    /**
     * Muestra una ventana de advertencia modal con el mensaje indicado.
     *
     * @param mensaje texto de aviso mostrado al usuario
     */
    private void aviso(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}