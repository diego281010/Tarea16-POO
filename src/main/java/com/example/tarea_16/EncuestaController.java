package com.example.tarea_16;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;

public class EncuestaController {

    @FXML
    private RadioButton p1a;
    @FXML
    private RadioButton p1b;
    @FXML
    private RadioButton p1c;

    @FXML
    private RadioButton p2a;
    @FXML
    private RadioButton p2b;
    @FXML
    private RadioButton p2c;

    @FXML
    private RadioButton p3a;
    @FXML
    private RadioButton p3b;
    @FXML
    private RadioButton p3c;

    @FXML
    private RadioButton p4a;
    @FXML
    private RadioButton p4b;
    @FXML
    private RadioButton p4c;

    @FXML
    public void initialize() {

        ToggleGroup grupo1 = new ToggleGroup();
        p1a.setToggleGroup(grupo1);
        p1b.setToggleGroup(grupo1);
        p1c.setToggleGroup(grupo1);

        ToggleGroup grupo2 = new ToggleGroup();
        p2a.setToggleGroup(grupo2);
        p2b.setToggleGroup(grupo2);
        p2c.setToggleGroup(grupo2);

        ToggleGroup grupo3 = new ToggleGroup();
        p3a.setToggleGroup(grupo3);
        p3b.setToggleGroup(grupo3);
        p3c.setToggleGroup(grupo3);

        ToggleGroup grupo4 = new ToggleGroup();
        p4a.setToggleGroup(grupo4);
        p4b.setToggleGroup(grupo4);
        p4c.setToggleGroup(grupo4);
    }

    @FXML
    private void calcular() {

        int correctas = 0;

        if (p1a.isSelected()) correctas++;
        if (p2a.isSelected()) correctas++;
        if (p3a.isSelected()) correctas++;
        if (p4a.isSelected()) correctas++;

        int incorrectas = 4 - correctas;
        int puntaje = correctas * 5;

        Alert resultado = new Alert(Alert.AlertType.INFORMATION);

        resultado.setTitle("Resultado");
        resultado.setHeaderText("Encuesta finalizada");

        resultado.setContentText(
                "Correctas: " + correctas +
                        "\nIncorrectas: " + incorrectas +
                        "\nPuntaje: " + puntaje + "/20"
        );

        resultado.showAndWait();
    }
}