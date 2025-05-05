package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class StatutControleur {

    @FXML
    public Label grib_footer_tool;

    @FXML
    public Label grib_footer_x;

    @FXML
    public Label grib_footer_y;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }
}
