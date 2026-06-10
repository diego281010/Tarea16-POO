package com.example.tarea_16;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {
    private String admin = "admin";
    private String adminPass = "1234";

    private String cajero = "cajero";
    private String cajeroPassword = "1234";

    @FXML
    private TextField txtUser;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private ComboBox<String> cmbRole;

    @FXML
    public void initialize() {
        cmbRole.getItems().addAll("Administrador", "Cajero");
    }

    @FXML
    public void ingresar(ActionEvent event) {
        String user = txtUser.getText();
        String password = txtPassword.getText();
        String role = cmbRole.getValue();

        if (user.trim().isEmpty() || password.trim().isEmpty() || role == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Debes completar todos los campos");
            alert.showAndWait();

            txtUser.clear();
            txtPassword.clear();

            return;
        }

        try {
            FXMLLoader loader;
            if (role.equals("Administrador") && admin.equals(txtUser.getText()) && adminPass.equals(txtPassword.getText())) {
                loader = new FXMLLoader(getClass().getResource("Administrador.fxml"));
            } else if (role.equals("Cajero") && cajero.equals(txtUser.getText()) && cajeroPassword.equals(txtPassword.getText())){
                loader = new FXMLLoader(getClass().getResource("Cajero.fxml"));
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Contraseña o nombre de usuario incorrecta");
                alert.showAndWait();

                txtUser.clear();
                txtPassword.clear();

                return;
            }

            Stage newStage = new Stage();
            newStage.setScene(new Scene(loader.load()));
            newStage.show();

            Stage loginStage = (Stage) ((Button) event.getSource()).getScene().getWindow();

            loginStage.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void salir() {
        Stage stage = (Stage) txtUser.getScene().getWindow();

        stage.close();
    }
}
