package systemplikow.model;

import org.junit.jupiter.api.Test;
import systemplikow.persystencja.SystemPlikowZapis;
import systemplikow.persystencja.UzytkownicyZapis;
import systemplikow.wyjatki.BladOperacjiException;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class SystemPlikowTest {

    private static SystemPlikow nowySystem(RejestrUzytkownikow rejestr) {
        return new SystemPlikow(
                rejestr,
                new SystemPlikowZapis(),
                new UzytkownicyZapis(Path.of("dane/konta.json"))
        );
    }

    private static Katalog getKorzen(SystemPlikow system) throws ReflectiveOperationException {
        Field f = SystemPlikow.class.getDeclaredField("korzen");
        f.setAccessible(true);
        return (Katalog) f.get(system);
    }

    private static Katalog getBiezacyKatalog(SystemPlikow system) throws ReflectiveOperationException {
        Field f = SystemPlikow.class.getDeclaredField("biezacyKatalog");
        f.setAccessible(true);
        return (Katalog) f.get(system);
    }

    private static Uzytkownik getZalogowany(SystemPlikow system) throws ReflectiveOperationException {
        Field f = SystemPlikow.class.getDeclaredField("zalogowany");
        f.setAccessible(true);
        return (Uzytkownik) f.get(system);
    }

    private static Katalog wywolajUtworzKatalogDomowy(SystemPlikow system, Uzytkownik uzytkownik)
            throws Throwable {
        Method m = SystemPlikow.class.getDeclaredMethod("utworzKatalogDomowy", Uzytkownik.class);
        m.setAccessible(true);
        try {
            return (Katalog) m.invoke(system, uzytkownik);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    private static Katalog wywolajZnajdzKatalogDomowy(SystemPlikow system, Uzytkownik uzytkownik)
            throws ReflectiveOperationException {
        Method m = SystemPlikow.class.getDeclaredMethod("znajdzKatalogDomowy", Uzytkownik.class);
        m.setAccessible(true);
        return (Katalog) m.invoke(system, uzytkownik);
    }

    private static void wywolajUzupelnijKatalogiDomowe(SystemPlikow system, Katalog korzen)
            throws Throwable {
        Method m = SystemPlikow.class.getDeclaredMethod("uzupelnijKatalogiDomowe", Katalog.class);
        m.setAccessible(true);
        try {
            m.invoke(system, korzen);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    @Test
    void staleMajaPoprawneWartosci() {
        assertEquals("root", SystemPlikow.LOGIN_ROOT);
        assertEquals("home", SystemPlikow.NAZWA_KATALOGU_DOMOWEGO);
    }

    @Test
    void konstruktorZPustymRejestremBudujeKorzenIHomeDlaRoot() throws ReflectiveOperationException {
        RejestrUzytkownikow pusty = new RejestrUzytkownikow();

        SystemPlikow system = nowySystem(pusty);

        assertTrue(pusty.czyPusty());
        Katalog korzen = getKorzen(system);
        assertNotNull(korzen);
        assertEquals("/", korzen.getNazwa());
        assertEquals("root", korzen.getWlasciciel().getLogin());
        assertTrue(korzen.getWlasciciel().czyAdministrator());
        assertFalse(korzen.getWlasciciel().sprawdzHaslo(""));
        assertSame(korzen, getBiezacyKatalog(system));
        assertNull(getZalogowany(system));

        WezelSystemuPlikow homeWezel = korzen.znajdzDziecko("home");
        assertInstanceOf(Katalog.class, homeWezel);
        Katalog home = (Katalog) homeWezel;
        assertSame(korzen.getWlasciciel(), home.getWlasciciel());
        assertEquals("/home", home.getSciezka());
        assertEquals("rwxr-x", home.getPrawa().toString());
        assertTrue(home.czyPusty());
    }

    @Test
    void konstruktorZKontamiTworzyKatalogiDomoweZDomyślnymiPrawami() throws ReflectiveOperationException {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        Uzytkownik root = new Uzytkownik("root", "admin", RolaUzytkownika.ADMINISTRATOR);
        Uzytkownik jan = new Uzytkownik("jan", "tajne", RolaUzytkownika.UZYTKOWNIK);
        Uzytkownik anna = new Uzytkownik("anna", "sekret", RolaUzytkownika.UZYTKOWNIK);
        rejestr.dodaj(root);
        rejestr.dodaj(jan);
        rejestr.dodaj(anna);

        SystemPlikow system = nowySystem(rejestr);

        Katalog korzen = getKorzen(system);
        assertSame(root, korzen.getWlasciciel());

        Katalog home = (Katalog) korzen.znajdzDziecko("home");
        assertNotNull(home);
        assertSame(root, home.getWlasciciel());

        Katalog domRoot = wywolajZnajdzKatalogDomowy(system, root);
        Katalog domJan = wywolajZnajdzKatalogDomowy(system, jan);
        Katalog domAnna = wywolajZnajdzKatalogDomowy(system, anna);

        assertNotNull(domRoot);
        assertSame(root, domRoot.getWlasciciel());
        assertEquals("/home/root", domRoot.getSciezka());
        assertEquals("rwxr-x", domRoot.getPrawa().toString());

        assertNotNull(domJan);
        assertSame(jan, domJan.getWlasciciel());
        assertEquals("/home/jan", domJan.getSciezka());
        assertEquals("rwxr-x", domJan.getPrawa().toString());

        assertNotNull(domAnna);
        assertSame(anna, domAnna.getWlasciciel());
        assertEquals("/home/anna", domAnna.getSciezka());
        assertEquals("rwxr-x", domAnna.getPrawa().toString());
    }

    @Test
    void utworzKatalogDomowyIZnajdzKatalogDomowyObslugujaBrakujaceKatalogi() throws Throwable {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        Uzytkownik root = new Uzytkownik("root", "admin", RolaUzytkownika.ADMINISTRATOR);
        rejestr.dodaj(root);
        SystemPlikow system = nowySystem(rejestr);
        Katalog korzen = getKorzen(system);

        Uzytkownik ola = new Uzytkownik("ola", "haslo", RolaUzytkownika.UZYTKOWNIK);
        assertNull(wywolajZnajdzKatalogDomowy(system, ola));

        // Usuwamy /home, aby sprawdzić, że utworzKatalogDomowy potrafi je odtworzyć
        korzen.usunDziecko(korzen.znajdzDziecko("home"));
        assertNull(wywolajZnajdzKatalogDomowy(system, root));

        Katalog domOla = wywolajUtworzKatalogDomowy(system, ola);
        assertNotNull(domOla);
        assertSame(ola, domOla.getWlasciciel());
        assertEquals("/home/ola", domOla.getSciezka());
        assertEquals("rwxr-x", domOla.getPrawa().toString());
        assertSame(domOla, wywolajZnajdzKatalogDomowy(system, ola));
    }

    @Test
    void utworzKatalogDomowyPrzypisujeWlascicielaGdyKatalogJuzIstnialIRzucaBladDlaPliku() throws Throwable {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        Uzytkownik root = new Uzytkownik("root", "admin", RolaUzytkownika.ADMINISTRATOR);
        rejestr.dodaj(root);
        SystemPlikow system = nowySystem(rejestr);
        Katalog korzen = getKorzen(system);
        Katalog home = (Katalog) korzen.znajdzDziecko("home");

        Katalog wczesniejszy = new Katalog("ola", root);
        home.dodajDziecko(wczesniejszy);

        Uzytkownik ola = new Uzytkownik("ola", "haslo", RolaUzytkownika.UZYTKOWNIK);
        Katalog domOla = wywolajUtworzKatalogDomowy(system, ola);
        assertSame(wczesniejszy, domOla);
        assertSame(ola, domOla.getWlasciciel());

        home.dodajDziecko(new Plik("kasia", root, "plik"));
        Uzytkownik kasia = new Uzytkownik("kasia", "haslo", RolaUzytkownika.UZYTKOWNIK);
        assertThrows(BladOperacjiException.class, () -> wywolajUtworzKatalogDomowy(system, kasia));
    }

    @Test
    void znajdzKatalogDomowyZwracaNullGdyHomeLubKatalogJestPlikiem() throws ReflectiveOperationException {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        Uzytkownik root = new Uzytkownik("root", "admin", RolaUzytkownika.ADMINISTRATOR);
        Uzytkownik jan = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);
        rejestr.dodaj(root);
        rejestr.dodaj(jan);
        SystemPlikow system = nowySystem(rejestr);

        Katalog korzen = getKorzen(system);
        Katalog home = (Katalog) korzen.znajdzDziecko("home");
        home.usunDziecko(home.znajdzDziecko("jan"));
        home.dodajDziecko(new Plik("jan", jan, "zwykły plik"));
        assertNull(wywolajZnajdzKatalogDomowy(system, jan));

        korzen.usunDziecko(home);
        korzen.dodajDziecko(new Plik("home", root, "plik zamiast katalogu"));
        assertNull(wywolajZnajdzKatalogDomowy(system, root));
    }

    @Test
    void uzupelnijKatalogiDomoweDotwarzaBrakujaceIZachowujeIstniejace() throws Throwable {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        Uzytkownik root = new Uzytkownik("root", "admin", RolaUzytkownika.ADMINISTRATOR);
        Uzytkownik jan = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);
        Uzytkownik ewa = new Uzytkownik("ewa", "haslo", RolaUzytkownika.UZYTKOWNIK);
        rejestr.dodaj(root);
        rejestr.dodaj(jan);
        rejestr.dodaj(ewa);
        SystemPlikow system = nowySystem(rejestr);

        Katalog nowyKorzen = new Katalog("/", root);
        Katalog nowyHome = new Katalog("home", root);
        Katalog staryJan = new Katalog("jan", jan);
        Plik notatka = new Plik("notatka.txt", jan, "treść");
        staryJan.dodajDziecko(notatka);
        nowyHome.dodajDziecko(staryJan);
        nowyKorzen.dodajDziecko(nowyHome);

        wywolajUzupelnijKatalogiDomowe(system, nowyKorzen);

        assertSame(staryJan, nowyHome.znajdzDziecko("jan"));
        assertSame(notatka, staryJan.znajdzDziecko("notatka.txt"));
        assertInstanceOf(Katalog.class, nowyHome.znajdzDziecko("root"));
        assertInstanceOf(Katalog.class, nowyHome.znajdzDziecko("ewa"));
        assertSame(ewa, nowyHome.znajdzDziecko("ewa").getWlasciciel());
        assertEquals("/home/ewa", nowyHome.znajdzDziecko("ewa").getSciezka());
    }

    @Test
    void uzupelnijKatalogiDomoweRzucaBladOperacjiGdySciezkaJestPlikiem() {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        Uzytkownik root = new Uzytkownik("root", "admin", RolaUzytkownika.ADMINISTRATOR);
        Uzytkownik jan = new Uzytkownik("jan", "haslo", RolaUzytkownika.UZYTKOWNIK);
        rejestr.dodaj(root);
        rejestr.dodaj(jan);
        SystemPlikow system = nowySystem(rejestr);

        Katalog korzenZPlikiemJan = new Katalog("/", root);
        Katalog home = new Katalog("home", root);
        home.dodajDziecko(new Plik("jan", jan, "kolizja"));
        korzenZPlikiemJan.dodajDziecko(home);

        assertThrows(BladOperacjiException.class, () -> wywolajUzupelnijKatalogiDomowe(system, korzenZPlikiemJan));

        Katalog korzenZPlikiemHome = new Katalog("/", root);
        korzenZPlikiemHome.dodajDziecko(new Plik("home", root, "kolizja"));

        assertThrows(BladOperacjiException.class, () -> wywolajUzupelnijKatalogiDomowe(system, korzenZPlikiemHome));
    }

    @Test
    void pozostaleMetodySzkieletuRzucajaUnsupportedOperationException() {
        SystemPlikow system = nowySystem(new RejestrUzytkownikow());
        PrawaDostepu prawa = new PrawaDostepu();
        Path sciezkaPliku = Path.of("tmp.json");

        assertThrows(UnsupportedOperationException.class, () -> system.zainicjujAdministratora("haslo"));
        assertThrows(UnsupportedOperationException.class, () -> system.zaloguj("root", "haslo"));
        assertThrows(UnsupportedOperationException.class, system::wyloguj);
        assertThrows(UnsupportedOperationException.class, () -> system.utworzPlik("a.txt", "tresc"));
        assertThrows(UnsupportedOperationException.class, () -> system.utworzKatalog("kat"));
        assertThrows(UnsupportedOperationException.class, () -> system.usun("/a"));
        assertThrows(UnsupportedOperationException.class, () -> system.usunKatalogRekurencyjnie("/a"));
        assertThrows(UnsupportedOperationException.class, () -> system.przenies("/a", "/b"));
        assertThrows(UnsupportedOperationException.class, () -> system.zmienNazwe("/a", "b"));
        assertThrows(UnsupportedOperationException.class, () -> system.przejdzDo("/"));
        assertThrows(UnsupportedOperationException.class, () -> system.listuj("/"));
        assertThrows(UnsupportedOperationException.class, () -> system.odczytajPlik("/a"));
        assertThrows(UnsupportedOperationException.class, () -> system.zapiszPlik("/a", "tresc"));
        assertThrows(UnsupportedOperationException.class, () -> system.zmienPrawa("/a", prawa));
        assertThrows(UnsupportedOperationException.class, () -> system.zmienWlasciciela("/a", "jan"));
        assertThrows(UnsupportedOperationException.class,
                () -> system.utworzKonto("jan", "haslo", RolaUzytkownika.UZYTKOWNIK));
        assertThrows(UnsupportedOperationException.class, () -> system.zmienHaslo("jan", "nowe"));
        assertThrows(UnsupportedOperationException.class, () -> system.zapiszDoPliku(sciezkaPliku));
        assertThrows(UnsupportedOperationException.class, () -> system.wczytajZPliku(sciezkaPliku));
        assertThrows(UnsupportedOperationException.class, () -> system.zapiszKatalogDomowy(sciezkaPliku));
        assertThrows(UnsupportedOperationException.class, () -> system.wczytajKatalogDomowy(sciezkaPliku));
        assertThrows(UnsupportedOperationException.class, () -> system.znajdzWezel("/"));
    }

    @Test
    void konstruktorWalidujeNullArgumenty() {
        RejestrUzytkownikow rejestr = new RejestrUzytkownikow();
        SystemPlikowZapis zapisDrzewa = new SystemPlikowZapis();
        UzytkownicyZapis zapisKont = new UzytkownicyZapis(Path.of("dane/konta.json"));

        assertThrows(NullPointerException.class, () -> new SystemPlikow(null, zapisDrzewa, zapisKont));
        assertThrows(NullPointerException.class, () -> new SystemPlikow(rejestr, null, zapisKont));
        assertThrows(NullPointerException.class, () -> new SystemPlikow(rejestr, zapisDrzewa, null));
    }
}
