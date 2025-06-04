package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.Dialogues;
import iut.gon.gribouille.modele.Dessin;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class Controleur implements Initializable {

    public final Dessin dessin;

    public final SimpleDoubleProperty precX = new SimpleDoubleProperty(0);
    public final SimpleDoubleProperty precY = new SimpleDoubleProperty(0);

    public final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<>(Color.BLACK);
    public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);

    @FXML public DessinController dessinController;
    @FXML public CouleursController couleursController;
    @FXML public StatutController statutController;
    @FXML public MenusController menusController;

    private Outil outil = new OutilCrayon(this);

    public Controleur(Dessin dessin) {
        this.dessin = dessin;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        dessinController.setControleur(this);
        couleursController.setControleur(this);
        statutController.setControleur(this);
        menusController.setControleur(this);

        statutController.grib_footer_x.textProperty().bind(precX.asString("%.0f"));
        statutController.grib_footer_y.textProperty().bind(precY.asString("%.0f"));
        statutController.grib_footer_thickness.textProperty().bind(epaisseur.asString());

        menusController.pencil.setSelected(true);
        menusController.epaisseur.getToggles().get(0).setSelected(true);
    }

    public boolean onQuitter(){
        if(Dialogues.confirmation()){
            return true;
        }
        return false;
    }

    public void onMousePressed(MouseEvent mousePressedEvent) {
        precX.set(mousePressedEvent.getX());
        precY.set(mousePressedEvent.getY());
        outil.onMousePressed(mousePressedEvent);
    }

    public void onMouseMoved(MouseEvent mouseMovedEvent) {
        precX.set(mouseMovedEvent.getX());
        precY.set(mouseMovedEvent.getY());
    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {
        outil.onMouseDragged(mouseDraggedEvent);
        precX.set(mouseDraggedEvent.getX());
        precY.set(mouseDraggedEvent.getY());
    }

    public void onEtoile(){
        outil = new OutilEtoile(this);
        statutController.grib_footer_tool.textProperty().set("Outil : Étoile");
    }

    public void onCrayon(){
        outil = new OutilCrayon(this);
        statutController.grib_footer_tool.textProperty().set("Outil : Crayon");
    }

    public void setEpaisseur(int epaisseur){
        this.epaisseur.set(epaisseur);
    }

    public void setCouleur(Color color){
        this.couleur.set(color);
    }
}
