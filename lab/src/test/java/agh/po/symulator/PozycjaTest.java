package agh.po.symulator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PozycjaTest {

    private static final double DELTA = 1e-9;

    private static Pozycja pozycja(double x, double y) {
        Pozycja p = new Pozycja(0,0);
        p.x = x;
        p.y = y;
        return p;
    }

    @Test
    void przemiescRobiJedenKrokWStroneCelu() {
        Pozycja p = pozycja(0, 0);

        p.przemiesc(1.0, 10.0, pozycja(30, 40));

        assertEquals(6.0, p.x, DELTA);
        assertEquals(8.0, p.y, DELTA);
    }

    @Test
    void przemiescNiePrzeskakujeCelu() {
        Pozycja p = pozycja(0, 0);

        p.przemiesc(1.0, 100.0, pozycja(3, 4));

        assertEquals(3.0, p.x, DELTA);
        assertEquals(4.0, p.y, DELTA);
    }

    @Test
    void przemiescPrzyZerowejPredkosciNieRuszaSamochodu() {
        Pozycja p = pozycja(1, 2);

        p.przemiesc(1.0, 0.0, pozycja(30, 40));

        assertEquals(1.0, p.x, DELTA);
        assertEquals(2.0, p.y, DELTA);
    }

    @Test
    void przemiescDzialaWKierunkuUjemnychWspolrzednych() {
        Pozycja p = pozycja(0, 0);

        p.przemiesc(1.0, 5.0, pozycja(-30, -40));

        assertEquals(-3.0, p.x, DELTA);
        assertEquals(-4.0, p.y, DELTA);
    }

    @Test
    void przemiescGdySamochodJestJuzWCeluZostajeWMiejscu() {
        Pozycja p = pozycja(3, 4);

        p.przemiesc(1.0, 10.0, pozycja(3, 4));

        assertEquals(3.0, p.x, DELTA);
        assertEquals(4.0, p.y, DELTA);
    }

    @Test
    void przemiescPrzyUjemnejPredkosciNieOddalaSieOdCelu() {
        Pozycja p = pozycja(0, 0);

        p.przemiesc(1.0, -10.0, pozycja(30, 40));

        assertEquals(0.0, p.x, DELTA);
        assertEquals(0.0, p.y, DELTA);
    }

    @Test
    void przemiescPrzyUjemnejPredkosciWCeluNieDajeNaN() {
        Pozycja p = pozycja(3, 4);

        p.przemiesc(1.0, -10.0, pozycja(3, 4));

        assertEquals(3.0, p.x, DELTA);
        assertEquals(4.0, p.y, DELTA);
    }

    @Test
    void getPozycjaZwracaWspolrzedneWNawiasach() {
        assertEquals("(1.5, -2.0)", pozycja(1.5, -2).getPozycja());
    }
}
