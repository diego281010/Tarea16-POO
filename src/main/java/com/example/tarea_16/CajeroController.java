package com.example.tarea_16;

import javafx.fxml.FXML;
import javafx.scene.control.Label;


public class CajeroController {

    @FXML
    private Label lblMensaje;

    @FXML public void initialize() {
        if (lblMensaje != null) {
            lblMensaje.setText("Bienvenido Cajero");
        }
    }
}
