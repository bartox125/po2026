package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;
    private static double PRZELOZENIE_PIERWSZEGO = 3.5;
    private static double PRZELOZENIE_NAJWYZSZEGO = 0.8;
    private double[] przelozenia;

    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String nazwa, int waga, double cena, int iloscBiegow, Sprzeglo sprzeglo) {
        super(nazwa, waga, cena);
        this.iloscBiegow = Math.max(1, iloscBiegow);
        this.aktualnyBieg = 0;
        this.sprzeglo = sprzeglo;
        przelozenia = new double[this.getIloscBiegow()];
        for (int i = 0; i < this.getIloscBiegow(); i++) {
            double t = (this.getIloscBiegow() == 1) ? 0 : (double) i / (this.getIloscBiegow() - 1);
            przelozenia[i] = PRZELOZENIE_PIERWSZEGO
                    * Math.pow(PRZELOZENIE_NAJWYZSZEGO / PRZELOZENIE_PIERWSZEGO, t);
        }
    }

    public void zwiekszBieg() throws SprzegloException {
        sprawdzSprzeglo();
        if(aktualnyBieg<iloscBiegow){
            aktualnyBieg++;
        }
    }
    public void zmniejszBieg() throws SprzegloException {
        sprawdzSprzeglo();
        if(aktualnyBieg>0){
            aktualnyBieg--;
        }
    }
    private void sprawdzSprzeglo() throws SprzegloException {
        if(!sprzeglo.czyWcisniete()){
            throw new SprzegloException("Nie mozna zmienic biegu bez wcisnietego sprzegla");
        }
    }

    public int getBieg(){
        return  aktualnyBieg;
    }
    public Sprzeglo getSprzeglo(){
        return sprzeglo;
    }
    public int getIloscBiegow(){
        return iloscBiegow;
    }
    public double getAktPrzelozenie() {
        if (aktualnyBieg == 0) return 0;   // luz
        return przelozenia[aktualnyBieg - 1];
    }

    void zerujBieg(){
        aktualnyBieg=0;
    }

    @Override
    public String toString() {
        return "Skrzynia " + getNazwa() + ": bieg " + aktualnyBieg + "/" + iloscBiegow;
    }
}
