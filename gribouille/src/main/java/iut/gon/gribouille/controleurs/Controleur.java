package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.Dialogues;
import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Trace;
import javafx.application.Platform;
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

    public Figure currentFigure;
    private Trace trace;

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

        statutController.grib_footer_x.textProperty().bind(precX.asString("%.0f"));
        statutController.grib_footer_y.textProperty().bind(precY.asString("%.0f"));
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
        trace = new Trace(3, "black", mousePressedEvent.getX(), mousePressedEvent.getY());
        dessin.addFigure(trace);
    }

    public void onMouseMoved(MouseEvent mouseMovedEvent) {
        precX.set(mouseMovedEvent.getX());
        precY.set(mouseMovedEvent.getY());
    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {
        dessinController.trace(precX.get(), precY.get(), mouseDraggedEvent.getX(), mouseDraggedEvent.getY());
        trace.addPoint(mouseDraggedEvent.getX(), mouseDraggedEvent.getY());
        precX.set(mouseDraggedEvent.getX());
        precY.set(mouseDraggedEvent.getY());
    }
}
