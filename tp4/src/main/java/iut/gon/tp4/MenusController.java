package iut.gon.tp4;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.MenuBar;

import java.io.IOException;

public class MenusController {

    private GrilleModel modele;
    private Scores table;

    private @FXML MenuBar menus;

    public void setParams(GrilleModel model, Scores scores){
        this.modele = model;
        this.table = scores;
    }

    @FXML
    public void onMenuNouvelle(ActionEvent evt) {
        modele.nouvellePartie();
    }
    @FXML
    public void onMenuTable(ActionEvent evt) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Morpion.class.getResource("table.fxml"));
            Parent parent = fxmlLoader.load();

            TableController controller = fxmlLoader.getController();

            controller.setScores(table);

            menus.getScene().setRoot(parent);
        }
        catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    @FXML
    public void onMenuQuitter(ActionEvent evt) {
        Platform.exit();
    }

}
