package iut.gon.gribouille;

import iut.gon.gribouille.modele.Dessin;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class GribouilleApplication extends Application {

    private double prevX;
    private double prevY;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GribouilleApplication.class.getResource("CadreGribouille.fxml"));
        Dessin dessin = new Dessin();
        GribouilleController controller = new GribouilleController(dessin);
        fxmlLoader.setController(controller);
        Scene scene = new Scene(fxmlLoader.load());

        fermerFenetre(stage);

        stage.titleProperty().bind(dessin.nomDuFichierProperty());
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