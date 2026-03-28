module com.osrs {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.osrs to javafx.fxml;
    exports com.osrs;
}
