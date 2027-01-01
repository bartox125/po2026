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

    public String getStanSprzegla(){
        if (stanSprzegla){
            return "wciśnięte";
        }
        else {
            return "zwolnione";
        }
    }

    @Override
    public String toString() {
        return "Sprzeglo " + producent + " " + model + ": " + (stanSprzegla ? "wcisniete" : "zwolnione");
    }
}
