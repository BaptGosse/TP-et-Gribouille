package iut.gon.tp3;

public class GrilleModel {

    private String[][] strings = {{"Hi", "Je suis Baptiste", "J'étudie le Java"}, {"JavaFX précisément", "Pour le BUT Info", "En R2.02"}, {"G", "O", "N"}};

    public String getCase(int lg, int col){
        return strings[lg][col];
    }

    public void setString(int lg, int col, String texte) {
        strings[lg][col] = texte;
    }
}
