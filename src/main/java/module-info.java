module org.example.adreesbook {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.adreesbook to javafx.fxml;
    exports org.example.adreesbook;
}