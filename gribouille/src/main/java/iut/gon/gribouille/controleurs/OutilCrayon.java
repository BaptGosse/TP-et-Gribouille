package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilCrayon extends Outil {

    private Trace trace;

    public OutilCrayon(Controleur controleur) {
        super(controleur);
    }

    public void onMousePressed(MouseEvent mousePressedEvent) {
        String couleurString = String.format("#%02X%02X%02X",
                (int)(controleur.couleur.get().getRed() * 255),
                (int)(controleur.couleur.get().getGreen() * 255),
                (int)(controleur.couleur.get().getBlue() * 255));
        trace = new Trace(controleur.epaisseur.get(), couleurString, mousePressedEvent.getX(), mousePressedEvent.getY());
        controleur.dessin.addFigure(trace);
    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {
        controleur.dessinController.trace(controleur.precX.get(), controleur.precY.get(), mouseDraggedEvent.getX(), mouseDraggedEvent.getY());
        trace.addPoint(mouseDraggedEvent.getX(), mouseDraggedEvent.getY());
    }
}
