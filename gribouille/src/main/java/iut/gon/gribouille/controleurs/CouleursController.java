package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.TilePane;
import javafx.scene.shape.Rectangle;

import java.net.URL;
import java.util.ResourceBundle;

public class CouleursController implements Initializable {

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
        grib_red.setOnMouseClicked(e -> controleur.couleur.set(javafx.scene.paint.Color.web("#ff1f1f")));
        grib_green.setOnMouseClicked(e -> controleur.couleur.set(javafx.scene.paint.Color.web("#2fff21")));
        grib_blue.setOnMouseClicked(e -> controleur.couleur.set(javafx.scene.paint.Color.web("#3421ff")));
        grib_aqua.setOnMouseClicked(e -> controleur.couleur.set(javafx.scene.paint.Color.web("#21edff")));
        grib_pink.setOnMouseClicked(e -> controleur.couleur.set(javafx.scene.paint.Color.web("#ff21cd")));
        grib_yellow.setOnMouseClicked(e -> controleur.couleur.set(javafx.scene.paint.Color.web("#faff21")));
        grib_black.setOnMouseClicked(e -> controleur.couleur.set(javafx.scene.paint.Color.BLACK));
        grib_white.setOnMouseClicked(e -> controleur.couleur.set(javafx.scene.paint.Color.WHITE));

        grib_color_selector.setOnAction(e -> controleur.couleur.set(grib_color_selector.getValue()));
    }
}
