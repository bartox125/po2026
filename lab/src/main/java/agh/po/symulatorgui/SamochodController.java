package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class SamochodController implements SamochodListener {
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchNameTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineNameTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxNameTextField;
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

    private Silnik silnik1 = new Silnik("BMW", 700, 50000,7000);
    private Sprzeglo sprzeglo1 = new Sprzeglo("Sachs SRE 240", 8, 1200);
    private SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow("BMW ZF 8HP", 90, 9000, 8, sprzeglo1);
    private Pozycja pozycja1 = new Pozycja(0,0);

    private Samochod samochod1 = new Samochod(
            "BMW", silnik1, skrzynia1, pozycja1, "KRA219CV", 2300, 250);

    private Silnik silnik2 = new Silnik("Audi", 650, 40000, 6500);
    private Sprzeglo sprzeglo2 = new Sprzeglo("LUK RepSet", 7, 1000);
    private SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow("Audi S tronic", 85, 8500, 7, sprzeglo2);
    private Pozycja pozycja2 = new Pozycja(0,0);

    private Samochod samochod2 = new Samochod(
            "AUDI", silnik2, skrzynia2, pozycja2, "KR458AB", 1800, 240);

    private Silnik silnik3 = new Silnik("Volkswagen", 900, 35000, 5000);
    private Sprzeglo sprzeglo3 = new Sprzeglo("Valeo Kit 4P", 9, 900);
    private SkrzyniaBiegow skrzynia3 = new SkrzyniaBiegow("Volkswagen Manual", 50, 4000, 6, sprzeglo3);
    private Pozycja pozycja3 = new Pozycja(0,0);

    private Samochod samochod3 = new Samochod(
            "Volkswagen", silnik3, skrzynia3, pozycja3, "KRA789CD", 1500, 200);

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
            if(samochod==null){
                return;
            }
            if(samochod.getEngineState()){
                Pozycja cel = new Pozycja(event.getX(), event.getY());
                samochod.jedzDo(cel);
            }
            else {
                pokazBlad("Samochód musi być włączony by jechać");
            }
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
    private void onRemoveCarButton(){
        if(samochod==null){
            return;
        }
        Samochod usuwany = samochod;
        samochody.remove(usuwany);
        usuwany.interrupt();
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
    }

    @FXML
    private void onStartButton(){
        if (samochod==null){
            pokazBlad("Brak Wybranego samochodu");
            return;
        }
        samochod.wlacz();
        System.out.println(samochod.getSilnik().getObroty());
    }
    @FXML
    private void onStopButton() {
        if (samochod==null){
            pokazBlad("Brak Wybranego samochodu");
            return;
        }
        samochod.wylacz();
        System.out.println(samochod.getSilnik().getObroty());
    }

    @FXML
    private void onGearUpButton() throws SprzegloException {
        if (samochod==null){
            pokazBlad("Brak Wybranego samochodu");
            return;
        }
        try{
            samochod.zwiekszBieg();
            System.out.println(samochod.getSkrzynia().getBieg());
        }catch (Exception e){
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() throws SprzegloException {
        if (samochod==null){
            pokazBlad("Brak Wybranego samochodu");
            return;
        }
        try{
            samochod.zmniejszBieg();
        }catch(Exception e){
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onThrottleUpButton(ActionEvent actionEvent) throws SilnikException {
        if (samochod==null){
            pokazBlad("Brak Wybranego samochodu");
            return;
        }
       try{
           samochod.zwiekszObroty();
           System.out.println(samochod.getSilnik().getObroty());
       }catch (Exception e){
           pokazBlad(e.getMessage());
       }
    }

    @FXML
    private void onThrottleDownButton(ActionEvent actionEvent) throws SilnikException {
        if (samochod==null){
            pokazBlad("Brak Wybranego samochodu");
            return;
        }
        try {
            samochod.zmniejszObroty();
            System.out.println(samochod.getSilnik().getObroty());
        }catch (Exception e){
            pokazBlad(e.getMessage());
        }

    }

    @FXML
    private void onClutchPressButton(ActionEvent actionEvent) {
        if (samochod==null){
            pokazBlad("Brak Wybranego samochodu");
            return;
        }
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onClutchReleaseButton(ActionEvent actionEvent) {
        if (samochod==null){
            pokazBlad("Brak Wybranego samochodu");
            return;
        }
        samochod.zwolnijSprzeglo();
    }

    @FXML
    private void onAddCarButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    public void dodajSamochod(Samochod nowy) {
        if(samochody.isEmpty()){
            carImageView.setVisible(true);
        }
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }

    public boolean czyRejestracjaZajeta(String rejestracja) {
        for (Samochod s : samochody) {
            if (s.getPlate().equalsIgnoreCase(rejestracja)) {
                return true;
            }
        }
        return false;
    }


    private void pokazBlad(String wiadomosc){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
    private void wyczyscWidok() {
        if(samochody.isEmpty()){
            carImageView.setVisible(false);
        }
        for (TextField pole : new TextField[] {
                modelTextField, registrationTextField, weightTextField, speedTextField,
                carStateTextField, gearboxNameTextField, gearboxPriceTextField,
                gearboxWeightTextField, gearCountTextField, gearTextField,
                engineNameTextField, enginePriceTextField, engineWeightTextField,
                maxRpmTextField, rpmTextField, clutchNameTextField,clutchPriceTextField, clutchWeightTextField, clutchStateTextField }) {
            pole.clear();
        }
    }

        private void refresh(){
        if (samochod==null){
            wyczyscWidok();
            return;
        }
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getPlate());
        weightTextField.setText(String.valueOf(samochod.getWeight()));
        if (samochod.getEngineState()){
            carStateTextField.setText("włączony");
        }
        else {
            carStateTextField.setText("wyłączony");
        }
        rpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));
        maxRpmTextField.setText(String.valueOf(samochod.getSilnik().getMaxObroty()));
        gearboxNameTextField.setText(samochod.getSkrzynia().getNazwa());
        gearboxPriceTextField.setText(String.valueOf(samochod.getSkrzynia().getCena()));
        gearboxWeightTextField.setText(String.valueOf(samochod.getSkrzynia().getWaga()));
        gearCountTextField.setText(String.valueOf(samochod.getSkrzynia().getIloscBiegow()));
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getBieg()));
        engineNameTextField.setText(samochod.getSilnik().getNazwa());
        enginePriceTextField.setText(String.valueOf(samochod.getSilnik().getCena()));
        engineWeightTextField.setText(String.valueOf(samochod.getSilnik().getWaga()));
        clutchNameTextField.setText(samochod.getSkrzynia().getSprzeglo().getNazwa());
        clutchPriceTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getCena()));
        clutchWeightTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getWaga()));
        clutchStateTextField.setText(samochod.getSkrzynia().getSprzeglo().getStanSprzegla());
        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
        speedTextField.setText(String.format("%.1f", samochod.getPredkosc()));
    }
}
