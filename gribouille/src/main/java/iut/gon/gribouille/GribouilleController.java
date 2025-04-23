package iut.gon.gribouille;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Point;
import iut.gon.gribouille.modele.Trace;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.scene.shape.Rectangle;

import java.net.URL;
import java.util.ResourceBundle;

public class GribouilleController implements Initializable {

    @FXML
    private Rectangle grib_aqua;

    @FXML
    private Rectangle grib_black;

    @FXML
    private Rectangle grib_blue;

    @FXML
    private TilePane grib_color;

    @FXML
    private ColorPicker grib_color_selector;

    @FXML
    private Label grib_footer_tool;

    @FXML
    private Label grib_footer_x;

    @FXML
    private Label grib_footer_y;

    @FXML
    private Rectangle grib_green;

    @FXML
    private Canvas grib_grid_canvas;

    @FXML
    private Pane grib_grid_pane;

    @FXML
    private Rectangle grib_pink;

    @FXML
    private Rectangle grib_red;

    @FXML
    private Rectangle grib_white;

    @FXML
    private Rectangle grib_yellow;

    @FXML
    private ToggleGroup outils;

    @FXML
    private ToggleGroup epaisseur;

    private Dessin dessin;

    private SimpleDoubleProperty prevX = new SimpleDoubleProperty(0);
    private SimpleDoubleProperty prevY = new SimpleDoubleProperty(0);

    private Trace trace;

    public GribouilleController(Dessin dessin) {
        this.dessin = dessin;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        grib_grid_canvas.widthProperty().bind(grib_grid_pane.widthProperty());
        grib_grid_canvas.heightProperty().bind(grib_grid_pane.heightProperty());

        grib_footer_x.textProperty().bind(prevX.asString("%.0f"));
        grib_footer_y.textProperty().bind(prevY.asString("%.0f"));

        grib_grid_canvas.widthProperty().addListener((observable, oldValue, newValue) -> {
            for(Figure figure : dessin.getFigures()) {
                for(int i = 0; i < figure.getPoints().size()-1; i++){
                    grib_grid_canvas.getGraphicsContext2D().strokeLine(figure.getPoints().get(i).getX(), figure.getPoints().get(i).getY(), figure.getPoints().get(i+1).getX(), figure.getPoints().get(i+1).getY());
                }
            }
        });

        grib_grid_canvas.heightProperty().addListener((observable, oldValue, newValue) -> {
            for(Figure figure : dessin.getFigures()) {
                for(int i = 0; i < figure.getPoints().size()-1; i++){
                    grib_grid_canvas.getGraphicsContext2D().strokeLine(figure.getPoints().get(i).getX(), figure.getPoints().get(i).getY(), figure.getPoints().get(i+1).getX(), figure.getPoints().get(i+1).getY());
                }
            }
        });
    }

    public void onMousePressed(MouseEvent mousePressedEvent) {
        prevX.set(mousePressedEvent.getX());
        prevY.set(mousePressedEvent.getY());
        trace = new Trace(3, "black", prevX.get(), prevY.get());
        dessin.addFigure(trace);
    }

    public void onMouseMoved(MouseEvent mouseMovedEvent) {
        prevX.set(mouseMovedEvent.getX());
        prevY.set(mouseMovedEvent.getY());
    }

    public void onMouseDragged(MouseEvent mouseDraggedEvent) {
        grib_grid_canvas.getGraphicsContext2D().strokeLine(prevX.get(), prevY.get(), mouseDraggedEvent.getX(), mouseDraggedEvent.getY());
        trace.addPoint(new Point(mouseDraggedEvent.getX(), mouseDraggedEvent.getY()));
        prevX.set(mouseDraggedEvent.getX());
        prevY.set(mouseDraggedEvent.getY());
    }
}
