package ims.sargans;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegistrierenController {

    @FXML
    private TextField txtVorname;

    @FXML
    private TextField txtNachname;

    @FXML
    private TextField txtBenutzername;

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPasswort;

    @FXML
    private PasswordField txtPasswortWiederholen;

    @FXML
    private Label lblFehler;

    @FXML
    private Button btnKontoErstellen;

    @FXML
    private Button btnZurAnmeldung;

    @FXML
    private void handleKontoErstellen(ActionEvent e) {
    }

    @FXML
    private void handleZurAnmeldung(ActionEvent e) {
    }

}
