package com.example.tarea_16;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class AdminController {

    @FXML
    private Label lblMensaje;

    @FXML
    public void initialize() {
        if (lblMensaje != null) {
            lblMensaje.setText("Bienvenido Admin");
        }
    }
}
