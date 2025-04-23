package iut.gon.tp3;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.util.ResourceBundle;

public class GrilleController implements Initializable {

    private @FXML GridPane grille;

    private Label[][] labels = new Label[3][3];

    private GrilleModel grilleModel;

    public GrilleController(GrilleModel model) {
        grilleModel = model;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        grille.setStyle("-fx-background-color: seashell;");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int iTemp = i;
                int jTemp = j;
                labels[i][j] = new Label();
                grille.add(labels[i][j], j, i);
                labels[i][j].setText(grilleModel.getCase(i,j));
                labels[i][j].setMaxSize(1000, 1000);
                labels[i][j].setStyle("-fx-alignment: center;");
                labels[i][j].setOnMouseClicked(mouseEvent -> {
                    Label label = (Label) mouseEvent.getSource();
                    label.setText("bonjour");
                    grilleModel.setString(iTemp, jTemp, "bonjour");
                });
            }
        }
    }
}