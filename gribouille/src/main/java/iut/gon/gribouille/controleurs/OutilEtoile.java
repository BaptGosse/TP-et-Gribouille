package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Etoile;
import javafx.scene.input.MouseEvent;

public class OutilEtoile extends Outil{

    private Etoile etoile;
    private double x,y;

    public OutilEtoile(Controleur controleur) {
        super(controleur);
    }

    public void onMousePressed(MouseEvent mousePressedEvent) {
        etoile = new Etoile(controleur.epaisseur.get(), "black", mousePressedEvent.getX(), mousePressedEvent.getY());
        controleur.dessinController.setEpaisseur(controleur.epaisseur.get());
        controleur.dessin.addFigure(etoile);
        x = mousePressedEvent.getX();
        y = mousePressedEvent.getY();
    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {
        controleur.dessinController.trace(x, y, mouseDraggedEvent.getX(), mouseDraggedEvent.getY());
        etoile.addPoint(mouseDraggedEvent.getX(), mouseDraggedEvent.getY());
    }
}
