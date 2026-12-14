package ims.sargans;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField txtBenutzername;

    @FXML
    private PasswordField txtPasswort;

    @FXML
    private Label lblFehler;

    @FXML
    private Button btnAnmelden;

    @FXML
    private Button btnRegistrieren;

    @FXML
    private void handleAnmelden(ActionEvent e) {
    }

    @FXML
    private void handleZurRegistrierung(ActionEvent e) {
    }

}
