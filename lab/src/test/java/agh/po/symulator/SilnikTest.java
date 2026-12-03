package agh.po.symulator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SilnikTest {

    private static Silnik silnik(int maxObroty) {
        return new Silnik("BMW", "N57", maxObroty);
    }

    @Test
    void uruchomUstawiaObrotyBieguJalowego() {
        Silnik s = silnik(7000);

        s.uruchom();

        assertEquals(1000, s.obroty);
    }

    @Test
    void uruchomPoZatrzymaniuPonownieUstawia1000() {
        Silnik s = silnik(7000);
        s.uruchom();
        s.zatrzymaj();

        s.uruchom();

        assertEquals(1000, s.obroty);
    }

    @Test
    void uruchomNaPracujacymSilnikuWracaDo1000() {
        Silnik s = silnik(7000);
        s.uruchom();
        s.zwiekszObroty();
        s.zwiekszObroty();

        s.uruchom();

        assertEquals(1000, s.obroty);
    }

    @Test
    void zatrzymajPoUruchomieniuZerujeObroty() {
        Silnik s = silnik(7000);
        s.uruchom();

        s.zatrzymaj();

        assertEquals(0, s.obroty);
    }

    @Test
    void zatrzymajPrzyWysokichObrotachZerujeObroty() {
        Silnik s = silnik(7000);
        s.uruchom();
        for (int i = 0; i < 10; i++) {
            s.zwiekszObroty();
        }

        s.zatrzymaj();

        assertEquals(0, s.obroty);
    }

    @Test
    void zatrzymajZatrzymanySilnikZostawiaZero() {
        Silnik s = silnik(7000);

        s.zatrzymaj();

        assertEquals(0, s.obroty);
    }

    @Test
    void zwiekszObrotyDodaje100() {
        Silnik s = silnik(7000);
        s.uruchom();

        s.zwiekszObroty();

        assertEquals(1100, s.obroty);
    }

    @Test
    void zwiekszObrotyKilkaRazySumujeSie() {
        Silnik s = silnik(7000);
        s.uruchom();

        for (int i = 0; i < 5; i++) {
            s.zwiekszObroty();
        }

        assertEquals(1500, s.obroty);
    }

    @Test
    void zwiekszObrotyNiePrzekraczaMaksimum() {
        Silnik s = silnik(1050);
        s.uruchom();

        s.zwiekszObroty();

        assertEquals(1000, s.obroty);
    }

    @Test
    void zmniejszObrotyOdejmuje100() {
        Silnik s = silnik(7000);
        s.uruchom();
        s.zwiekszObroty();
        s.zwiekszObroty();

        s.zmniejszObroty();

        assertEquals(1100, s.obroty);
    }

    @Test
    void zmniejszObrotyNaBieguJalowymNicNieZmienia() {
        Silnik s = silnik(7000);
        s.uruchom();

        s.zmniejszObroty();

        assertEquals(Silnik.OBROTY_JALOWE, s.obroty);
    }

    @Test
    void zmniejszObrotyNaZatrzymanymSilnikuZostawiaZero() {
        Silnik s = silnik(7000);

        s.zmniejszObroty();

        assertEquals(0, s.obroty);
    }

    @Test
    void zmniejszObrotyNieSchodziPonizejObrotowJalowych() {
        Silnik s = silnik(7000);
        s.uruchom();
        for (int i = 0; i < 5; i++) {
            s.zwiekszObroty();
        }

        for (int i = 0; i < 20; i++) {
            s.zmniejszObroty();
        }

        assertEquals(Silnik.OBROTY_JALOWE, s.obroty);
    }

    @Test
    void getObrotyZwracaAktualneObroty() {
        Silnik s = silnik(7000);
        assertEquals(0, s.getObroty());

        s.uruchom();
        assertEquals(Silnik.OBROTY_JALOWE, s.getObroty());

        s.zwiekszObroty();
        assertEquals(Silnik.OBROTY_JALOWE + 100, s.getObroty());
    }
}
