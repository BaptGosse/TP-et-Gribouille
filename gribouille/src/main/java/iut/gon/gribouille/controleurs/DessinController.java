package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Etoile;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Point;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class DessinController implements Initializable {

    @FXML
    public Canvas grib_grid_canvas;

    @FXML
    public Pane grib_grid_pane;

    public Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        grib_grid_canvas.widthProperty().bind(grib_grid_pane.widthProperty());
        grib_grid_canvas.heightProperty().bind(grib_grid_pane.heightProperty());

        grib_grid_canvas.widthProperty().addListener((observable, oldValue, newValue) -> redessinerTout());
        grib_grid_canvas.heightProperty().addListener((observable, oldValue, newValue) -> redessinerTout());
    }

    public void efface(){
        grib_grid_canvas.getGraphicsContext2D().clearRect(0, 0, grib_grid_canvas.getWidth(), grib_grid_canvas.getHeight());
    }

    public void trace(double x1, double y1, double x2, double y2){
        trace(x1, y1, x2, y2,
              String.format("#%02X%02X%02X",
                  (int)(controleur.couleur.get().getRed() * 255),
                  (int)(controleur.couleur.get().getGreen() * 255),
                  (int)(controleur.couleur.get().getBlue() * 255)),
              controleur.epaisseur.get());
    }

    public void trace(double x1, double y1, double x2, double y2, String couleur, int epaisseur){
        var gc = grib_grid_canvas.getGraphicsContext2D();
        gc.setStroke(Color.web(couleur));
        gc.setLineWidth(epaisseur);
        gc.strokeLine(x1, y1, x2, y2);
    }

    public void redessinerTout() {
        efface();
        for(Figure figure : controleur.dessin.getFigures()) {
            if(figure instanceof Trace) {
                dessinerTrace((Trace) figure);
            }
            else if(figure instanceof Etoile) {
                dessinerEtoile((Etoile) figure);
            }
        }
    }

    private void dessinerTrace(Trace trace) {
        for (int i = 0; i < trace.getPoints().size() - 1; i++) {
            trace(trace.getPoints().get(i).getX(), trace.getPoints().get(i).getY(),
                  trace.getPoints().get(i + 1).getX(), trace.getPoints().get(i + 1).getY(),
                  trace.getCouleur(), trace.getEpaisseur());
        }
    }

    private void dessinerEtoile(Etoile etoile) {
        if (etoile.getRayon() <= 0) return;

        double centreX = etoile.getCentre().getX();
        double centreY = etoile.getCentre().getY();
        double rayonExt = etoile.getRayon();
        double rayonInt = rayonExt / 2.5;
        int branches = etoile.getNombreBranches();

        var gc = grib_grid_canvas.getGraphicsContext2D();
        gc.setStroke(Color.web(etoile.getCouleur()));
        gc.setLineWidth(etoile.getEpaisseur());

        // Calculer les points de l'étoile
        double[] xPoints = new double[branches * 2];
        double[] yPoints = new double[branches * 2];

        for (int i = 0; i < branches * 2; i++) {
            double angle = Math.toRadians(-90 + i * 360.0 / (branches * 2));
            double rayon = (i % 2 == 0) ? rayonExt : rayonInt;
            xPoints[i] = centreX + rayon * Math.cos(angle);
            yPoints[i] = centreY + rayon * Math.sin(angle);
        }

        // Dessiner les lignes de l'étoile
        for (int i = 0; i < branches * 2; i++) {
            int next = (i + 1) % (branches * 2);
            gc.strokeLine(xPoints[i], yPoints[i], xPoints[next], yPoints[next]);
        }
    }

    public void onMousePressed(MouseEvent mousePressedEvent) {
        controleur.onMousePressed(mousePressedEvent);
    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {
        controleur.onMouseDragged(mouseDraggedEvent);
    }

    public void onMouseMoved(MouseEvent mouseMovedEvent) {
        controleur.onMouseMoved(mouseMovedEvent);
    }
}
