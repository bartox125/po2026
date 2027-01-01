package systemplikow.persystencja;

import systemplikow.model.RejestrUzytkownikow;
import systemplikow.wyjatki.BladOperacjiException;

import java.nio.file.Path;
import java.util.Objects;

/**
 * Szkielet persystencji kont użytkowników (pełna implementacja w zadaniu B4).
 */
public class UzytkownicyZapis {

    private final Path plik;

    public UzytkownicyZapis(Path plik) {
        this.plik = Objects.requireNonNull(plik, "plik");
    }

    public void zapisz(RejestrUzytkownikow rejestr) throws BladOperacjiException {
        throw new UnsupportedOperationException("Do zaimplementowania w zadaniu B4");
    }

    public RejestrUzytkownikow wczytaj() throws BladOperacjiException {
        throw new UnsupportedOperationException("Do zaimplementowania w zadaniu B4");
    }
}
