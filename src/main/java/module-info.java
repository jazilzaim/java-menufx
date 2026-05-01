module com.example.menufx {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.dlsc.formsfx;
    requires org.controlsfx.controls;

    opens com.example.menufx to javafx.fxml;
    exports com.example.menufx;
}