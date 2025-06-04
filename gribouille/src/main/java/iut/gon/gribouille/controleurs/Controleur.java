package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.Dialogues;
import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import javafx.application.Platform;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class Controleur implements Initializable {

    public final Dessin dessin;

    public final SimpleDoubleProperty precX = new SimpleDoubleProperty(0);
    public final SimpleDoubleProperty precY = new SimpleDoubleProperty(0);

    public Figure currentFigure;

    public final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<>(Color.BLACK);
    public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);

    @FXML public DessinControleur dessinController;
    @FXML public CouleursControleur couleursController;
    @FXML public StatutControleur statutController;
    @FXML public MenusControleur menusController;

    public Controleur(Dessin dessin) {
        this.dessin = dessin;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        dessinController.setControleur(this);
        couleursController.setControleur(this);
        statutController.setControleur(this);
        menusController.setControleur(this);
    }

    public boolean onQuitter(){
        if(Dialogues.confirmation()){
            return true;
        }
        return false;
    }
}
