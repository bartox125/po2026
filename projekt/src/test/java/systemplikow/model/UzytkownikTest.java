package systemplikow.model;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class UzytkownikTest {

    @Test
    void hasloNieJestPrzechowywaneJawnieWPolachObiektu() throws IllegalAccessException {
        String jawneHaslo = "BardzoTajneHaslo123!";
        Uzytkownik uzytkownik = new Uzytkownik("jan", jawneHaslo, RolaUzytkownika.UZYTKOWNIK);

        for (Field pole : Uzytkownik.class.getDeclaredFields()) {
            pole.setAccessible(true);
            Object wartosc = pole.get(uzytkownik);
            assertNotEquals(jawneHaslo, wartosc, "Pole " + pole.getName() + " nie może przechowywać jawnego hasła");
            if ("hashHasla".equals(pole.getName())) {
                assertInstanceOf(String.class, wartosc);
                String hash = (String) wartosc;
                assertTrue(hash.startsWith("$2"), "Hash powinien być w formacie BCrypt");
                assertFalse(hash.contains(jawneHaslo));
            }
        }
    }

    @Test
    void sprawdzHasloAkceptujePoprawneIOdrzucaBledneOrazNull() {
        Uzytkownik uzytkownik = new Uzytkownik("jan", "tajne123", RolaUzytkownika.UZYTKOWNIK);

        assertTrue(uzytkownik.sprawdzHaslo("tajne123"));
        assertFalse(uzytkownik.sprawdzHaslo("inneHaslo"));
        assertFalse(uzytkownik.sprawdzHaslo(""));
        assertFalse(uzytkownik.sprawdzHaslo(null));
    }

    @Test
    void ustawHasloZmieniaHashIOdrzucaStareHaslo() throws IllegalAccessException, NoSuchFieldException {
        Uzytkownik uzytkownik = new Uzytkownik("root", "stareHaslo", RolaUzytkownika.ADMINISTRATOR);
        Field poleHash = Uzytkownik.class.getDeclaredField("hashHasla");
        poleHash.setAccessible(true);
        String staryHash = (String) poleHash.get(uzytkownik);

        uzytkownik.ustawHaslo("noweHaslo");
        String nowyHash = (String) poleHash.get(uzytkownik);

        assertNotEquals(staryHash, nowyHash);
        assertNotEquals("noweHaslo", nowyHash);
        assertFalse(uzytkownik.sprawdzHaslo("stareHaslo"));
        assertTrue(uzytkownik.sprawdzHaslo("noweHaslo"));
    }

    @Test
    void czyAdministratorZwracaTrueTylkoDlaAdministratora() {
        Uzytkownik zwykly = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);
        Uzytkownik admin = new Uzytkownik("root", "haslo", RolaUzytkownika.ADMINISTRATOR);

        assertEquals("jan", zwykly.getLogin());
        assertEquals(RolaUzytkownika.UZYTKOWNIK, zwykly.getRola());
        assertFalse(zwykly.czyAdministrator());

        assertEquals("root", admin.getLogin());
        assertEquals(RolaUzytkownika.ADMINISTRATOR, admin.getRola());
        assertTrue(admin.czyAdministrator());
    }

    @Test
    void walidujeNiepoprawneArgumentyKonstruktoraIUstawHaslo() {
        assertThrows(NullPointerException.class, () -> new Uzytkownik(null, "haslo", RolaUzytkownika.UZYTKOWNIK));
        assertThrows(NullPointerException.class, () -> new Uzytkownik("jan", null, RolaUzytkownika.UZYTKOWNIK));
        assertThrows(NullPointerException.class, () -> new Uzytkownik("jan", "haslo", null));

        assertThrows(IllegalArgumentException.class, () -> new Uzytkownik("", "haslo", RolaUzytkownika.UZYTKOWNIK));
        assertThrows(IllegalArgumentException.class, () -> new Uzytkownik("   ", "haslo", RolaUzytkownika.UZYTKOWNIK));
        assertThrows(IllegalArgumentException.class, () -> new Uzytkownik("jan/kowalski", "haslo", RolaUzytkownika.UZYTKOWNIK));
        assertThrows(IllegalArgumentException.class, () -> new Uzytkownik(".", "haslo", RolaUzytkownika.UZYTKOWNIK));
        assertThrows(IllegalArgumentException.class, () -> new Uzytkownik("..", "haslo", RolaUzytkownika.UZYTKOWNIK));

        Uzytkownik uzytkownik = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);
        assertThrows(NullPointerException.class, () -> uzytkownik.ustawHaslo(null));
    }
}
