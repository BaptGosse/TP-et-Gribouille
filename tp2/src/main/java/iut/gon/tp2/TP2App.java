package iut.gon.tp2;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class TP2App extends Application {

  private BorderPane contenu;
  private ListView<String> gauche;
  private ListView<String> droite;
  private Button versGauche;
  private Button versDroite;
  private Button retireTout;
  private Button ajouteTout;

  @Override
  public void start(Stage stage) throws IOException {
    FXMLLoader fxmlLoader = new FXMLLoader(TP2App.class.getResource("Tp2.fxml"));
    contenu = fxmlLoader.load();
    Scene scene = new Scene(contenu);
    extraitIds(scene);

    prepareMenus((MenuBar) scene.lookup("#menus"));
    prepareListe();
    prepareBoutons();
    prepareFermeture(stage);

    stage.setTitle("Gestion de groupe");
    stage.setScene(scene);
    stage.show();
  }

  /** Prépare la fenêtre pour demander confirmation avant fermeture */
  private void prepareFermeture(Stage stage) {
    stage.setOnCloseRequest(event -> {
      Alert closeAlert = new Alert(Alert.AlertType.CONFIRMATION, "", ButtonType.YES, ButtonType.NO);

      closeAlert.setTitle("Confirmation de fermeture");
      closeAlert.setHeaderText("Voulez-vous vraiment quitter l'application ?");
      closeAlert.showAndWait();

        if (closeAlert.getResult() == ButtonType.YES) {
            Platform.exit();
        } else {
            event.consume();
        }
    });
  }

  /** Prépare les actions des boutons */
  private void prepareBoutons() {
    ajouteTout.setOnAction(this::onAjouteTout);
    retireTout.setOnAction(this::onRetireTout);

    versDroite.setOnAction(actionEvent ->{
      Integer selected = gauche.getSelectionModel().getSelectedIndex();
      if (selected != -1) {
        droite.getItems().add(gauche.getItems().get(selected));
        gauche.getItems().remove(gauche.getItems().get(selected));

        retireTout.setDisable(false);
        if(gauche.getItems().isEmpty()) {
          ajouteTout.setDisable(true);
        }
      }
      gauche.getSelectionModel().clearSelection();
    });

    versGauche.setOnAction(actionEvent ->{
      Integer selected = droite.getSelectionModel().getSelectedIndex();
      if (selected != -1) {
        gauche.getItems().add(droite.getItems().get(selected));
        droite.getItems().remove(droite.getItems().get(selected));

        ajouteTout.setDisable(false);
        if(droite.getItems().isEmpty()) {
          retireTout.setDisable(true);
        }
      }
      droite.getSelectionModel().clearSelection();
    });
  }

  /** Ajoute tous les éléments de gauche dans la liste de droite
   Active le bouton "Retirer tout" et désactive le bouton "Ajouter tout" */
  private void onAjouteTout(ActionEvent actionEvent) {
    droite.getItems().addAll(gauche.getItems());
    gauche.getItems().clear();
    ajouteTout.setDisable(true);
    retireTout.setDisable(false);
  }

  /** Ajoute tous les éléments de droite dans la liste de gauche
   Active le bouton "Ajouter tout" et désactive le bouton "Retirer tout" */
  private void onRetireTout(ActionEvent actionEvent) {
    gauche.getItems().addAll(droite.getItems());
    droite.getItems().clear();
    retireTout.setDisable(true);
    ajouteTout.setDisable(false);
  }

  /** Prépare les menus et leurs événements */
  private void prepareMenus(MenuBar menus) {
    Menu menu1 = new Menu("_Fichiers");
    Menu menu2 = new Menu("_Aide");

    MenuItem quitter = new MenuItem("Quitter");
    MenuItem apropos = new MenuItem("A propos");

    menu1.getItems().add(quitter);
    menu2.getItems().add(apropos);

    quitter.setOnAction(event -> Platform.exit());

    Alert apAlert = new Alert(Alert.AlertType.NONE, "", ButtonType.CLOSE);

    apropos.setOnAction(event -> {
      apAlert.setTitle("Fait par...vous");
      apAlert.setHeaderText("Fait par...vous");
      apAlert.show();
    });

    menus.getMenus().addAll(menu1, menu2);
  }

  /**
   Remplit la liste de gauche avec des valeurs
   Active le bouton "Ajouter tout"
   */
  private void prepareListe() {
    gauche.getItems().addAll("Jean", "Pierre", "Marie", "Paul", "Jacques");

    ajouteTout.setDisable(false);
  }

  private void extraitIds(Scene scene) {
    gauche = (ListView<String>) scene.lookup("#gauche");
    droite = (ListView<String>) scene.lookup("#droite");
    versGauche = (Button) scene.lookup("#versGauche");
    versDroite = (Button) scene.lookup("#versDroite");
    retireTout = (Button) scene.lookup("#retireTout");
    ajouteTout = (Button) scene.lookup("#ajouteTout");
  }

  public static void main(String[] args) {
    launch();
  }
}
