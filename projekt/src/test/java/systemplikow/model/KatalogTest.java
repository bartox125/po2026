package systemplikow.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KatalogTest {

    private static final Uzytkownik ROOT = new Uzytkownik("root", "haslo", RolaUzytkownika.ADMINISTRATOR);
    private static final Uzytkownik JAN = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);

    // --- dodajDziecko ---

    @Test
    void dodajDzieckoUstawiaRodzica() {
        Katalog katalog = new Katalog("k", JAN);
        Plik plik = new Plik("a.txt", JAN, "");

        katalog.dodajDziecko(plik);

        assertSame(katalog, plik.getRodzic());
        assertEquals(List.of(plik), katalog.getDzieci());
        assertFalse(katalog.czyPusty());
    }

    @Test
    void dzieciSaWKolejnosciDodania() {
        Katalog katalog = new Katalog("k", JAN);
        Plik c = new Plik("c.txt", JAN, "");
        Katalog a = new Katalog("a", JAN);
        Plik b = new Plik("b.txt", JAN, "");

        katalog.dodajDziecko(c);
        katalog.dodajDziecko(a);
        katalog.dodajDziecko(b);

        assertEquals(List.of(c, a, b), katalog.getDzieci());
    }

    @Test
    void dodajDzieckoOZajetejNazwieToIllegalArgumentException() {
        Katalog katalog = new Katalog("k", JAN);
        Plik pierwszy = new Plik("a", JAN, "");
        Katalog drugi = new Katalog("a", JAN); // plik i katalog dzielą przestrzeń nazw
        katalog.dodajDziecko(pierwszy);

        assertThrows(IllegalArgumentException.class, () -> katalog.dodajDziecko(drugi));
        assertNull(drugi.getRodzic());
        assertEquals(List.of(pierwszy), katalog.getDzieci());
    }

    @Test
    void dodanieTegoSamegoWezlaDwaRazyJestOdrzucane() {
        Katalog katalog = new Katalog("k", JAN);
        Plik plik = new Plik("a.txt", JAN, "");
        katalog.dodajDziecko(plik);

        assertThrows(IllegalArgumentException.class, () -> katalog.dodajDziecko(plik));
        assertEquals(1, katalog.getDzieci().size());
    }

    @Test
    void nazwyRozrozniajaWielkoscLiter() {
        Katalog katalog = new Katalog("k", JAN);

        katalog.dodajDziecko(new Plik("a.txt", JAN, ""));
        katalog.dodajDziecko(new Plik("A.txt", JAN, ""));

        assertEquals(2, katalog.getDzieci().size());
    }

    @Test
    void katalogNieMozeBycDzieckiemSamegoSiebieAniPotomka() {
        Katalog a = new Katalog("a", JAN);
        Katalog b = new Katalog("b", JAN);
        a.dodajDziecko(b);

        assertThrows(IllegalArgumentException.class, () -> a.dodajDziecko(a));
        assertThrows(IllegalArgumentException.class, () -> b.dodajDziecko(a));
        assertNull(a.getRodzic());
    }

    @Test
    void korzenNieMozeBycDzieckiem() {
        Katalog katalog = new Katalog("k", JAN);

        assertThrows(IllegalArgumentException.class, () -> katalog.dodajDziecko(new Katalog("/", ROOT)));
    }

    @Test
    void dodajDzieckoOdlaczaWezelOdPoprzedniegoRodzica() {
        Katalog a = new Katalog("a", JAN);
        Katalog b = new Katalog("b", JAN);
        Plik plik = new Plik("p.txt", JAN, "abc");
        a.dodajDziecko(plik);

        b.dodajDziecko(plik);

        assertSame(b, plik.getRodzic());
        assertTrue(a.czyPusty());
        assertEquals(List.of(plik), b.getDzieci());
        assertEquals(0, a.getRozmiar());
        assertEquals(3, b.getRozmiar());
    }

    @Test
    void usuniecieZeStaregoRodzicaPoPrzeniesieniuNieZerujeNowegoRodzica() {
        Katalog a = new Katalog("a", JAN);
        Katalog b = new Katalog("b", JAN);
        Plik plik = new Plik("p.txt", JAN, "");
        a.dodajDziecko(plik);
        b.dodajDziecko(plik);

        a.usunDziecko(plik); // plik nie jest już dzieckiem a, więc nic się nie dzieje

        assertSame(b, plik.getRodzic());
        assertEquals("b/p.txt", plik.getSciezka());
    }

    @Test
    void nieudaneDodanieZostawiaWezelWStarymKatalogu() {
        Katalog a = new Katalog("a", JAN);
        Katalog b = new Katalog("b", JAN);
        Plik plik = new Plik("p.txt", JAN, "");
        a.dodajDziecko(plik);
        b.dodajDziecko(new Plik("p.txt", JAN, ""));

        assertThrows(IllegalArgumentException.class, () -> b.dodajDziecko(plik));

        assertSame(a, plik.getRodzic());
        assertEquals(List.of(plik), a.getDzieci());
        assertEquals(1, b.getDzieci().size());
    }

    @Test
    void nieudaneDodanieZPowoduCykluZostawiaKatalogWStarymMiejscu() {
        Katalog korzen = new Katalog("/", ROOT);
        Katalog a = new Katalog("a", JAN);
        Katalog pod = new Katalog("pod", JAN);
        korzen.dodajDziecko(a);
        a.dodajDziecko(pod);

        assertThrows(IllegalArgumentException.class, () -> pod.dodajDziecko(a));

        assertSame(korzen, a.getRodzic());
        assertEquals(List.of(a), korzen.getDzieci());
        assertEquals("/a/pod", pod.getSciezka());
    }

    @Test
    void dodajDzieckoNullToNullPointerException() {
        assertThrows(NullPointerException.class, () -> new Katalog("k", JAN).dodajDziecko(null));
    }

    // --- usunDziecko ---

    @Test
    void usunDzieckoZerujeRodzica() {
        Katalog katalog = new Katalog("k", JAN);
        Plik plik = new Plik("a.txt", JAN, "");
        katalog.dodajDziecko(plik);

        katalog.usunDziecko(plik);

        assertNull(plik.getRodzic());
        assertTrue(katalog.czyPusty());
        assertNull(katalog.znajdzDziecko("a.txt"));
    }

    @Test
    void usunDzieckoKtoreNieJestDzieckiemNicNieZmienia() {
        Katalog a = new Katalog("a", JAN);
        Katalog b = new Katalog("b", JAN);
        Plik plik = new Plik("p.txt", JAN, "");
        a.dodajDziecko(plik);

        b.usunDziecko(plik);

        assertSame(a, plik.getRodzic()); // obcy katalog nie może odłączyć węzła
        assertEquals(List.of(plik), a.getDzieci());
    }

    @Test
    void usunDzieckoNullNicNieZmienia() {
        Katalog katalog = new Katalog("k", JAN);
        katalog.dodajDziecko(new Plik("a.txt", JAN, ""));

        assertDoesNotThrow(() -> katalog.usunDziecko(null));
        assertEquals(1, katalog.getDzieci().size());
    }

    @Test
    void usunDzieckoOdlaczaCalePoddrzewo() {
        Katalog korzen = new Katalog("/", ROOT);
        Katalog k = new Katalog("k", JAN);
        Plik p = new Plik("p.txt", JAN, "");
        korzen.dodajDziecko(k);
        k.dodajDziecko(p);

        korzen.usunDziecko(k);

        assertFalse(p.czyLezyWPoddrzewie(korzen));
        assertEquals("k/p.txt", p.getSciezka());
    }

    @Test
    void przeniesienieUsunPotemDodaj() {
        Katalog zrodlo = new Katalog("z", JAN);
        Katalog cel = new Katalog("c", JAN);
        Plik plik = new Plik("a.txt", JAN, "");
        zrodlo.dodajDziecko(plik);

        zrodlo.usunDziecko(plik);
        cel.dodajDziecko(plik);

        assertSame(cel, plik.getRodzic());
        assertTrue(zrodlo.czyPusty());
        assertSame(plik, cel.znajdzDziecko("a.txt"));
    }

    // --- znajdzDziecko ---

    @Test
    void znajdzDzieckoZwracaWezelLubNull() {
        Katalog katalog = new Katalog("k", JAN);
        Plik plik = new Plik("a.txt", JAN, "");
        Katalog pod = new Katalog("pod", JAN);
        katalog.dodajDziecko(plik);
        katalog.dodajDziecko(pod);

        assertSame(plik, katalog.znajdzDziecko("a.txt"));
        assertSame(pod, katalog.znajdzDziecko("pod"));
        assertNull(katalog.znajdzDziecko("brak"));
        assertNull(katalog.znajdzDziecko(null));
    }

    @Test
    void znajdzDzieckoNieSzukaWGlab() {
        Katalog katalog = new Katalog("k", JAN);
        Katalog pod = new Katalog("pod", JAN);
        katalog.dodajDziecko(pod);
        pod.dodajDziecko(new Plik("gleboko.txt", JAN, ""));

        assertNull(katalog.znajdzDziecko("gleboko.txt"));
    }

    // --- getDzieci ---

    @Test
    void getDzieciJestNiezmienna() {
        Katalog katalog = new Katalog("k", JAN);
        katalog.dodajDziecko(new Plik("a.txt", JAN, ""));

        List<WezelSystemuPlikow> dzieci = katalog.getDzieci();

        assertThrows(UnsupportedOperationException.class, () -> dzieci.add(new Plik("b.txt", JAN, "")));
        assertThrows(UnsupportedOperationException.class, dzieci::clear);
        assertEquals(1, katalog.getDzieci().size());
    }

    @Test
    void moznaUsuwacDzieciIterujacPoGetDzieci() {
        // tak wczytajKatalogDomowy podmienia zawartość katalogu domowego (02-sekwencja-wczytaj-katalog-domowy)
        Katalog domowy = new Katalog("jan", JAN);
        domowy.dodajDziecko(new Plik("stary1.txt", JAN, ""));
        domowy.dodajDziecko(new Plik("stary2.txt", JAN, ""));
        Katalog nowy = new Katalog("jan", JAN);
        Plik nowyPlik = new Plik("nowy.txt", JAN, "");
        nowy.dodajDziecko(nowyPlik);

        for (WezelSystemuPlikow dziecko : domowy.getDzieci()) {
            domowy.usunDziecko(dziecko);
        }
        for (WezelSystemuPlikow dziecko : nowy.getDzieci()) {
            domowy.dodajDziecko(dziecko);
        }

        assertEquals(List.of(nowyPlik), domowy.getDzieci());
        assertSame(domowy, nowyPlik.getRodzic());
        assertEquals("jan/nowy.txt", nowyPlik.getSciezka());
        assertTrue(nowy.czyPusty()); // dodajDziecko odłączył dziecko od wczytanego katalogu
    }

    // --- czyPusty ---

    @Test
    void nowyKatalogJestPusty() {
        assertTrue(new Katalog("k", JAN).czyPusty());
    }

    // --- policzPotomkow ---

    @Test
    void policzPotomkowPustegoKataloguToZero() {
        assertEquals(0, new Katalog("k", JAN).policzPotomkow());
    }

    @Test
    void policzPotomkowLiczyCalePoddrzewoBezSiebie() {
        Katalog k = new Katalog("k", JAN);
        Katalog a = new Katalog("a", JAN);
        Katalog b = new Katalog("b", JAN);
        Katalog pusty = new Katalog("pusty", JAN);
        k.dodajDziecko(a);
        k.dodajDziecko(new Plik("1.txt", JAN, ""));
        a.dodajDziecko(b);
        a.dodajDziecko(new Plik("2.txt", JAN, ""));
        b.dodajDziecko(new Plik("3.txt", JAN, ""));
        b.dodajDziecko(pusty);

        // a, 1.txt, b, 2.txt, 3.txt, pusty
        assertEquals(6, k.policzPotomkow());
        assertEquals(4, a.policzPotomkow());
        assertEquals(0, pusty.policzPotomkow());
    }

    // --- getRozmiar ---

    @Test
    void rozmiarPustegoKataloguToZero() {
        assertEquals(0, new Katalog("k", JAN).getRozmiar());
    }

    @Test
    void rozmiarKataloguToSumaRozmiarowZawartosci() {
        Katalog k = new Katalog("k", JAN);
        Katalog pod = new Katalog("pod", JAN);
        k.dodajDziecko(new Plik("a.txt", JAN, "abc"));     // 3
        k.dodajDziecko(pod);
        pod.dodajDziecko(new Plik("b.txt", JAN, "12345")); // 5
        pod.dodajDziecko(new Katalog("pusty", JAN));       // 0

        assertEquals(5, pod.getRozmiar());
        assertEquals(8, k.getRozmiar());
    }

    @Test
    void rozmiarKataloguAktualizujeSiePoZmianieTresci() {
        Katalog k = new Katalog("k", JAN);
        Plik plik = new Plik("a.txt", JAN, "ab");
        k.dodajDziecko(plik);

        plik.zapisz("abcdef");

        assertEquals(6, k.getRozmiar());
    }
}
