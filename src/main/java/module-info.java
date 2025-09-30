module dk.easv.extendedcalculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens dk.easv.extendedcalculator to javafx.fxml;
    exports dk.easv.extendedcalculator;
}