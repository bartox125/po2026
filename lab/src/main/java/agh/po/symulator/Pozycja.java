package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double x, double y){
        this.x=x;
        this.y=y;
    }
    void przemiesc(double dt,double V,Pozycja cel){
        double dx=cel.x-this.x;
        double dy=cel.y-this.y;
        double odleglosc = Math.sqrt(Math.pow(dx,2) + Math.pow(dy,2));
        double krok=V*dt;

        if (krok <= 0) {
            return;
        }
        if (odleglosc <= krok) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            this.x += dx / odleglosc * krok;
            this.y += dy / odleglosc * krok;
        }
    }

    boolean rowna(Pozycja inna) {
        return Math.abs(x - inna.x) < 1e-6 && Math.abs(y - inna.y) < 1e-6;
    }

    public double getX(){
        return x;
    }
    public  double getY(){
        return y;
    }
    String getPozycja(){
        return "(" + x + ", " + y + ")";
    }
}
