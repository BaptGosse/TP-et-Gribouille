package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Figure;
import javafx.scene.input.MouseEvent;

public abstract class Outil {

    protected Controleur controleur;
    protected Figure currentFigure;

    public Outil(Controleur controleur) {
        this.controleur = controleur;
    }

    public void onMousePressed(MouseEvent mousePressedEvent) {

    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {

    }
}
