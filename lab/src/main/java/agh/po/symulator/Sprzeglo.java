package agh.po.symulator;

public class Sprzeglo extends Komponent {
    boolean stanSprzegla;

    public Sprzeglo(String nazwa, int waga, double cena) {
        super(nazwa, waga, cena);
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
        return "Sprzeglo " + nazwa + ": " + (stanSprzegla ? "wcisniete" : "zwolnione");
    }
}
