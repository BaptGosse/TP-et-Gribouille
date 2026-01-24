package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Etoile;
import javafx.scene.input.MouseEvent;

public class OutilEtoile extends Outil{

    private Etoile etoile;

    public OutilEtoile(Controleur controleur) {
        super(controleur);
    }

    public void onMousePressed(MouseEvent mousePressedEvent) {
        String couleurString = String.format("#%02X%02X%02X",
                (int)(controleur.couleur.get().getRed() * 255),
                (int)(controleur.couleur.get().getGreen() * 255),
                (int)(controleur.couleur.get().getBlue() * 255));
        etoile = new Etoile(controleur.epaisseur.get(), couleurString, mousePressedEvent.getX(), mousePressedEvent.getY());
        controleur.dessin.addFigure(etoile);
    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {
        // Calculer le rayon (distance entre le centre et la position actuelle)
        double dx = mouseDraggedEvent.getX() - etoile.getCentre().getX();
        double dy = mouseDraggedEvent.getY() - etoile.getCentre().getY();
        double rayon = Math.sqrt(dx * dx + dy * dy);

        etoile.setRayon(rayon);

        // Redessiner tout pour montrer l'étoile en temps réel
        controleur.dessinController.redessinerTout();
    }
}
