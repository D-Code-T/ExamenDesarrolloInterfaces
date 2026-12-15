package org.example.examendesarrollodeinterfaces;

import org.example.examendesarrollodeinterfaces.classes.SceneNavigator;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class AppG1 extends Application {

    @Override
    public void start(Stage stage) {
        stage.getIcons().add(new Image(AppG1.class.getResourceAsStream("img/logo.png")));
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateToInjection("main-view.fxml", "Clínica Veterinaria");
        stage.show();
    }
}
