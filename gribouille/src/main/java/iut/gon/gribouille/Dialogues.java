package iut.gon.gribouille;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class Dialogues {

    public static boolean confirmation(){
        Alert closeAlert = new Alert(Alert.AlertType.CONFIRMATION, "", ButtonType.YES, ButtonType.NO);

        closeAlert.setTitle("Confirmation de fermeture");
        closeAlert.setHeaderText("Voulez-vous vraiment quitter l'application ?");
        closeAlert.showAndWait();

        if (closeAlert.getResult() == ButtonType.YES) {
            return true;
        } else {
            return false;
        }
    }
}
