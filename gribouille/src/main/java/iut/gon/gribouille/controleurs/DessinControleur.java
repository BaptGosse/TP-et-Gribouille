package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;

public class DessinControleur {

    @FXML
    public Canvas grib_grid_canvas;

    @FXML
    public Pane grib_grid_pane;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }
}
