package org.example.examendesarrollodeinterfaces.controllers;

import org.example.examendesarrollodeinterfaces.classes.AppContext;
import org.example.examendesarrollodeinterfaces.classes.SceneNavigator;
import org.example.examendesarrollodeinterfaces.models.Mascota;
import org.example.examendesarrollodeinterfaces.service.ClinicaService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    private static final String TODAS = "Todas";

    @FXML
    private TextField txtBusqueda;
    @FXML
    private ChoiceBox<String> choiceEspecie;
    @FXML
    private TableView<Mascota> table;
    @FXML
    private TableColumn<Mascota, String> cNombre;
    @FXML
    private TableColumn<Mascota, String> cEspecie;
    @FXML
    private TableColumn<Mascota, String> cDueno;
    @FXML
    private FlowPane panelEspecies;
    @FXML
    private Label lblTotalFacturado;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnFicha;

    private final ClinicaService service;
    private FilteredList<Mascota> filtradas;

    public MainController(ClinicaService service) {
        this.service = service;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cNombre.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getNombre()));
        cEspecie.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getEspecie()));
        cDueno.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getNombreDueno()));

        choiceEspecie.getItems().add(TODAS);
        choiceEspecie.getItems().addAll(ClinicaService.ESPECIES);
        choiceEspecie.setValue(TODAS);

        filtradas = new FilteredList<>(service.getMascotas(), mascota -> true);
        table.setItems(filtradas);

        txtBusqueda.textProperty().addListener((observable, oldValue, newValue) -> filtrar());
        choiceEspecie.valueProperty().addListener((observable, oldValue, newValue) -> filtrar());

        btnEliminar.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());
        btnFicha.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());

        table.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && table.getSelectionModel().getSelectedItem() != null) {
                abrirFicha();
            }
        });

        actualizarResumen();
    }

    private void filtrar() {
        String texto = txtBusqueda.getText().trim().toLowerCase();
        String especie = choiceEspecie.getValue();
        filtradas.setPredicate(mascota ->
                mascota.getNombre().toLowerCase().contains(texto)
                        && (TODAS.equals(especie) || mascota.getEspecie().equals(especie)));
    }

    private void actualizarResumen() {
        panelEspecies.getChildren().clear();
        for (String especie : ClinicaService.ESPECIES) {
            Label chip = new Label(especie + ": " + service.contarPorEspecie(especie));
            chip.getStyleClass().add("chip");
            panelEspecies.getChildren().add(chip);
        }
        lblTotalFacturado.setText(String.format("Total facturado: %.2f €", service.totalFacturado()));
    }

    private void abrirFicha() {
        AppContext.getInstance().put("mascota", table.getSelectionModel().getSelectedItem());
        SceneNavigator.navigateToInjection("ficha-view.fxml", "Ficha de mascota");
    }

    @FXML
    public void verFicha(ActionEvent actionEvent) {
        abrirFicha();
    }

    @FXML
    public void nuevaMascota(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("alta-view.fxml", "Alta de mascota");
    }

    @FXML
    public void eliminar(ActionEvent actionEvent) {
        Mascota seleccionada = table.getSelectionModel().getSelectedItem();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Eliminar mascota");
        alert.setHeaderText("¿Eliminar a " + seleccionada.getNombre() + "?");
        alert.setContentText("Se borrarán también todas sus visitas.");
        alert.showAndWait()
                .filter(boton -> boton == ButtonType.OK)
                .ifPresent(boton -> {
                    service.eliminarMascota(seleccionada);
                    actualizarResumen();
                });
    }
}
