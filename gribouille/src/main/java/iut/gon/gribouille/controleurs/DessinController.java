package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Etoile;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Point;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.ResourceBundle;

public class DessinController implements Initializable {

    @FXML
    public Canvas grib_grid_canvas;

    @FXML
    public Pane grib_grid_pane;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        grib_grid_canvas.widthProperty().bind(grib_grid_pane.widthProperty());
        grib_grid_canvas.heightProperty().bind(grib_grid_pane.heightProperty());

        grib_grid_canvas.widthProperty().addListener((observable, oldValue, newValue) -> {
            for(Figure figure : controleur.dessin.getFigures()) {
                if(figure instanceof Trace) {
                    for (int i = 0; i < figure.getPoints().size() - 1; i++) {
                        trace(figure.getPoints().get(i).getX(), figure.getPoints().get(i).getY(), figure.getPoints().get(i + 1).getX(), figure.getPoints().get(i + 1).getY());
                    }
                }
                else if(figure instanceof Etoile) {
                    for (Point point : figure.getPoints()) {
                        trace(((Etoile) figure).getCentre().getX(),((Etoile) figure).getCentre().getY(), point.getX(), point.getY());
                    }
                }
            }
        });

        grib_grid_canvas.heightProperty().addListener((observable, oldValue, newValue) -> {
            for(Figure figure : controleur.dessin.getFigures()) {
                if(figure instanceof Trace) {
                    for (int i = 0; i < figure.getPoints().size() - 1; i++) {
                        trace(figure.getPoints().get(i).getX(), figure.getPoints().get(i).getY(), figure.getPoints().get(i + 1).getX(), figure.getPoints().get(i + 1).getY());
                    }
                }
                else if(figure instanceof Etoile) {
                    for (Point point : figure.getPoints()) {
                        trace(((Etoile) figure).getCentre().getX(),((Etoile) figure).getCentre().getY(), point.getX(), point.getY());
                    }
                }
            }
        });
    }

    public void efface(){
        grib_grid_canvas.getGraphicsContext2D().clearRect(0, 0, grib_grid_canvas.getWidth(), grib_grid_canvas.getHeight());
    }

    public void trace(double x1, double y1, double x2, double y2){
        grib_grid_canvas.getGraphicsContext2D().strokeLine(x1, y1, x2, y2);
    }

    public void onMousePressed(MouseEvent mousePressedEvent) {
        controleur.onMousePressed(mousePressedEvent);
    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {
        controleur.onMouseDragged(mouseDraggedEvent);
    }

    public void onMouseMoved(MouseEvent mouseMovedEvent) {
        controleur.onMouseMoved(mouseMovedEvent);
    }
}
