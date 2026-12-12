module com.structos.structos {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.structos.structos to javafx.fxml;
    exports com.structos.structos;
    requires dsa.java;
}
