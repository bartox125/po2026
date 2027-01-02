package agh.po.symulator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SilnikTest {

    private static Silnik silnik(int maxObroty) {
        return new Silnik("BMW", 700, 50000, maxObroty);
    }

    @Test
    void uruchomUstawiaObrotyBieguJalowego() {
        Silnik s = silnik(7000);

        s.uruchom();

        assertEquals(Silnik.OBROTY_JALOWE, s.getObroty());
    }

    @Test
    void uruchomPoZatrzymaniuPonownieUstawiaObrotyJalowe() {
        Silnik s = silnik(7000);
        s.uruchom();
        s.zatrzymaj();

        s.uruchom();

        assertEquals(Silnik.OBROTY_JALOWE, s.getObroty());
    }

    @Test
    void uruchomNaPracujacymSilnikuWracaDoObrotowJalowych() throws SilnikException {
        Silnik s = silnik(7000);
        s.uruchom();
        s.zwiekszObroty();
        s.zwiekszObroty();

        s.uruchom();

        assertEquals(Silnik.OBROTY_JALOWE, s.getObroty());
    }

    @Test
    void zatrzymajPoUruchomieniuZerujeObroty() {
        Silnik s = silnik(7000);
        s.uruchom();

        s.zatrzymaj();

        assertEquals(0, s.getObroty());
    }

    @Test
    void zatrzymajPrzyWysokichObrotachZerujeObroty() throws SilnikException {
        Silnik s = silnik(7000);
        s.uruchom();
        for (int i = 0; i < 10; i++) {
            s.zwiekszObroty();
        }

        s.zatrzymaj();

        assertEquals(0, s.getObroty());
    }

    @Test
    void zatrzymajZatrzymanySilnikZostawiaZero() {
        Silnik s = silnik(7000);

        s.zatrzymaj();

        assertEquals(0, s.getObroty());
    }

    @Test
    void zwiekszObrotyDodaje100() throws SilnikException {
        Silnik s = silnik(7000);
        s.uruchom();

        s.zwiekszObroty();

        assertEquals(Silnik.OBROTY_JALOWE + 100, s.getObroty());
    }

    @Test
    void zwiekszObrotyKilkaRazySumujeSie() throws SilnikException {
        Silnik s = silnik(7000);
        s.uruchom();

        for (int i = 0; i < 5; i++) {
            s.zwiekszObroty();
        }

        assertEquals(Silnik.OBROTY_JALOWE + 500, s.getObroty());
    }

    @Test
    void zwiekszObrotyNiePrzekraczaMaksimum() throws SilnikException {
        Silnik s = silnik(Silnik.OBROTY_JALOWE + 50);
        s.uruchom();

        s.zwiekszObroty();

        assertEquals(Silnik.OBROTY_JALOWE, s.getObroty());
    }

    @Test
    void zmniejszObrotyOdejmuje100() throws SilnikException {
        Silnik s = silnik(7000);
        s.uruchom();
        s.zwiekszObroty();
        s.zwiekszObroty();

        s.zmniejszObroty();

        assertEquals(Silnik.OBROTY_JALOWE + 100, s.getObroty());
    }

    @Test
    void zmniejszObrotyNaBieguJalowymNicNieZmienia() throws SilnikException {
        Silnik s = silnik(7000);
        s.uruchom();

        s.zmniejszObroty();

        assertEquals(Silnik.OBROTY_JALOWE, s.getObroty());
    }

    @Test
    void zmniejszObrotyNaZatrzymanymSilnikuRzucaWyjatekIZostawiaZero() {
        Silnik s = silnik(7000);

        assertThrows(SilnikException.class, s::zmniejszObroty);

        assertEquals(0, s.getObroty());
    }

    @Test
    void zmniejszObrotyNieSchodziPonizejObrotowJalowych() throws SilnikException {
        Silnik s = silnik(7000);
        s.uruchom();
        for (int i = 0; i < 5; i++) {
            s.zwiekszObroty();
        }

        for (int i = 0; i < 20; i++) {
            s.zmniejszObroty();
        }

        assertEquals(Silnik.OBROTY_JALOWE, s.getObroty());
    }

    @Test
    void getObrotyZwracaAktualneObroty() throws SilnikException {
        Silnik s = silnik(7000);
        assertEquals(0, s.getObroty());

        s.uruchom();
        assertEquals(Silnik.OBROTY_JALOWE, s.getObroty());

        s.zwiekszObroty();
        assertEquals(Silnik.OBROTY_JALOWE + 100, s.getObroty());
    }
}
