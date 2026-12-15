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

public class AltaController implements Initializable {

    @FXML
    private TextField txtNombre;
    @FXML
    private ChoiceBox<String> choiceEspecie;
    @FXML
    private DatePicker dateNacimiento;
    @FXML
    private TextField txtDueno;
    @FXML
    private TextField txtTelefono;

    private final ClinicaService service;

    public AltaController(ClinicaService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        choiceEspecie.getItems().addAll(ClinicaService.ESPECIES);

        txtTelefono.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                txtTelefono.setText(newValue.replaceAll("\\D", ""));
            }
        });
    }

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

    @FXML
    public void volver(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Clínica Veterinaria");
    }

    private void aviso(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}