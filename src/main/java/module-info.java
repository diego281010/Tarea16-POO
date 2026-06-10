module com.example.tarea_16 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.tarea_16 to javafx.fxml;
    exports com.example.tarea_16;
}