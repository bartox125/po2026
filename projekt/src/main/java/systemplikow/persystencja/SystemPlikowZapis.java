package systemplikow.persystencja;

import systemplikow.model.Katalog;
import systemplikow.model.RejestrUzytkownikow;
import systemplikow.model.Uzytkownik;
import systemplikow.wyjatki.BladOperacjiException;

import java.nio.file.Path;

/**
 * Szkielet persystencji drzewa katalogów i plików (pełna implementacja w zadaniu B5).
 */
public class SystemPlikowZapis {

    public SystemPlikowZapis() {
    }

    public void zapisz(Katalog katalog, Path plik) throws BladOperacjiException {
        throw new UnsupportedOperationException("Do zaimplementowania w zadaniu B5");
    }

    public Katalog wczytaj(RejestrUzytkownikow rejestr, Path plik) throws BladOperacjiException {
        throw new UnsupportedOperationException("Do zaimplementowania w zadaniu B5");
    }

    public Katalog wczytajKatalog(Uzytkownik wlasciciel, Path plik) throws BladOperacjiException {
        throw new UnsupportedOperationException("Do zaimplementowania w zadaniu B5");
    }
}
