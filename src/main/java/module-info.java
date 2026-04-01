module com.example.menufx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens com.example.menufx to javafx.fxml;
    exports com.example.menufx;
}