package iut.gon.gribouille.controleurs;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ToggleGroup;

import java.awt.event.ActionEvent;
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

    }

    @FXML
    public void onQuitte() {
        if(controleur.onQuitter()){
            Platform.exit();
        }
    }
}
