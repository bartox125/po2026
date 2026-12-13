package agh.po.symulator;

public class Samochod {
    private String model;
    public Silnik silnik;
    public SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private int waga;
    private String numerRejestracyjny;

    public Samochod(String model,Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja, String rejestracja, int waga) {
        this.model=model;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        this.numerRejestracyjny=rejestracja;
        this.waga=waga;
    }

    public void wlacz(){
        silnik.uruchom();
    }
    public void wylacz(){
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
    }
    public String getModel(){
        return model;
    }
    public String getState(){
        if(silnik.getObroty()==0){
            return "wyłączony";
        }
        else {
            return "włączony";
        }
    }
    public String getPlate(){
        return numerRejestracyjny;
    }
    public int getWeight(){
        return waga;
    }

    @Override
    public String toString() {
        return "Samochod:\n"
                + "  " + silnik + "\n"
                + "  " + skrzynia + "\n"
                + "  " + skrzynia.sprzeglo + "\n"
                + "  Pozycja: " + pozycja.getPozycja();
    }
}
