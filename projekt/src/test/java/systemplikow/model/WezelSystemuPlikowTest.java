package systemplikow.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static systemplikow.model.Uprawnienie.*;


class WezelSystemuPlikowTest {

    private static final Uzytkownik ROOT = new Uzytkownik("root", "haslo", RolaUzytkownika.ADMINISTRATOR);
    private static final Uzytkownik JAN = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);

    // --- nazwa ---

    @Test
    void konstruktorUstawiaNazweIWlascicielaBezRodzica() {
        Plik plik = new Plik("a.txt", JAN, "x");

        assertEquals("a.txt", plik.getNazwa());
        assertSame(JAN, plik.getWlasciciel());
        assertNull(plik.getRodzic());
    }

    @Test
    void niepoprawnaNazwaWKonstruktorzeToIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Plik("", JAN, ""));
        assertThrows(IllegalArgumentException.class, () -> new Plik("   ", JAN, ""));
        assertThrows(IllegalArgumentException.class, () -> new Plik("a/b", JAN, ""));
        assertThrows(IllegalArgumentException.class, () -> new Katalog(".", JAN));
        assertThrows(IllegalArgumentException.class, () -> new Katalog("..", JAN));
        assertThrows(IllegalArgumentException.class, () -> new Katalog("//", JAN));
    }

    @Test
    void nullWKonstruktorzeToNullPointerException() {
        assertThrows(NullPointerException.class, () -> new Plik(null, JAN, ""));
        assertThrows(NullPointerException.class, () -> new Katalog("k", null));
    }

    @Test
    void nazwaUkosnikJestDozwolonaDlaKorzenia() {
        Katalog korzen = new Katalog("/", ROOT);

        assertEquals("/", korzen.getNazwa());
    }

    @Test
    void plikNieMozeMiecNazwyKorzenia() {
        assertThrows(IllegalArgumentException.class, () -> new Plik("/", JAN, ""));
    }

    @Test
    void ustawNazweNaUkosnikJestOdrzucanaTakzeBezRodzica() {
        Katalog katalog = new Katalog("k", JAN);
        Plik plik = new Plik("a.txt", JAN, "");

        assertThrows(IllegalArgumentException.class, () -> katalog.ustawNazwe("/"));
        assertThrows(IllegalArgumentException.class, () -> plik.ustawNazwe("/"));
        assertEquals("k", katalog.getNazwa());
        assertEquals("a.txt", plik.getNazwa());
    }

    @Test
    void ustawNazweZmieniaNazweISciezke() {
        Katalog korzen = new Katalog("/", ROOT);
        Plik plik = new Plik("a.txt", JAN, "");
        korzen.dodajDziecko(plik);

        plik.ustawNazwe("b.txt");

        assertEquals("b.txt", plik.getNazwa());
        assertEquals("/b.txt", plik.getSciezka());
        assertSame(plik, korzen.znajdzDziecko("b.txt"));
        assertNull(korzen.znajdzDziecko("a.txt"));
    }

    @Test
    void ustawNazweNaZajetaWTymSamymKatalogu() {
        Katalog katalog = new Katalog("k", JAN);
        Plik a = new Plik("a.txt", JAN, "");
        katalog.dodajDziecko(a);
        katalog.dodajDziecko(new Plik("b.txt", JAN, ""));

        assertThrows(IllegalArgumentException.class, () -> a.ustawNazwe("b.txt"));
        assertEquals("a.txt", a.getNazwa());
    }

    @Test
    void ustawNazweNaTeSamaNazweJestDozwolone() {
        Katalog katalog = new Katalog("k", JAN);
        Plik a = new Plik("a.txt", JAN, "");
        katalog.dodajDziecko(a);

        a.ustawNazwe("a.txt");

        assertEquals("a.txt", a.getNazwa());
    }

    @Test
    void ustawNazweOdrzucaNiepoprawneNazwy() {
        Katalog katalog = new Katalog("k", JAN);
        Plik a = new Plik("a.txt", JAN, "");
        katalog.dodajDziecko(a);

        assertThrows(IllegalArgumentException.class, () -> a.ustawNazwe(""));
        assertThrows(IllegalArgumentException.class, () -> a.ustawNazwe("x/y"));
        assertThrows(IllegalArgumentException.class, () -> a.ustawNazwe(".."));
        assertThrows(IllegalArgumentException.class, () -> a.ustawNazwe("/"));
        assertThrows(NullPointerException.class, () -> a.ustawNazwe(null));
        assertEquals("a.txt", a.getNazwa());
    }

    @Test
    void ustawNazweWezlaBezRodzicaSprawdzaTylkoPoprawnoscNazwy() {
        Plik plik = new Plik("a.txt", JAN, "");

        plik.ustawNazwe("b.txt");

        assertEquals("b.txt", plik.getNazwa());
        assertEquals("b.txt", plik.getSciezka());
        assertThrows(IllegalArgumentException.class, () -> plik.ustawNazwe("x/y"));
        assertThrows(IllegalArgumentException.class, () -> plik.ustawNazwe("."));
        assertEquals("b.txt", plik.getNazwa());
    }

    // --- getSciezka ---

    @Test
    void sciezkaKorzeniaToUkosnik() {
        assertEquals("/", new Katalog("/", ROOT).getSciezka());
    }

    @Test
    void sciezkaJestBezwzglednaOdKorzenia() {
        Katalog korzen = new Katalog("/", ROOT);
        Katalog home = new Katalog("home", ROOT);
        Katalog jan = new Katalog("jan", JAN);
        Plik notatki = new Plik("notatki.txt", JAN, "Kolokwium 12.11");
        korzen.dodajDziecko(home);
        home.dodajDziecko(jan);
        jan.dodajDziecko(notatki);

        assertEquals("/home", home.getSciezka());
        assertEquals("/home/jan", jan.getSciezka());
        assertEquals("/home/jan/notatki.txt", notatki.getSciezka());
    }

    @Test
    void sciezkaOdzwierciedlaPrzeniesienie() {
        Katalog korzen = new Katalog("/", ROOT);
        Katalog a = new Katalog("a", JAN);
        Katalog b = new Katalog("b", JAN);
        Plik plik = new Plik("p.txt", JAN, "");
        korzen.dodajDziecko(a);
        korzen.dodajDziecko(b);
        a.dodajDziecko(plik);

        a.usunDziecko(plik);
        b.dodajDziecko(plik);

        assertEquals("/b/p.txt", plik.getSciezka());
    }

    @Test
    void zmianaNazwyKataloguPosredniegoZmieniaSciezkiPotomkow() {
        Katalog korzen = new Katalog("/", ROOT);
        Katalog home = new Katalog("home", ROOT);
        Katalog jan = new Katalog("jan", JAN);
        Plik notatki = new Plik("notatki.txt", JAN, "");
        korzen.dodajDziecko(home);
        home.dodajDziecko(jan);
        jan.dodajDziecko(notatki);

        home.ustawNazwe("domy");

        assertEquals("/domy/jan", jan.getSciezka());
        assertEquals("/domy/jan/notatki.txt", notatki.getSciezka());
    }

    @Test
    void sciezkaWezlaOdlaczonegoJestWzgledna() {
        Katalog kopia = new Katalog("kopia", JAN);
        Plik plik = new Plik("a.txt", JAN, "");
        kopia.dodajDziecko(plik);

        assertEquals("kopia", kopia.getSciezka());
        assertEquals("kopia/a.txt", plik.getSciezka());
    }

    // --- właściciel ---

    @Test
    void setWlascicielZmieniaWlasciciela() {
        Plik plik = new Plik("a.txt", JAN, "");

        plik.setWlasciciel(ROOT);

        assertSame(ROOT, plik.getWlasciciel());
        assertThrows(NullPointerException.class, () -> plik.setWlasciciel(null));
        assertSame(ROOT, plik.getWlasciciel());
    }

    // --- prawa (D34) ---

    @Test
    void nowyWezelMaPrawaDomyslne() {
        assertEquals("rwxr-x", new Plik("a.txt", JAN, "").getPrawa().toString());
        assertEquals("rwxr-x", new Katalog("k", JAN).getPrawa().toString());
    }

    @Test
    void getPrawaZwracaKopie() {
        Plik plik = new Plik("a.txt", JAN, "");

        PrawaDostepu prawa = plik.getPrawa();
        prawa.nadaj(ZAPIS, false);

        assertNotSame(prawa, plik.getPrawa());
        assertFalse(plik.getPrawa().czyPozwala(ZAPIS, false));
    }

    @Test
    void setPrawaZapisujeKopie() {
        Plik plik = new Plik("a.txt", JAN, "");
        PrawaDostepu prawa = new PrawaDostepu();
        prawa.odbierz(WYKONANIE, true);

        plik.setPrawa(prawa);
        prawa.odbierz(ODCZYT, true); // zmiana po setPrawa nie może dotrzeć do węzła

        assertEquals("rw-r-x", plik.getPrawa().toString());
    }

    @Test
    void tenSamObiektPrawDlaDwochWezlowNieJestWspoldzielony() {
        // D34: ten sam obiekt przekazany dwóm węzłom; bez kopii w setPrawa zmiana obiektu dotarłaby do obu
        Plik a = new Plik("a.txt", JAN, "");
        Plik b = new Plik("b.txt", JAN, "");
        PrawaDostepu prawa = new PrawaDostepu();

        a.setPrawa(prawa);
        b.setPrawa(prawa);
        prawa.odbierz(ODCZYT, false);
        prawa.nadaj(ZAPIS, false);

        assertEquals("rwxr-x", a.getPrawa().toString());
        assertEquals("rwxr-x", b.getPrawa().toString());
    }

    @Test
    void setPrawaNullToNullPointerException() {
        Plik plik = new Plik("a.txt", JAN, "");

        assertThrows(NullPointerException.class, () -> plik.setPrawa(null));
        assertEquals("rwxr-x", plik.getPrawa().toString());
    }

    // --- czyLezyWPoddrzewie ---

    @Test
    void wezelLezyWPoddrzewieSamegoSiebie() {
        Katalog k = new Katalog("k", JAN);

        assertTrue(k.czyLezyWPoddrzewie(k));
    }

    @Test
    void potomekLezyWPoddrzewiePrzodka() {
        Katalog korzen = new Katalog("/", ROOT);
        Katalog a = new Katalog("a", JAN);
        Katalog b = new Katalog("b", JAN);
        Plik plik = new Plik("p.txt", JAN, "");
        korzen.dodajDziecko(a);
        a.dodajDziecko(b);
        b.dodajDziecko(plik);

        assertTrue(b.czyLezyWPoddrzewie(a));
        assertTrue(plik.czyLezyWPoddrzewie(a));
        assertTrue(plik.czyLezyWPoddrzewie(korzen));
    }

    @Test
    void przodekIRodzenstwoNieLezaWPoddrzewie() {
        Katalog korzen = new Katalog("/", ROOT);
        Katalog a = new Katalog("a", JAN);
        Katalog b = new Katalog("b", JAN);
        Katalog podA = new Katalog("pod", JAN);
        korzen.dodajDziecko(a);
        korzen.dodajDziecko(b);
        a.dodajDziecko(podA);

        assertFalse(a.czyLezyWPoddrzewie(podA)); // przodek nie leży w poddrzewie potomka
        assertFalse(korzen.czyLezyWPoddrzewie(a));
        assertFalse(b.czyLezyWPoddrzewie(a));     // rodzeństwo
        assertFalse(podA.czyLezyWPoddrzewie(b));
    }

    @Test
    void czyLezyWPoddrzewieNullToNullPointerException() {
        assertThrows(NullPointerException.class, () -> new Katalog("k", JAN).czyLezyWPoddrzewie(null));
    }

    // --- czyKatalog ---

    @Test
    void czyKatalogRozrozniaPlikIKatalog() {
        assertFalse(new Plik("a.txt", JAN, "").czyKatalog());
        assertTrue(new Katalog("k", JAN).czyKatalog());
    }
}
