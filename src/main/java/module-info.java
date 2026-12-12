module com.structos.app.structos {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.structos.app.structos;
    opens com.structos.app.structos to javafx.fxml;
   
}
