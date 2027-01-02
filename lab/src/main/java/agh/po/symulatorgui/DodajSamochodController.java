package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class DodajSamochodController {

    @FXML private ComboBox<Integer> gearCountComboBox;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private TextField weightTextField;
    @FXML private TextField maxSpeedTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField nameTextField;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;

    private SamochodController mainController;
    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    @FXML
    public void initialize(){
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();
        gearCountComboBox.getItems().addAll(5, 6, 7, 8);
        gearCountComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onConfirmButton(ActionEvent actionEvent) {
        String nazwa = nameTextField.getText().trim();
        String rejestracja = registrationTextField.getText().trim();

        if (nazwa.isEmpty()){
            pokazBlad("Podaj nazwę");
            return;
        }
        if (rejestracja.isEmpty()) {
            pokazBlad("Podaj numer rejestracyjny");
            return;
        }
        if (mainController.czyRejestracjaZajeta(rejestracja)) {
            pokazBlad("Samochód o tym numerze już istnieje");
            return;
        }

        int waga;
        try {
            waga = Integer.parseInt(weightTextField.getText().trim());
        } catch (NumberFormatException e) {
            pokazBlad("Waga musi być liczbą całkowitą");
            return;
        }
        if (waga <= 0) {
            pokazBlad("Waga musi być dodatnia");
            return;
        }

        int predkoscMax;
        try {
            predkoscMax = Integer.parseInt(maxSpeedTextField.getText().trim());
        } catch (NumberFormatException e) {
            pokazBlad("Prędkość maksymalna musi być liczbą całkowitą");
            return;
        }
        if (predkoscMax <= 0) {
            pokazBlad("Prędkość maksymalna musi być dodatnia");
            return;
        }
        Silnik silnik = engineComboBox.getValue().utworz();
        Sprzeglo sprzeglo = new Sprzeglo("Sachs Standard", 8, 1000);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(
                "ZF Manual", 50, 4000, gearCountComboBox.getValue(), sprzeglo);

        Samochod nowy = new Samochod(
                nazwa, silnik, skrzynia, new Pozycja(0, 0), rejestracja, waga, predkoscMax);
        mainController.dodajSamochod(nowy);
        zamknij();
    }

    @FXML
    private void onCancelButton() {
        zamknij();
    }

    private void zamknij() {
        ((Stage) confirmButton.getScene().getWindow()).close();
    }
    private void pokazBlad(String wiadomosc) {
        new Alert(Alert.AlertType.ERROR, wiadomosc).showAndWait();
    }


}
