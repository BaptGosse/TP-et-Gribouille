package iut.gon.gribouille.controleurs;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;

import java.net.URL;
import java.util.ResourceBundle;

public class MenusController implements Initializable {

    @FXML
    public ToggleGroup outils;

    @FXML
    public ToggleGroup epaisseur;
    @FXML
    public RadioMenuItem starsmash;
    @FXML
    public RadioMenuItem pencil;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        outils.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
           if(newValue != null){
               RadioMenuItem o = (RadioMenuItem) newValue;
               if(o.equals(pencil)){
                   controleur.onCrayon();
               }
               else if(o.equals(starsmash)){
                   controleur.onEtoile();
               }
           }
        });

        epaisseur.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue != null){
                RadioMenuItem o = (RadioMenuItem) newValue;
                controleur.setEpaisseur(Integer.parseInt(o.getText()));
            }
        });
    }

    @FXML
    public void onQuitte() {
        if(controleur.onQuitter()){
            Platform.exit();
        }
    }
}
