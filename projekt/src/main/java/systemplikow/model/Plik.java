package systemplikow.model;

/**
 * Liść drzewa: plik z treścią tekstową. Odczyt i zapis nie sprawdzają uprawnień, robi to
 * {@code SystemPlikow.odczytajPlik} / {@code zapiszPlik} przez {@code KontrolaDostepu} (D8a).
 */
public class Plik extends WezelSystemuPlikow {

    private String tresc;

    /** @param tresc treść pliku; {@code null} oznacza pusty plik */
    public Plik(String nazwa, Uzytkownik wlasciciel, String tresc) {
        super(nazwa, wlasciciel);
        this.tresc = tresc == null ? "" : tresc;
    }

    public String odczytaj() {
        return tresc;
    }

    /** Zastępuje całą treść; {@code null} czyści plik. */
    public void zapisz(String tresc) {
        this.tresc = tresc == null ? "" : tresc;
    }

    @Override
    public boolean czyKatalog() {
        return false;
    }

    /** Liczba znaków treści. */
    @Override
    public int getRozmiar() {
        return tresc.length();
    }
}
