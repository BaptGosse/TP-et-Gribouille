package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilCrayon extends Outil {

    private Trace trace;

    public OutilCrayon(Controleur controleur) {
        super(controleur);
    }

    public void onMousePressed(MouseEvent mousePressedEvent) {
        trace = new Trace(controleur.epaisseur.get(), "black", mousePressedEvent.getX(), mousePressedEvent.getY());
        controleur.dessinController.setEpaisseur(controleur.epaisseur.get());
        controleur.dessin.addFigure(trace);
    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {
        controleur.dessinController.trace(controleur.precX.get(), controleur.precY.get(), mouseDraggedEvent.getX(), mouseDraggedEvent.getY());
        trace.addPoint(mouseDraggedEvent.getX(), mouseDraggedEvent.getY());
    }
}
