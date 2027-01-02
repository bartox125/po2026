package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread{
    private String model;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private int waga;
    private int predkoscMax;
    private String numerRejestracyjny;
    private boolean stanWlaczenia = false;
    private volatile Pozycja cel;


    private final List<SamochodListener> listeners = new ArrayList<>();

    public void addListener(SamochodListener l){
        listeners.add(l);
    }

    public void removeListener(SamochodListener l){
        listeners.remove(l);
    }

    private void notifyListeners(){
        for (SamochodListener l : listeners){
            l.update();
        }
    }

    public Samochod(String model,Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja, String rejestracja, int waga, int predkoscMax) {
        this.model=model;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        this.numerRejestracyjny=rejestracja;
        this.waga=waga;
        this.predkoscMax = Math.max(0, predkoscMax);
        setDaemon(true);
        start();
    }

    public void wlacz(){
        stanWlaczenia = true;
        silnik.uruchom();
        notifyListeners();
    }
    public void wylacz(){
        stanWlaczenia = false;
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
        notifyListeners();
    }
    public void zwiekszBieg() throws SprzegloException {
        skrzynia.zwiekszBieg(); notifyListeners();
    }
    public void zmniejszBieg() throws SprzegloException {
        skrzynia.zmniejszBieg(); notifyListeners();
    }
    public void zwiekszObroty() throws SilnikException {
        silnik.zwiekszObroty();  notifyListeners();
    }
    public void zmniejszObroty() throws SilnikException {
        silnik.zmniejszObroty(); notifyListeners();
    }
    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij(); notifyListeners();
    }
    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij(); notifyListeners();
    }
    public  void jedzDo(Pozycja nowyCel){
        this.cel=nowyCel;
    }

    @Override

    public void run(){
        double dt = 0.1;
        while (true){
            Pozycja docelowa = cel;
            if(docelowa != null && !pozycja.rowna(docelowa)){
                pozycja.przemiesc(dt,getPredkosc(),docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            }catch (InterruptedException e){
                return;
            }
        }
    }


    public String getModel(){
        return model;
    }
    public boolean getEngineState(){
        return stanWlaczenia;
    }
    public String getPlate(){
        return numerRejestracyjny;
    }
    public int getWeight(){
        return waga;
    }
    public Silnik getSilnik(){
        return silnik;
    }
    public SkrzyniaBiegow getSkrzynia(){
        return skrzynia;
    }
    public Pozycja getPozycja(){
        return pozycja;
    }
    public double getPredkosc(){
        double przelozenie = skrzynia.getAktPrzelozenie();
        if (skrzynia.getSprzeglo().czyWcisniete() || przelozenie==0){
            return 0;
        }
        return Math.min(silnik.getObroty()*0.03/przelozenie, predkoscMax);
    }
    public int getPredkoscMax(){
        return predkoscMax;
    }

    @Override
    public String toString() {
        return getModel() + " (" + getPlate() + ")";
    }
}
