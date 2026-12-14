package ims.sargans;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

public class AusleihenDialogController {

    @FXML
    private StackPane boxBild;

    @FXML
    private Label lblName;

    @FXML
    private Label lblKategorie;

    @FXML
    private Label lblBeschreibung;

    @FXML
    private Label lblPreisProTag;

    @FXML
    private TextField txtTage;

    @FXML
    private Label lblBerechnung;

    @FXML
    private Label lblGesamtpreis;

    @FXML
    private Button btnAbbrechen;

    @FXML
    private Button btnBestaetigen;

    @FXML
    private void handleAbbrechen(ActionEvent e) {
    }

    @FXML
    private void handleBestaetigen(ActionEvent e) {
    }

}
