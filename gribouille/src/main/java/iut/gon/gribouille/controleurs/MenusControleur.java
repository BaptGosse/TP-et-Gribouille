package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ToggleGroup;

import java.net.URL;
import java.util.ResourceBundle;

public class MenusControleur implements Initializable {

    @FXML
    public ToggleGroup outils;

    @FXML
    public ToggleGroup epaisseur;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("MenusControleur");
    }
}
