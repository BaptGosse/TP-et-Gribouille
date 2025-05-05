package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.modele.Dessin;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class GribouilleApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GribouilleApplication.class.getResource("Gribouille.fxml"));
        Dessin dessin = new Dessin();
        Controleur controller = new Controleur(dessin);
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