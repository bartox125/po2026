package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread{
    private static final double A = 0.01;
    private String model;
    public Silnik silnik;
    public SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private int waga;
    private String numerRejestracyjny;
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

    public Samochod(String model,Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja, String rejestracja, int waga) {
        this.model=model;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        this.numerRejestracyjny=rejestracja;
        this.waga=waga;

        setDaemon(true);
        start();
    }

    public void wlacz(){
        silnik.uruchom();
        notifyListeners();
    }
    public void wylacz(){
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
        skrzynia.sprzeglo.wcisnij(); notifyListeners();
    }
    public void zwolnijSprzeglo() {
        skrzynia.sprzeglo.zwolnij(); notifyListeners();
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
        if(silnik.getObroty()==0){
            return false;
        }
        else {
            return true;
        }
    }
    public String getPlate(){
        return numerRejestracyjny;
    }
    public int getWeight(){
        return waga;
    }
    public Pozycja getPozycja(){
        return pozycja;
    }
    public double getPredkosc(){
        if (skrzynia.sprzeglo.stanSprzegla){
            return 0;
        }
        return A* silnik.getObroty()*skrzynia.getBieg();
    }
    @Override
    public String toString() {
        return getModel() + " (" + getPlate() + ")";
    }
}
