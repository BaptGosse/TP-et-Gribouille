package fr.unicaen.iut.tp5;

import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.TextAlignment;

import java.net.URL;
import java.util.ResourceBundle;

public class DemineurController implements Initializable {
    @FXML
    private BorderPane tp5_bp;

    @FXML
    private MenuBar tp5_mb;

    @FXML
    private Menu tp5_menu_game;

    @FXML
    private MenuItem tp5_mg_leave;

    @FXML
    private Menu tp5_menu_difficulty;

    @FXML
    private RadioMenuItem tp5_md_easy;

    @FXML
    private ToggleGroup difficulty;

    @FXML
    private RadioMenuItem tp5_md_middle;

    @FXML
    private RadioMenuItem tp5_md_difficult;

    @FXML
    private Label tp5_unknown;

    @FXML
    private TextField tp5_unknown_entry;

    @FXML
    private Label tp5_mark;

    @FXML
    private TextField tp5_mark_entry;

    @FXML
    private GridPane tp5_gp;

    private ModeleDemineur modeleDemineur;

    private int[] parsedUserData;

    private Background[] backgrounds = {new Background(new BackgroundFill(Color.AQUA, new CornerRadii(20), null)), new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(0), null)), new Background(new BackgroundFill(Color.RED, new CornerRadii(0), null)), new Background(new BackgroundFill(Color.LEMONCHIFFON, new CornerRadii(0), null))};
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        modeleDemineur = new ModeleDemineur(1,1,1);

        tp5_unknown_entry.textProperty().bind(modeleDemineur.nbInconnuesProperty().asString());
        tp5_mark_entry.textProperty().bind(modeleDemineur.nbMarquesProperty().asString());

        difficulty.selectedToggleProperty().addListener((observableValue, toggle, t1) -> {
            initGrille(observableValue.getValue().getUserData());
        });
    }

    public void initGrille(Object userData){
        String userD = (String) userData;
        parsedUserData = ModeleDemineur.parseUserData(userD);
        modeleDemineur.setTaille(parsedUserData[0], parsedUserData[1], parsedUserData[2]);

        tp5_gp.getColumnConstraints().clear();
        tp5_gp.getRowConstraints().clear();

        for(int i = 0; i < parsedUserData[0]; i++){
            tp5_gp.getColumnConstraints().add(i, new ColumnConstraints(32));
        }

        for (int i = 0; i < parsedUserData[1]; i++){
            tp5_gp.getRowConstraints().add(i, new RowConstraints(32));
        }

        for(int i = 0; i < parsedUserData[0]; i++){
            for (int j = 0; j < parsedUserData[1]; j++){
                Label label = new Label();
                label.setPrefSize(31,31);
                label.setBackground(backgrounds[0]);
                label.setTextAlignment(TextAlignment.CENTER);
                label.textProperty().bind(modeleDemineur.texteProperty(i, j));
                int monI = i;
                int monJ = j;
                label.addEventHandler(MouseEvent.MOUSE_CLICKED, evt -> {
                    if(evt.getButton() == MouseButton.PRIMARY){
                        modeleDemineur.revele(monI,monJ);
                    }
                    else if(evt.getButton() == MouseButton.SECONDARY){
                        modeleDemineur.marque(monI, monJ);
                    }
                    switch (modeleDemineur.texteProperty(monI, monJ).get()){
                        case "?":
                            label.setBackground(backgrounds[0]);
                            break;
                        case "X":
                            label.setBackground(backgrounds[2]);
                            break;
                        case "P":
                            label.setBackground(backgrounds[3]);
                            break;
                        default:
                            label.setBackground(backgrounds[1]);
                    }
                });
                tp5_gp.add(label, i, j);
            }
        }
    }
}
