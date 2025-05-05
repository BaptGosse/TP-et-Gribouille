package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.ToggleGroup;

public class MenusControleur {

    @FXML
    public ToggleGroup outils;

    @FXML
    public ToggleGroup epaisseur;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

}
