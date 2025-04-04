package iut.gon.gribouille;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("CadreGribouille.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        fermerFenetre(stage);

        stage.setTitle("");
        stage.setScene(scene);
        stage.show();
    }

    private void fermerFenetre(Stage stage) {
        stage.setOnCloseRequest(event -> {
            boolean confirmationResult = Dialogues.confirmation();
            if (confirmationResult) {
                Platform.exit();
            } else {
                event.consume();
            }
        });
    }

    public static void main(String[] args) {
        launch();
    }
}