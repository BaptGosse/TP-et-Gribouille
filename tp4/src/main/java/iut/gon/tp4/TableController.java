package iut.gon.tp4;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class TableController {
  public Label nbNulles;
  private Scores scores;

  @FXML public TableView<Scores.Entree> table;


  public void onFermer(ActionEvent event) {
    this.showGrid();
  }

  public void onReinit(ActionEvent event) {
    scores.reinitialiser();
  }

  public void setScores(Scores scores) {
    this.scores = scores;
    table.setItems(scores.getScores());
    table.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("joueur"));
    table.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("victoires"));
    nbNulles.textProperty().set(String.valueOf(scores.getNulles()));
  }

  private void showGrid() {
    try {
      FXMLLoader fxmlLoader = new FXMLLoader(Morpion.class.getResource("grille.fxml"));

      GrilleController controller = new GrilleController(scores);
      fxmlLoader.setController(controller);

      Parent parent = fxmlLoader.load();

      table.getScene().setRoot(parent);
    }
    catch (IOException ex) {
      System.out.println(ex.getMessage());
    }
  }
}
