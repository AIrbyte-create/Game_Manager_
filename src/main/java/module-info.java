module com.example.game_manager {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.game_manager to javafx.fxml;
    exports com.example.game_manager;
}