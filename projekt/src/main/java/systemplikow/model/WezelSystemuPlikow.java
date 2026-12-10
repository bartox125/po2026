package systemplikow.model;

import java.util.Objects;

/**
 * Wspólny typ pliku i katalogu (wzorzec Composite, D3). Węzeł zna swoją nazwę, katalog nadrzędny,
 * właściciela i prawa dostępu. Nie sprawdza uprawnień (to robi {@code KontrolaDostepu}, reguła 3), pilnuje
 * tylko spójności drzewa: poprawnej nazwy i braku dwóch elementów o tej samej nazwie w jednym katalogu.
 * <p>
 * Naruszenie tych zasad to błąd programisty, więc kończy się {@link IllegalArgumentException}.
 * {@code SystemPlikow} sprawdza warunki wcześniej i zgłasza użytkownikowi {@code BladOperacjiException}.
 */
public abstract class WezelSystemuPlikow {

    private String nazwa;
    private Katalog rodzic;
    private Uzytkownik wlasciciel;
    private PrawaDostepu prawa = new PrawaDostepu();

    /**
     * Nowy węzeł bez rodzica, z domyślnymi prawami {@code rwxr-x} (D19, D34).
     *
     * @param nazwa nazwa bez znaku {@code /}, różna od {@code .} i {@code ..}; wyjątkiem jest nazwa {@code /}
     *              zarezerwowana dla katalogu głównego (D18, D36), który nie może mieć rodzica;
     *              {@link Plik} nie może jej dostać
     */
    protected WezelSystemuPlikow(String nazwa, Uzytkownik wlasciciel) {
        this.nazwa = sprawdzNazwe(nazwa);
        this.wlasciciel = Objects.requireNonNull(wlasciciel, "wlasciciel");
    }

    public String getNazwa() {
        return nazwa;
    }

    /**
     * Zmienia nazwę węzła. Nowa nazwa nie może być nazwą {@code /} (nadaje się ją tylko w konstruktorze
     * korzenia, D36), a gdy węzeł leży w katalogu, nie może też być zajęta przez inny element tego katalogu.
     * Ochronę korzenia (D27) zapewnia {@code SystemPlikow}.
     */
    public void ustawNazwe(String nowaNazwa) {
        String nowa = sprawdzNazwe(nowaNazwa);
        if (czyNazwaKorzenia(nowa)) {
            throw new IllegalArgumentException("Nazwa \"/\" jest zarezerwowana dla katalogu głównego");
        }
        if (rodzic != null) {
            WezelSystemuPlikow zajety = rodzic.znajdzDziecko(nowa);
            if (zajety != null && zajety != this) {
                throw new IllegalArgumentException("W katalogu jest już element o nazwie \"" + nowa + "\"");
            }
        }
        nazwa = nowa;
    }

    /**
     * Ścieżka bezwzględna liczona od korzenia drzewa, np. {@code /}, {@code /home}, {@code /home/jan/notatki.txt}.
     * Dla węzła spoza drzewa z {@code /} (bez rodzica) jest to sama nazwa, a dla jego potomków
     * ścieżka względna, np. {@code kopia/a.txt}.
     */
    public String getSciezka() {
        if (rodzic == null) {
            return nazwa;
        }
        String sciezkaRodzica = rodzic.getSciezka();
        return sciezkaRodzica.endsWith("/") ? sciezkaRodzica + nazwa : sciezkaRodzica + "/" + nazwa;
    }

    /** Katalog nadrzędny albo {@code null} dla korzenia i węzła odłączonego od drzewa. */
    public Katalog getRodzic() {
        return rodzic;
    }

    /**
     * Ustawia katalog nadrzędny. Wołają to {@link Katalog#dodajDziecko} i {@link Katalog#usunDziecko},
     * żeby lista dzieci i rodzic były zgodne. Samo wywołanie nie dopisuje węzła do listy dzieci.
     */
    public void setRodzic(Katalog rodzic) {
        this.rodzic = rodzic;
    }

    public Uzytkownik getWlasciciel() {
        return wlasciciel;
    }

    /** Zmienia właściciela (krotność 1, więc {@code null} jest niedozwolony). Uprawnienia sprawdza fasada (D8). */
    public void setWlasciciel(Uzytkownik wlasciciel) {
        this.wlasciciel = Objects.requireNonNull(wlasciciel, "wlasciciel");
    }

    /**
     * Kopia praw węzła (D34). Zmiana kopii nie wpływa na węzeł: żeby zmienić prawa, trzeba zmodyfikować kopię
     * i przekazać ją do {@link #setPrawa} (w praktyce przez {@code SystemPlikow.zmienPrawa}).
     */
    public PrawaDostepu getPrawa() {
        return new PrawaDostepu(prawa);
    }

    /** Zapisuje kopię podanych praw (D34), więc węzeł nie współdzieli obiektu z wywołującym. */
    public void setPrawa(PrawaDostepu prawa) {
        this.prawa = new PrawaDostepu(Objects.requireNonNull(prawa, "prawa"));
    }

    /**
     * Czy ten węzeł to {@code korzenPoddrzewa} albo jeden z jego potomków. Służy do wykrycia cyklu przy
     * przenoszeniu: {@code cel.czyLezyWPoddrzewie(zrodlo)} jest {@code true}, gdy katalog miałby trafić
     * do samego siebie lub do swojego podkatalogu.
     */
    public boolean czyLezyWPoddrzewie(WezelSystemuPlikow korzenPoddrzewa) {
        Objects.requireNonNull(korzenPoddrzewa, "korzenPoddrzewa");
        for (WezelSystemuPlikow w = this; w != null; w = w.rodzic) {
            if (w == korzenPoddrzewa) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean czyKatalog();

    /** Plik: liczba znaków treści. Katalog: suma rozmiarów całej zawartości. */
    public abstract int getRozmiar();

    /** Nazwa {@code /} jest jedyną poprawną nazwą zawierającą ukośnik, więc tak rozpoznaje się korzeń. */
    static boolean czyNazwaKorzenia(String nazwa) {
        return "/".equals(nazwa);
    }

    private static String sprawdzNazwe(String nazwa) {
        Objects.requireNonNull(nazwa, "nazwa");
        if (czyNazwaKorzenia(nazwa)) {
            return nazwa;
        }
        if (nazwa.isBlank()) {
            throw new IllegalArgumentException("Nazwa nie może być pusta");
        }
        if (nazwa.contains("/")) {
            throw new IllegalArgumentException("Nazwa nie może zawierać znaku \"/\": " + nazwa);
        }
        if (nazwa.equals(".") || nazwa.equals("..")) {
            throw new IllegalArgumentException("Nazwy \".\" i \"..\" są zarezerwowane");
        }
        return nazwa;
    }
}
