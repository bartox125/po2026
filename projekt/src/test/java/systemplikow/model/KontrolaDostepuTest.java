package systemplikow.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import systemplikow.wyjatki.BrakUprawnienException;

import static org.junit.jupiter.api.Assertions.*;
import static systemplikow.model.Uprawnienie.*;

public class KontrolaDostepuTest {
    private static final Uzytkownik admin = new Uzytkownik("root", "haslo", RolaUzytkownika.ADMINISTRATOR);
    private static final Uzytkownik jan = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);
    private static final Uzytkownik anna = new Uzytkownik("anna", "haslo", RolaUzytkownika.UZYTKOWNIK);


    private final Plik plikJana = new Plik("notatki.txt", jan, "treść");

    private final KontrolaDostepu kontrola = new KontrolaDostepu();

    @Test
    void wlascicielMozeWszystko() {
        assertTrue(kontrola.czyMaDostep(jan, plikJana, ODCZYT));
        assertTrue(kontrola.czyMaDostep(jan, plikJana, ZAPIS));
        assertTrue(kontrola.czyMaDostep(jan, plikJana, WYKONANIE));
    }

    @Test
    void obcyMozeCzytacIWykonywacAleNiePisac() {
        assertTrue(kontrola.czyMaDostep(anna, plikJana, ODCZYT));
        assertFalse(kontrola.czyMaDostep(anna, plikJana, ZAPIS));
        assertTrue(kontrola.czyMaDostep(anna, plikJana, WYKONANIE));
    }
    @Test
    void obcyMozePisacGdyPozostaliDostanaZapis() {
        PrawaDostepu prawa = new PrawaDostepu();
        prawa.nadaj(ZAPIS, false);
        plikJana.setPrawa(prawa);

        assertTrue(kontrola.czyMaDostep(anna, plikJana, ZAPIS));
    }

    @Test
    void wlascicielBezOdczytuNiePrzeczytaChociazObcyMoze() {
        PrawaDostepu prawa = new PrawaDostepu();
        prawa.odbierz(ODCZYT, true);
        plikJana.setPrawa(prawa);

        assertFalse(kontrola.czyMaDostep(jan, plikJana, ODCZYT));
        assertTrue(kontrola.czyMaDostep(anna, plikJana, ODCZYT));
    }

    @Test
    void administratorMozePisacChociazNiktNieMaZapisu() {
        PrawaDostepu prawa = new PrawaDostepu();
        prawa.odbierz(ZAPIS, true); // pozostali nie mają ZAPIS domyślnie
        plikJana.setPrawa(prawa);

        assertTrue(kontrola.czyMaDostep(admin, plikJana, ZAPIS));
    }
    @Test
    void wymagajPrzepuszczaGdyJestPrawo() {
        assertDoesNotThrow(() -> kontrola.wymagaj(anna, plikJana, ODCZYT));
    }

    @Test
    void wymagajRzucaWyjatekGdyBrakPrawa() {
        assertThrows(BrakUprawnienException.class, () -> kontrola.wymagaj(anna, plikJana, ZAPIS));
    }

    @Test
    void wlascicielPrzechodzi() {
        assertDoesNotThrow(() -> kontrola.wymagajWlascicielaLubAdministratora(jan, plikJana));
    }

    @Test
    void wlascicielPrzechodziNawetBezZadnychPraw() {
        PrawaDostepu prawa = new PrawaDostepu();
        prawa.odbierz(ODCZYT, true);
        prawa.odbierz(ZAPIS, true);
        prawa.odbierz(WYKONANIE, true);
        plikJana.setPrawa(prawa);

        assertDoesNotThrow(() -> kontrola.wymagajWlascicielaLubAdministratora(jan, plikJana));
    }

    @Test
    void administratorPrzechodziChociazNieJestWlascicielem() {
        assertDoesNotThrow(() -> kontrola.wymagajWlascicielaLubAdministratora(admin, plikJana));
    }

    @Test
    void obcyNiePrzechodziNawetZPelnymiPrawami() {
        PrawaDostepu prawa = new PrawaDostepu();
        prawa.nadaj(ZAPIS, false); // pozostali mają teraz rwx
        plikJana.setPrawa(prawa);

        assertThrows(BrakUprawnienException.class,
                () -> kontrola.wymagajWlascicielaLubAdministratora(anna, plikJana));
    }

    @Test
    void wymagajAdministratoraPrzepuszczaAdministratora() {
        assertDoesNotThrow(() -> kontrola.wymagajAdministratora(admin));
    }

    @Test
    void wymagajAdministratoraOdrzucaZwyklegoUzytkownika() {
        assertThrows(BrakUprawnienException.class, () -> kontrola.wymagajAdministratora(jan));
    }
}
