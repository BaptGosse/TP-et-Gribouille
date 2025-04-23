package iut.gon.gribouille;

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
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        fermerFenetre(stage);
        dessineCanva(scene);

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

    private void dessineCanva(Scene scene){
        Canvas dessin = (Canvas) scene.lookup("Canvas");

        dessin.addEventHandler(MouseEvent.MOUSE_PRESSED, pressedEvent -> {
            prevX = pressedEvent.getX();
            prevY = pressedEvent.getY();
        });

        dessin.addEventHandler(MouseEvent.MOUSE_DRAGGED, draggedEvent -> {
            dessin.getGraphicsContext2D().strokeLine(prevX, prevY, draggedEvent.getX(), draggedEvent.getY());
            prevX = draggedEvent.getX();
            prevY = draggedEvent.getY();
        });
    }

    public static void main(String[] args) {
        launch();
    }
}