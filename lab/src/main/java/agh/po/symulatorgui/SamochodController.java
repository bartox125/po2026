package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController implements SamochodListener {
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField carStateTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;
    @FXML private TextField gearboxProducerTextField;
    @FXML private TextField gearboxModelTextField;
    @FXML private TextField gearCountTextField;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;
    @FXML private TextField engineProducerTextField;
    @FXML private TextField engineModelTextField;
    @FXML private TextField maxRpmTextField;
    @FXML private TextField rpmTextField;
    @FXML private Button throttleUpButton;
    @FXML private Button throttleDownButton;
    @FXML private TextField clutchProducerTextField;
    @FXML private TextField clutchModelTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    private Silnik silnik1 = new Silnik("BMW", "N57", 7000);
    private Sprzeglo sprzeglo1 = new Sprzeglo("Sachs", "SRE 240");
    private SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow("BMW", "ZF 8HP", 8, sprzeglo1);
    private Pozycja pozycja1 = new Pozycja(0,0);

    private Samochod samochod1 = new Samochod(
            "BMW", silnik1, skrzynia1, pozycja1, "KRA219CV", 2300);

    private Silnik silnik2 = new Silnik("Audi", "2.0 TFSI", 6500);
    private Sprzeglo sprzeglo2 = new Sprzeglo("LUK", "RepSet");
    private SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow("Audi", "S tronic", 7, sprzeglo2);
    private Pozycja pozycja2 = new Pozycja(0,0);

    private Samochod samochod2 = new Samochod(
            "AUDI", silnik2, skrzynia2, pozycja2, "KR458AB", 1800);

    private Silnik silnik3 = new Silnik("Volkswagen", "2.0 TDI", 5000);
    private Sprzeglo sprzeglo3 = new Sprzeglo("Valeo", "Kit 4P");
    private SkrzyniaBiegow skrzynia3 = new SkrzyniaBiegow("Volkswagen", "Manual", 6, sprzeglo3);
    private Pozycja pozycja3 = new Pozycja(0,0);

    private Samochod samochod3 = new Samochod(
            "Volkswagen", silnik3, skrzynia3, pozycja3, "KRA789CD", 1500);

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();

    private Samochod samochod;

    @Override
    public void update(){
        Platform.runLater(() -> refresh());
    }
    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }
    @FXML
    public void initialize(){
        mapPane.setOnMouseClicked(event -> {
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
        });

        samochody.add(samochod1);
        samochody.add(samochod2);
        samochody.add(samochod3);
        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();
        refresh();

        carComboBox.setOnAction(event -> ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));

        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
    }
    @FXML
    private void onStartButton(){
        samochod.wlacz();
        System.out.println(samochod.silnik.getObroty());
    }
    @FXML
    private void onStopButton() {
        samochod.wylacz();
        System.out.println(samochod.silnik.getObroty());
    }

    @FXML
    private void onGearUpButton() throws SprzegloException {
        try{
            samochod.zwiekszBieg();
            System.out.println(samochod.skrzynia.getBieg());
        }catch (Exception e){
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() throws SprzegloException {
        try{
            samochod.zmniejszBieg();
        }catch(Exception e){
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onThrottleUpButton(ActionEvent actionEvent) {
        samochod.zwiekszObroty();
        System.out.println(samochod.silnik.getObroty());
    }

    @FXML
    private void onThrottleDownButton(ActionEvent actionEvent) {
        samochod.zmniejszObroty();
        System.out.println(samochod.silnik.getObroty());
    }

    @FXML
    private void onClutchPressButton(ActionEvent actionEvent) {
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onClutchReleaseButton(ActionEvent actionEvent) {
        samochod.zwolnijSprzeglo();
    }

    private void pokazBlad(String wiadomosc){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }



    private void refresh(){
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getPlate());
        weightTextField.setText(String.valueOf(samochod.getWeight()));
        carStateTextField.setText(samochod.getEngineState());
        rpmTextField.setText(String.valueOf(samochod.silnik.getObroty()));
        maxRpmTextField.setText(String.valueOf(samochod.silnik.getMaxObroty()));
        gearboxModelTextField.setText(samochod.skrzynia.getModel());
        gearboxProducerTextField.setText(samochod.skrzynia.getProducent());
        gearCountTextField.setText(String.valueOf(samochod.skrzynia.getIloscBiegow()));
        gearTextField.setText(String.valueOf(samochod.skrzynia.getBieg()));
        engineModelTextField.setText(samochod.silnik.getModel());
        engineProducerTextField.setText(samochod.silnik.getProducent());
        clutchModelTextField.setText(samochod.skrzynia.sprzeglo.getModel());
        clutchProducerTextField.setText(samochod.skrzynia.sprzeglo.getProducent());
        clutchStateTextField.setText(samochod.skrzynia.sprzeglo.getStanSprzegla());
        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
        speedTextField.setText(String.format("%.1f", samochod.getPredkosc()));
        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }
}
