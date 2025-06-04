package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ColorPicker;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.w3c.dom.css.Rect;

import java.net.URL;
import java.util.ResourceBundle;

public class CouleursController implements Initializable {

    @FXML
    public Rectangle grib_aqua;

    @FXML
    public Rectangle grib_black;

    @FXML
    public Rectangle grib_blue;

    @FXML
    public Rectangle grib_pink;

    @FXML
    public Rectangle grib_red;

    @FXML
    public Rectangle grib_white;

    @FXML
    public Rectangle grib_yellow;

    @FXML
    public Rectangle grib_green;

    @FXML
    public TilePane grib_color;

    @FXML
    public ColorPicker grib_color_selector;
    @FXML
    public VBox grib_vbox;

    public Controleur controleur;
    private Rectangle lastSelected;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        grib_vbox.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseClickEvent -> {
            if(mouseClickEvent.getTarget() instanceof Rectangle){
                Rectangle rectangle = (Rectangle) mouseClickEvent.getTarget();
                if(lastSelected != null){
                    lastSelected.arcWidthProperty().set(5.0);
                    lastSelected.arcHeightProperty().set(5.0);
                    lastSelected.strokeWidthProperty().set(1.0);
                }
                lastSelected = rectangle;
                rectangle.arcWidthProperty().set(10.0);
                rectangle.arcHeightProperty().set(10.0);
                rectangle.strokeWidthProperty().set(5.0);
                switch (rectangle.getId()){
                    case "grib_aqua":
                        controleur.setCouleur(Color.AQUA);
                        break;
                    case "grib_black":
                        controleur.setCouleur(Color.BLACK);
                        break;
                    case "grib_blue":
                        controleur.setCouleur(Color.BLUE);
                        break;
                    case "grib_pink":
                        controleur.setCouleur(Color.PINK);
                        break;
                    case "grib_red":
                        controleur.setCouleur(Color.RED);
                        break;
                    case "grib_green":
                        controleur.setCouleur(Color.LIME);
                        break;
                    case "grib_yellow":
                        controleur.setCouleur(Color.YELLOW);
                        break;
                    case "grib_white":
                        controleur.setCouleur(Color.WHITE);
                        break;
                }
            }
        });
    }
}
