package fr.iutgon.tp6;

import fr.iutgon.tp6.modele.FabriqueProduits;
import fr.iutgon.tp6.modele.Ligne;
import fr.iutgon.tp6.modele.Produit;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;
import javafx.beans.binding.NumberExpression;
import javafx.beans.property.FloatProperty;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.ChoiceBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.Callback;
import javafx.util.StringConverter;
import javafx.util.converter.IntegerStringConverter;

import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class FactureController implements Initializable {
  public TableView<Ligne> table;
  public TableColumn<Ligne, Integer> qte;
  public TableColumn<Ligne, Produit> produit;
  public TableColumn<Ligne, Number> prixUnitaire;
  public TableColumn<Ligne, Number> totalHT;
  public TableColumn<Ligne, Number> totalTTC;
  public NumberExpression invoice = new SimpleFloatProperty(0f);
  public TextField sommeFacture;

  /**
   Called to initialize a controller after its root element has been completely processed.

   @param location  The location used to resolve relative paths for the root object, or
   {@code null} if the location is not known.
   @param resources The resources used to localize the root object, or {@code null} if
   */
  @Override
  public void initialize(URL location, ResourceBundle resources) {
    qte.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
    produit.setCellFactory(cell -> new ChoiceBoxTableCell<>(new StringConverter<Produit>() {

      @Override
      public String toString(Produit produit) {
        return produit.getNom();
      }

      @Override
      public Produit fromString(String s) {
        for(Produit p : FabriqueProduits.getProduits()) {
          if(p.getNom().equals(s)) {
            return p;
          }
        }
        return null;
      }
    }, FXCollections.observableList(FabriqueProduits.getProduits())));
    prixUnitaire.setCellFactory(f -> new FloatFormatting<>());
    totalHT.setCellFactory(f -> new FloatFormatting<>());
    totalTTC.setCellFactory(f -> new FloatFormatting<>());
  }

  public void onAjouter(ActionEvent actionEvent) {
    Random rand = new Random();
    Ligne ligne = new Ligne(rand.nextInt(1454), FabriqueProduits.getProduits().get(rand.nextInt(FabriqueProduits.getProduits().size()-1)));

    table.getItems().add(ligne);

    Callback<TableColumn.CellDataFeatures<Ligne,Produit>,ObservableValue<Produit>> produitCallback = new Callback<TableColumn.CellDataFeatures<Ligne, Produit>, ObservableValue<Produit>>() {
      @Override
      public ObservableValue<Produit> call(TableColumn.CellDataFeatures<Ligne, Produit> ligne) {
        return ligne.getValue().produitProperty();
      }
    };

    Callback<TableColumn.CellDataFeatures<Ligne,Number>,ObservableValue<Number>> qteCallback = new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {
      @Override
      public ObservableValue<Number> call(TableColumn.CellDataFeatures<Ligne, Number> ligne) {
        return ligne.getValue().qteProperty();
      }
    };

    Callback<TableColumn.CellDataFeatures<Ligne,Number>,ObservableValue<Number>> unitCallback = new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {
      @Override
      public ObservableValue<Number> call(TableColumn.CellDataFeatures<Ligne, Number> ligne) {
        return ligne.getValue().getProduit().prixProperty();
      }
    };

    Callback<TableColumn.CellDataFeatures<Ligne,Number>,ObservableValue<Number>> htCallback = new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {
      @Override
      public ObservableValue<Number> call(TableColumn.CellDataFeatures<Ligne, Number> ligne) {
        return ligne.getValue().totalHTProperty();
      }
    };

    Callback<TableColumn.CellDataFeatures<Ligne,Number>,ObservableValue<Number>> ttcCallback = new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {
      @Override
      public ObservableValue<Number> call(TableColumn.CellDataFeatures<Ligne, Number> ligne) {
        return ligne.getValue().totalTTCProperty();
      }
    };

    //qte.setCellValueFactory(qteCallback);
    qte.setCellValueFactory(pbm -> pbm.getValue().qteProperty().asObject());
    produit.setCellValueFactory(produitCallback);
    prixUnitaire.setCellValueFactory(unitCallback);
    totalHT.setCellValueFactory(htCallback);
    totalTTC.setCellValueFactory(ttcCallback);

    invoice = Bindings.add(ligne.totalTTCProperty(), invoice);
    sommeFacture.textProperty().bind(invoice.asString("%.2f €"));
  }
}
