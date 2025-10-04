module com.csc25.demo1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.csc25.demo1 to javafx.fxml;
    exports com.csc25.demo1;
}