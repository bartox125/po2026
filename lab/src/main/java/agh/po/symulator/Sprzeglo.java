package agh.po.symulator;

public class Sprzeglo extends Komponent {
    private boolean stanSprzegla;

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

    public boolean czyWcisniete(){
        return stanSprzegla;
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
        return "Sprzeglo " + getNazwa() + ": " + (stanSprzegla ? "wcisniete" : "zwolnione");
    }
}
