module iut.gon.gribouilletp1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens iut.gon.gribouilletp1 to javafx.fxml;
    exports iut.gon.gribouilletp1;
}