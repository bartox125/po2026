package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {
    public ComboBox<Samochod> carComboBox;
    public Button addCarButton;
    public Button removeCarButton;
    public TextField modelTextField;
    public TextField registrationTextField;
    public TextField weightTextField;
    public TextField speedTextField;
    public TextField carStateTextField;
    public Button startButton;
    public Button stopButton;
    public TextField gearboxProducerTextField;
    public TextField gearboxModelTextField;
    public TextField gearCountTextField;
    public TextField gearTextField;
    public Button gearUpButton;
    public Button gearDownButton;
    public TextField engineProducerTextField;
    public TextField engineModelTextField;
    public TextField maxRpmTextField;
    public TextField rpmTextField;
    public Button throttleUpButton;
    public Button throttleDownButton;
    public TextField clutchProducerTextField;
    public TextField clutchModelTextField;
    public TextField clutchStateTextField;
    public Button clutchPressButton;
    public Button clutchReleaseButton;
    public Pane mapPane;
    public ImageView carImageView;

    private Silnik silnik = new Silnik("BMW","N57",7000);
    private Sprzeglo sprzeglo = new Sprzeglo("Sachs","SRE 240");
    private SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("BMW","ZF 8HP",8,sprzeglo);
    private Pozycja pozycja = new Pozycja();

    private Samochod samochod= new Samochod("BMW",silnik,skrzynia,pozycja,"KRA219CV",2300);

    public void onStartButton(){
        samochod.wlacz();
        refresh();
        System.out.println(samochod.silnik.getObroty());
    }
    public void onStopButton() {
        samochod.wylacz();
        refresh();
        System.out.println(samochod.silnik.getObroty());
    }

    public void onGearUpButton() throws SprzegloException {
        samochod.skrzynia.zwiekszBieg();
        refresh();
        System.out.println(samochod.skrzynia.getBieg());
    }

    public void onGearDownButton() throws SprzegloException {
        samochod.skrzynia.zmniejszBieg();
        refresh();
        System.out.println(samochod.skrzynia.getBieg());
    }

    public void onThrottleUpButton(ActionEvent actionEvent) {
        samochod.silnik.zwiekszObroty();
        refresh();
        System.out.println(samochod.silnik.getObroty());
    }

    public void onThrottleDownButton(ActionEvent actionEvent) {
        samochod.silnik.zmniejszObroty();
        refresh();
        System.out.println(samochod.silnik.getObroty());
    }

    public void onClutchPressButton(ActionEvent actionEvent) {
        samochod.skrzynia.sprzeglo.wcisnij();
        refresh();
    }

    public void onClutchReleaseButton(ActionEvent actionEvent) {
        samochod.skrzynia.sprzeglo.zwolnij();
        refresh();
    }

    public void refresh(){
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getPlate());
        weightTextField.setText(String.valueOf(samochod.getWeight()));
        carStateTextField.setText(samochod.getState());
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
    }
}
