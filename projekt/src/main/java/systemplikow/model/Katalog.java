package systemplikow.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Węzeł złożony drzewa (Composite, D3): przechowuje dzieci w kolejności dodania. Dodawanie i usuwanie dziecka
 * ustawia jego rodzica, więc obie strony relacji są zawsze zgodne. Uprawnień nie sprawdza (reguła 3).
 */
public class Katalog extends WezelSystemuPlikow {

    private final List<WezelSystemuPlikow> dzieci = new ArrayList<>();

    public Katalog(String nazwa, Uzytkownik wlasciciel) {
        super(nazwa, wlasciciel);
    }

    /**
     * Dopisuje węzeł do katalogu i ustawia mu rodzica na {@code this}. Gdy węzeł ma już innego rodzica, najpierw
     * zostaje z niego odłączony ({@link #usunDziecko}), więc węzeł nigdy nie leży na dwóch listach dzieci naraz.
     * Odłączenie następuje dopiero po pomyślnym sprawdzeniu warunków: gdy dodanie się nie uda, węzeł zostaje
     * w starym katalogu.
     *
     * @throws IllegalArgumentException gdy nazwa jest zajęta (także gdy węzeł już jest dzieckiem tego katalogu),
     *                                  węzeł to korzeń ({@code /}) albo katalog miałby trafić do samego siebie
     *                                  lub swojego potomka
     */
    public void dodajDziecko(WezelSystemuPlikow wezel) {
        Objects.requireNonNull(wezel, "wezel");
        if (czyNazwaKorzenia(wezel.getNazwa())) {
            throw new IllegalArgumentException("Katalog główny nie może być dzieckiem innego katalogu");
        }
        if (czyLezyWPoddrzewie(wezel)) {
            throw new IllegalArgumentException("Nie można dodać katalogu do niego samego ani do jego podkatalogu");
        }
        if (znajdzDziecko(wezel.getNazwa()) != null) {
            throw new IllegalArgumentException("W katalogu jest już element o nazwie \"" + wezel.getNazwa() + "\"");
        }
        Katalog poprzedniRodzic = wezel.getRodzic();
        if (poprzedniRodzic != null) {
            poprzedniRodzic.usunDziecko(wezel);
        }
        dzieci.add(wezel);
        wezel.setRodzic(this);
    }

    /** Odłącza dziecko i zeruje mu rodzica. Węzeł, który nie jest dzieckiem tego katalogu, jest pomijany. */
    public void usunDziecko(WezelSystemuPlikow wezel) {
        if (dzieci.remove(wezel)) {
            wezel.setRodzic(null);
        }
    }

    /** Dziecko o podanej nazwie (wielkość liter ma znaczenie, jak w Uniksie) albo {@code null}. */
    public WezelSystemuPlikow znajdzDziecko(String nazwa) {
        for (WezelSystemuPlikow dziecko : dzieci) {
            if (dziecko.getNazwa().equals(nazwa)) {
                return dziecko;
            }
        }
        return null;
    }

    /**
     * Niezmienna kopia listy dzieci w kolejności dodania. Można po niej iterować i w tym czasie wołać
     * {@link #dodajDziecko} / {@link #usunDziecko}; lista nie służy do zmiany zawartości katalogu.
     */
    public List<WezelSystemuPlikow> getDzieci() {
        return List.copyOf(dzieci);
    }

    public boolean czyPusty() {
        return dzieci.isEmpty();
    }

    /** Liczba wszystkich elementów w poddrzewie, bez samego katalogu (wynik {@code usunKatalogRekurencyjnie}). */
    public int policzPotomkow() {
        int liczba = 0;
        for (WezelSystemuPlikow dziecko : dzieci) {
            liczba++;
            if (dziecko instanceof Katalog podkatalog) {
                liczba += podkatalog.policzPotomkow();
            }
        }
        return liczba;
    }

    @Override
    public boolean czyKatalog() {
        return true;
    }

    /** Suma rozmiarów całej zawartości (rekurencyjnie); pusty katalog ma rozmiar 0. */
    @Override
    public int getRozmiar() {
        int rozmiar = 0;
        for (WezelSystemuPlikow dziecko : dzieci) {
            rozmiar += dziecko.getRozmiar();
        }
        return rozmiar;
    }
}
