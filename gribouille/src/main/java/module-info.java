module iut.gon.gribouille {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires jdk.xml.dom;


    opens iut.gon.gribouille to javafx.fxml;
    exports iut.gon.gribouille;
    exports iut.gon.gribouille.controleurs;
}