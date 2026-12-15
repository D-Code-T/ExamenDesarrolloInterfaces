package org.example.examendesarrollodeinterfaces.classes;

import org.example.examendesarrollodeinterfaces.AppG1;
import org.example.examendesarrollodeinterfaces.controllers.AltaController;
import org.example.examendesarrollodeinterfaces.controllers.FichaController;
import org.example.examendesarrollodeinterfaces.controllers.MainController;
import org.example.examendesarrollodeinterfaces.service.ClinicaService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Gestiona la navegación entre vistas FXML y la inyección del servicio compartido en los controladores.
 */
public class SceneNavigator {

    /**
     * Escenario principal sobre el que se cargan las escenas de la aplicación.
     */
    private static Stage stage;

    /**
     * Instancia compartida del servicio de clínica inyectada a cada controlador.
     */
    private static final ClinicaService service = new ClinicaService();

    /**
     * Establece el {@link Stage} principal utilizado para cambiar de escena.
     *
     * @param stage escenario principal de la aplicación
     */
    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
    }

    /**
     * Carga la vista FXML indicada, instancia su controlador inyectando {@link ClinicaService}
     * y actualiza el título y la escena del escenario principal.
     *
     * @param fxml nombre del archivo FXML dentro de la carpeta {@code views/}
     * @param title título que se asignará a la ventana
     * @throws IllegalArgumentException si el nombre de vista FXML no está soportado
     * @throws RuntimeException si ocurre un error de entrada/salida al cargar el FXML
     */
    public static void navigateToInjection(String fxml, String title) {
        FXMLLoader fxmlLoader = new FXMLLoader(AppG1.class.getResource("views/" + fxml));

        fxmlLoader.setControllerFactory(type -> {
            switch (fxml) {
                case "main-view.fxml":  return new MainController(service);
                case "alta-view.fxml":  return new AltaController(service);
                case "ficha-view.fxml": return new FichaController(service);
            }
            throw new IllegalArgumentException("Vista no soportada: " + fxml);
        });

        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle(title);
            stage.setScene(scene);
            stage.sizeToScene();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}