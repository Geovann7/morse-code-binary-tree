
module br.edu.pucpr.tde03 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens br.edu.pucpr.tde03 to javafx.fxml;
    exports br.edu.pucpr.tde03;
}
