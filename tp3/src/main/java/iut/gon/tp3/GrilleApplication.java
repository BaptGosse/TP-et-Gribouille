package iut.gon.tp3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class GrilleApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GrilleApplication.class.getResource("grille.fxml"));
        GrilleModel grilleModel = new GrilleModel();
        GrilleController grilleController = new GrilleController(grilleModel);
        fxmlLoader.setController(grilleController);
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

        stage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getText()) {
                case "1" : grilleModel.setString(2, 0, "Touche"); break;
                case "2" : grilleModel.setString(2, 1, "Touche"); break;
                case "3" : grilleModel.setString(2, 2, "Touche"); break;
                case "4" : grilleModel.setString(1, 0, "Touche"); break;
                case "5" : grilleModel.setString(1, 1, "Touche"); break;
                case "6" : grilleModel.setString(1, 2, "Touche"); break;
                case "7" : grilleModel.setString(0, 0, "Touche"); break;
                case "8" : grilleModel.setString(0, 1, "Touche"); break;
                case "9" : grilleModel.setString(0, 2, "Touche"); break;
            }
        });
    }

    public static void main(String[] args) {
        launch();
    }
}