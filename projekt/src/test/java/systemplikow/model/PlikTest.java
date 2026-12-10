package systemplikow.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlikTest {

    private static final Uzytkownik JAN = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);

    @Test
    void odczytajZwracaTrescZKonstruktora() {
        Plik plik = new Plik("notatki.txt", JAN, "Kolokwium 12.11");

        assertEquals("Kolokwium 12.11", plik.odczytaj());
    }

    @Test
    void zapiszZastepujeCalaTresc() {
        Plik plik = new Plik("a.txt", JAN, "stara");

        plik.zapisz("nowa treść");

        assertEquals("nowa treść", plik.odczytaj());
    }

    @Test
    void nullJakoTrescToPustyPlik() {
        Plik plik = new Plik("a.txt", JAN, null);
        assertEquals("", plik.odczytaj());
        assertEquals(0, plik.getRozmiar());

        plik.zapisz("x");
        plik.zapisz(null);
        assertEquals("", plik.odczytaj());
    }

    @Test
    void rozmiarToLiczbaZnakowTresci() {
        assertEquals(0, new Plik("a.txt", JAN, "").getRozmiar());
        assertEquals(5, new Plik("a.txt", JAN, "abcde").getRozmiar());
        assertEquals(4, new Plik("a.txt", JAN, "żółw").getRozmiar()); // znaki, nie bajty UTF-8
    }

    @Test
    void rozmiarZmieniaSiePoZapisie() {
        Plik plik = new Plik("a.txt", JAN, "ab");

        plik.zapisz("abcdef");

        assertEquals(6, plik.getRozmiar());
    }

    @Test
    void plikNieJestKatalogiem() {
        assertFalse(new Plik("a.txt", JAN, "").czyKatalog());
    }
}
