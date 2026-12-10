package agh.po.symulator;

public class Sprzeglo extends Komponent {
    boolean stanSprzegla;

    public Sprzeglo(String producent, String model) {
        super(producent, model);
        this.stanSprzegla = false;
    }

    public void wcisnij(){
        stanSprzegla=true;
    }
    public void zwolnij(){
        stanSprzegla=false;
    }

    @Override
    public String toString() {
        return "Sprzeglo " + producent + " " + model + ": " + (stanSprzegla ? "wcisniete" : "zwolnione");
    }
}
