package systemplikow.model;

import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

class RejestrUzytkownikowTest {

    @Test
    void nowyRejestrJestPusty() {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();

        assertTrue(rejestr.czyPusty());
        assertFalse(rejestr.czyIstnieje("root"));
        assertNull(rejestr.znajdz("root"));
        assertTrue(rejestr.getUzytkownicy().isEmpty());
    }

    @Test
    void dodawanieIWyszukiwanieUzytkownikowDziala() {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        Uzytkownik root = new Uzytkownik("root", "admin", RolaUzytkownika.ADMINISTRATOR);
        Uzytkownik jan = new Uzytkownik("jan", "tajne", RolaUzytkownika.UZYTKOWNIK);

        rejestr.dodaj(root);
        rejestr.dodaj(jan);

        assertFalse(rejestr.czyPusty());
        assertTrue(rejestr.czyIstnieje("root"));
        assertTrue(rejestr.czyIstnieje("jan"));
        assertFalse(rejestr.czyIstnieje("anna"));
        assertFalse(rejestr.czyIstnieje(null));

        assertSame(root, rejestr.znajdz("root"));
        assertSame(jan, rejestr.znajdz("jan"));
        assertNull(rejestr.znajdz("anna"));
        assertNull(rejestr.znajdz(null));

        Collection<Uzytkownik> wszyscy = rejestr.getUzytkownicy();
        assertEquals(2, wszyscy.size());
        assertTrue(wszyscy.contains(root));
        assertTrue(wszyscy.contains(jan));
    }

    @Test
    void duplikatLoginuRzucaWyjatekINieNadpisujeKonta() {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        Uzytkownik pierwszy = new Uzytkownik("jan", "pierwsze", RolaUzytkownika.UZYTKOWNIK);
        Uzytkownik duplikat = new Uzytkownik("jan", "drugie", RolaUzytkownika.ADMINISTRATOR);

        rejestr.dodaj(pierwszy);

        assertThrows(IllegalArgumentException.class, () -> rejestr.dodaj(duplikat));
        assertSame(pierwszy, rejestr.znajdz("jan"));
        assertEquals(1, rejestr.getUzytkownicy().size());
        assertFalse(rejestr.znajdz("jan").czyAdministrator());
    }

    @Test
    void getUzytkownicyZwracaNiemodyfikowalnaKolekcje() {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        Uzytkownik jan = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);
        rejestr.dodaj(jan);

        Collection<Uzytkownik> kolekcja = rejestr.getUzytkownicy();
        assertThrows(UnsupportedOperationException.class, kolekcja::clear);
        assertEquals(1, rejestr.getUzytkownicy().size());
    }

    @Test
    void dodajNullRzucaNullPointerException() {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();

        assertThrows(NullPointerException.class, () -> rejestr.dodaj(null));
    }
}
