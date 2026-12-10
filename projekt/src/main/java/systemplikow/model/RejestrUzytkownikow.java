package systemplikow.model;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Rejestr kont użytkowników indeksowany po loginie.
 */
public class RejestrUzytkownikow {

    private final Map<String, Uzytkownik> uzytkownicy = new LinkedHashMap<>();

    /**
     * Dodaje użytkownika do rejestru. Nie dopuszcza duplikatu loginu.
     */
    public void dodaj(Uzytkownik uzytkownik) {
        Objects.requireNonNull(uzytkownik, "uzytkownik");
        String login = uzytkownik.getLogin();
        if (uzytkownicy.containsKey(login)) {
            throw new IllegalArgumentException("Użytkownik o loginie '" + login + "' już istnieje.");
        }
        uzytkownicy.put(login, uzytkownik);
    }

    /**
     * Zwraca użytkownika o podanym loginie albo {@code null}, jeśli nie istnieje.
     */
    public Uzytkownik znajdz(String login) {
        if (login == null) {
            return null;
        }
        return uzytkownicy.get(login);
    }

    /**
     * Sprawdza, czy w rejestrze istnieje konto o podanym loginie.
     */
    public boolean czyIstnieje(String login) {
        return login != null && uzytkownicy.containsKey(login);
    }

    /**
     * Czy rejestr nie zawiera żadnych użytkowników.
     */
    public boolean czyPusty() {
        return uzytkownicy.isEmpty();
    }

    /**
     * Zwraca niemodyfikowalny widok wszystkich zarejestrowanych użytkowników.
     */
    public Collection<Uzytkownik> getUzytkownicy() {
        return Collections.unmodifiableCollection(uzytkownicy.values());
    }
}
