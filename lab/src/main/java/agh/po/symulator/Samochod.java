package agh.po.symulator;

public class Samochod {
    private String model;
    public Silnik silnik;
    public SkrzyniaBiegow skrzynia;
    public Pozycja pozycja;

    public Samochod(String model,Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.model=model;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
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

    @Override
    public String toString() {
        return "Samochod:\n"
                + "  " + silnik + "\n"
                + "  " + skrzynia + "\n"
                + "  " + skrzynia.sprzeglo + "\n"
                + "  Pozycja: " + pozycja.getPozycja();
    }
}
