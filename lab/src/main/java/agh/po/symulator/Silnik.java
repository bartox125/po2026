package agh.po.symulator;

public class Silnik extends Komponent{
    static final int OBROTY_JALOWE = 1000;

    int maxObroty;
    int obroty;

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        this.maxObroty = Math.max(0, maxObroty);
        this.obroty = 0;
    }

    void uruchom(){
        this.obroty=OBROTY_JALOWE;
    }
    void zatrzymaj(){
        this.obroty=0;
    }

    public void zwiekszObroty(){
        if(obroty+100<this.maxObroty){
            this.obroty+=100;
        }
    }
    public void zmniejszObroty(){
        if(obroty-100>=OBROTY_JALOWE){
            this.obroty-=100;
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
        return "Silnik " + producent + " " + model + ": " + obroty + "/" + maxObroty + " obr/min";
    }
}
