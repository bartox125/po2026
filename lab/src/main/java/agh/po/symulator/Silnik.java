package agh.po.symulator;

public class Silnik extends Komponent{
    static final int OBROTY_JALOWE = 800;
    int maxObroty;
    int obroty;

//    public Silnik(String producent, String model, int maxObroty) {
//        super(producent, model);
//        this.maxObroty = Math.max(0, maxObroty);
//        this.obroty = 0;
//    }

    public Silnik(String nazwa, int waga, double cena, int maxObroty) {
        super(nazwa, waga, cena);
        this.maxObroty = Math.max(0, maxObroty);
        this.obroty = 0;
    }

    void uruchom(){
        this.obroty=OBROTY_JALOWE;
    }
    void zatrzymaj(){
        this.obroty=0;
    }

    public void zwiekszObroty() throws SilnikException {
        sprawdzSilnik();
        if(obroty+100<=this.maxObroty){
            this.obroty+=100;
        }
    }

    public void zmniejszObroty() throws SilnikException{
        sprawdzSilnik();
        if(obroty-100>=OBROTY_JALOWE){
            this.obroty-=100;
        }
    }

    private void sprawdzSilnik() throws SilnikException{
        if (obroty==0){
            throw new SilnikException("Najpierw nalezy uruchomic samochód");
        }
    }

    public int getObroty(){
        return obroty;
    }
    public int getMaxObroty(){
        return maxObroty;
    }

    @Override
    public String toString() {
        return "Silnik " + nazwa + ": " + obroty + "/" + maxObroty + " obr/min";
    }
}
