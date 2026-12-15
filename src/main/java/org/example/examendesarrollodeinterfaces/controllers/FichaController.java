package org.example.examendesarrollodeinterfaces.controllers;

import org.example.examendesarrollodeinterfaces.classes.AppContext;
import org.example.examendesarrollodeinterfaces.classes.SceneNavigator;
import org.example.examendesarrollodeinterfaces.models.Mascota;
import org.example.examendesarrollodeinterfaces.models.Visita;
import org.example.examendesarrollodeinterfaces.service.ClinicaService;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class FichaController implements Initializable {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblEspecie;
    @FXML
    private Label lblNacimiento;
    @FXML
    private Label lblDueno;
    @FXML
    private Label lblTelefono;
    @FXML
    private Label lblUltimaVisita;
    @FXML
    private Label lblNumVisitas;
    @FXML
    private Label lblCosteTotal;
    @FXML
    private TableView<Visita> tablaVisitas;
    @FXML
    private TableColumn<Visita, String> cFecha;
    @FXML
    private TableColumn<Visita, String> cMotivo;
    @FXML
    private TableColumn<Visita, String> cImporte;
    @FXML
    private DatePicker dateVisita;
    @FXML
    private TextField txtMotivo;
    @FXML
    private TextField txtImporte;

    private final ClinicaService service;
    private Mascota mascota;

    public FichaController(ClinicaService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        mascota = (Mascota) AppContext.getInstance().get("mascota");

        lblTitulo.setText("Ficha de " + mascota.getNombre());
        lblEspecie.setText(mascota.getEspecie());
        lblNacimiento.setText(fecha(mascota.getFechaNacimiento()));
        lblDueno.setText(mascota.getNombreDueno());
        lblTelefono.setText(mascota.getTelefonoDueno() == null ? "—" : mascota.getTelefonoDueno());

        cFecha.setCellValueFactory(row -> new SimpleStringProperty(fecha(row.getValue().getFecha())));
        cMotivo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMotivo()));
        cImporte.setCellValueFactory(row -> new SimpleStringProperty(String.format("%.2f €", row.getValue().getImporte())));
        tablaVisitas.setItems(mascota.getVisitas());

        dateVisita.setValue(LocalDate.now());
        mostrarTotales();
    }

    private String fecha(LocalDate fecha) {
        return fecha == null ? "—" : fecha.format(FORMATO);
    }

    private void mostrarTotales() {
        lblUltimaVisita.setText(fecha(mascota.getUltimaVisita()));
        lblNumVisitas.setText("Visitas: " + mascota.getNumeroVisitas());
        lblCosteTotal.setText(String.format("Coste total: %.2f €", mascota.getCosteTotal()));
    }

    @FXML
    public void registrarVisita(ActionEvent actionEvent) {
        LocalDate fecha = dateVisita.getValue();
        String motivo = txtMotivo.getText().trim();
        double importe;

        if (fecha == null || motivo.isEmpty()) {
            aviso("La fecha y el motivo son obligatorios");
            return;
        }
        try {
            importe = Double.parseDouble(txtImporte.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            aviso("El importe debe ser un número");
            return;
        }
        if (importe < 0) {
            aviso("El importe no puede ser negativo");
            return;
        }

        service.registrarVisita(mascota, fecha, motivo, importe);
        txtMotivo.clear();
        txtImporte.clear();
        dateVisita.setValue(LocalDate.now());
        mostrarTotales();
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
