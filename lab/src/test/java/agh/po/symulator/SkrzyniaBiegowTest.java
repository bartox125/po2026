package agh.po.symulator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SkrzyniaBiegowTest {

    private static SkrzyniaBiegow skrzynia(int iloscBiegow) {
        return new SkrzyniaBiegow("BMW ZF 8HP", 90, 9000, iloscBiegow, new Sprzeglo("Sachs SRE 240", 8, 1200));
    }

    // ===== zwiekszBieg =====

    @Test
    void zwiekszBiegZWcisnietymSprzeglemZwiekszaBiegOJeden() throws SprzegloException {
        SkrzyniaBiegow s = skrzynia(8);
        s.getSprzeglo().wcisnij();

        s.zwiekszBieg();

        assertEquals(1, s.getBieg());
    }

    @Test
    void zwiekszBiegNaNajwyzszymBieguNicNieZmienia() throws SprzegloException {
        SkrzyniaBiegow s = skrzynia(2);
        s.getSprzeglo().wcisnij();
        s.zwiekszBieg();
        s.zwiekszBieg();

        s.zwiekszBieg();

        assertEquals(2, s.getBieg());
    }

    @Test
    void zwiekszBiegBezSprzeglaRzucaWyjatek() {
        SkrzyniaBiegow s = skrzynia(8);

        SprzegloException e = assertThrows(SprzegloException.class, s::zwiekszBieg);

        assertEquals("Nie mozna zmienic biegu bez wcisnietego sprzegla", e.getMessage());
        assertEquals(0, s.getBieg());
    }

    // ===== zmniejszBieg =====

    @Test
    void zmniejszBiegZWcisnietymSprzeglemZmniejszaBiegOJeden() throws SprzegloException {
        SkrzyniaBiegow s = skrzynia(8);
        s.getSprzeglo().wcisnij();
        s.zwiekszBieg();
        s.zwiekszBieg();

        s.zmniejszBieg();

        assertEquals(1, s.getBieg());
    }

    @Test
    void zmniejszBiegNaLuzieNicNieZmienia() throws SprzegloException {
        SkrzyniaBiegow s = skrzynia(8);
        s.getSprzeglo().wcisnij();

        s.zmniejszBieg();

        assertEquals(0, s.getBieg());
    }

    @Test
    void zmniejszBiegBezSprzeglaRzucaWyjatekIZostawiaBieg() throws SprzegloException {
        SkrzyniaBiegow s = skrzynia(8);
        s.getSprzeglo().wcisnij();
        s.zwiekszBieg();
        s.getSprzeglo().zwolnij();

        assertThrows(SprzegloException.class, s::zmniejszBieg);

        assertEquals(1, s.getBieg());
    }

    // ===== zerujBieg =====

    @Test
    void zerujBiegUstawiaLuz() throws SprzegloException {
        SkrzyniaBiegow s = skrzynia(8);
        s.getSprzeglo().wcisnij();
        s.zwiekszBieg();
        s.zwiekszBieg();
        s.zwiekszBieg();

        s.zerujBieg();

        assertEquals(0, s.getBieg());
    }

    @Test
    void zerujBiegNaLuzieZostawiaLuz() {
        SkrzyniaBiegow s = skrzynia(8);

        s.zerujBieg();

        assertEquals(0, s.getBieg());
    }

    @Test
    void zerujBiegDzialaBezWcisnietegoSprzegla() throws SprzegloException {
        SkrzyniaBiegow s = skrzynia(8);
        s.getSprzeglo().wcisnij();
        s.zwiekszBieg();
        s.zwiekszBieg();
        s.getSprzeglo().zwolnij();

        assertDoesNotThrow(s::zerujBieg);

        assertEquals(0, s.getBieg());
    }
}
