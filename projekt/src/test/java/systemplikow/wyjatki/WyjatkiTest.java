package systemplikow.wyjatki;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WyjatkiTest {

    @Test
    void wyjatkiDomenoweSaSprawdzaneIDziedziczaPoSystemPlikowException() {
        assertTrue(Exception.class.isAssignableFrom(SystemPlikowException.class));
        assertFalse(RuntimeException.class.isAssignableFrom(SystemPlikowException.class));

        assertTrue(SystemPlikowException.class.isAssignableFrom(BrakUprawnienException.class));
        assertTrue(SystemPlikowException.class.isAssignableFrom(BladLogowaniaException.class));
        assertTrue(SystemPlikowException.class.isAssignableFrom(BladOperacjiException.class));
    }

    @Test
    void konstruktoryZachowujaKomunikatIPrzyczyne() {
        Throwable przyczyna = new IllegalStateException("źródło");

        SystemPlikowException bazowy = new SystemPlikowException("błąd");
        assertEquals("błąd", bazowy.getMessage());
        assertNull(bazowy.getCause());

        SystemPlikowException bazowyZPrzyczyna = new SystemPlikowException("błąd", przyczyna);
        assertEquals("błąd", bazowyZPrzyczyna.getMessage());
        assertSame(przyczyna, bazowyZPrzyczyna.getCause());

        BrakUprawnienException brakUprawnien = new BrakUprawnienException("brak praw");
        assertEquals("brak praw", brakUprawnien.getMessage());

        BladLogowaniaException bladLogowania = new BladLogowaniaException("złe dane");
        assertEquals("złe dane", bladLogowania.getMessage());

        BladOperacjiException bladOperacji = new BladOperacjiException("błąd operacji");
        assertEquals("błąd operacji", bladOperacji.getMessage());
        assertNull(bladOperacji.getCause());

        BladOperacjiException bladOperacjiZPrzyczyna = new BladOperacjiException("błąd I/O", przyczyna);
        assertEquals("błąd I/O", bladOperacjiZPrzyczyna.getMessage());
        assertSame(przyczyna, bladOperacjiZPrzyczyna.getCause());
    }
}
