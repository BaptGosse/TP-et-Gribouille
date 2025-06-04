package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.TilePane;
import javafx.scene.shape.Rectangle;

import java.net.URL;
import java.util.ResourceBundle;

public class CouleursControleur implements Initializable {

    @FXML
    public Rectangle grib_aqua;

    @FXML
    public Rectangle grib_black;

    @FXML
    public Rectangle grib_blue;

    @FXML
    public Rectangle grib_pink;

    @FXML
    public Rectangle grib_red;

    @FXML
    public Rectangle grib_white;

    @FXML
    public Rectangle grib_yellow;

    @FXML
    public Rectangle grib_green;

    @FXML
    public TilePane grib_color;

    @FXML
    public ColorPicker grib_color_selector;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
