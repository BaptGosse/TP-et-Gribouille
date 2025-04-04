package iut.gon.gribouille;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private double prevX;
    private double prevY;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("CadreGribouille.fxml"));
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

        Pane pane = (Pane) dessin.getParent();
        pane.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
            if(event.getButton() == MouseButton.SECONDARY) {
                Circle circle = new Circle(event.getX(), event.getY(), 5);
                circle.setMouseTransparent(true);
                pane.getChildren().add(circle);
            }
        });
    }

    public static void main(String[] args) {
        launch();
    }
}