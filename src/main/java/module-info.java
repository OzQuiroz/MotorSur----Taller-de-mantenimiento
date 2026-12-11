module com.example.motorsur {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.motorsur to javafx.fxml;
    exports com.example.motorsur;
}