package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class StatutController implements Initializable {

    @FXML
    public Label grib_footer_tool;

    @FXML
    public Label grib_footer_x;

    @FXML
    public Label grib_footer_y;

    @FXML
    public Label grib_footer_thickness;

    @FXML
    public Label grib_footer_color;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
