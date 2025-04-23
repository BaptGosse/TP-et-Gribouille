package iut.gon.tp3;

import javafx.beans.property.SimpleStringProperty;

public class GrilleModel {

    private SimpleStringProperty[][] strings = {
            {new SimpleStringProperty("Hi"), new SimpleStringProperty("Je suis Baptiste"), new SimpleStringProperty("J'étudie le Java")},
            {new SimpleStringProperty("JavaFX précisément"), new SimpleStringProperty("Pour le BUT Info"), new SimpleStringProperty("En R2.02")},
            {new SimpleStringProperty("A l'IUT"), new SimpleStringProperty("GON"), new SimpleStringProperty("de IFS")}
    };

    public SimpleStringProperty getCase(int lg, int col){
        return strings[lg][col];
    }

    public void setString(int lg, int col, String texte) {
        strings[lg][col].set(texte);
    }
}
