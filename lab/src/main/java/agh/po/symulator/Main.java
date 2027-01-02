package agh.po.symulator;

public class Main {
    public static void main(String[] args){
        Silnik silnik = new Silnik("BMW", 700, 50000,7000);
        Sprzeglo sprzeglo = new Sprzeglo("Sachs SRE 240", 8, 1200);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("BMW ZF 8HP", 90, 9000, 8, sprzeglo);
        Pozycja pozycja = new Pozycja(0,0);
        Pozycja nowyCel = new Pozycja(100,200);
        Samochod autko = new Samochod("BMW",silnik,skrzynia,pozycja,"KK6789J",1897, 250);
        System.out.println(autko);

        autko.wlacz();
        System.out.println("\nPo wlaczeniu:\n" + autko);

        try {
            autko.wcisnijSprzeglo();
            autko.zwiekszBieg();
            autko.zwiekszBieg();
            autko.zmniejszBieg();
            System.out.println("\nPo zmianie biegow (sprzeglo wcisniete):\n" + autko);
            autko.zwolnijSprzeglo();

            autko.jedzDo(nowyCel);
            long endTime = System.currentTimeMillis() + 2000;
            while (System.currentTimeMillis() < endTime){
                System.out.println(autko.getPozycja().getPozycja());
            }
        } catch (SprzegloException e) {
            System.out.println("\nBlad: " + e.getMessage());
        }

        autko.wylacz();
        System.out.println("\nPo wylaczeniu:\n" + autko);

        //symulacjaRuchu();
    }


//    static void symulacjaRuchu() {
//        Pozycja pozycja = new Pozycja();
//        Pozycja cel = new Pozycja();
//        cel.x = 3;
//        cel.y = 4;
//        double v = 10;
//        double dt = 0.1;
//
//        System.out.println("\nSymulacja ruchu do celu " + cel.getPozycja() + ", v = " + v + ", dt = " + dt);
//        System.out.printf("krok 0: (%.2f, %.2f)%n", pozycja.x, pozycja.y);
//        int krok = 0;
//        while (pozycja.x != cel.x || pozycja.y != cel.y) {
//            pozycja.przemiesc(dt, v, cel);
//            krok++;
//            System.out.printf("krok %d: (%.2f, %.2f)%n", krok, pozycja.x, pozycja.y);
//        }
//    }
}
