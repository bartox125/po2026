package agh.po.symulator;

public abstract class Komponent {
    private String nazwa;
    private int waga;
    private double cena;

    public Komponent(String nazwa, int waga, double cena) {
        this.nazwa = nazwa;
        this.waga = waga;
        this.cena=cena;
    }

    public String getNazwa(){
        return this.nazwa;
    }
    public int getWaga(){
        return  this.waga;
    }
    public double getCena(){
        return  this.cena;
    }
}
