module com.marina.JavaFX_Login {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.marina.JavaFX_Login to javafx.fxml;
    opens com.marina.JavaFX_Login.controller to javafx.fxml;
    exports com.marina.JavaFX_Login;
    exports com.marina.JavaFX_Login.controller;
}
