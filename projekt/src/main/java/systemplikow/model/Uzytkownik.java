package systemplikow.model;

import org.mindrot.jbcrypt.BCrypt;

import java.util.Objects;

/**
 * Konto użytkownika w symulatorze systemu plików.
 * Hasło jest przechowywane wyłącznie jako hash BCrypt (D9), nigdy w postaci jawnej.
 */
public class Uzytkownik {

    private final String login;
    private String hashHasla;
    private final RolaUzytkownika rola;

    /**
     * Tworzy nowe konto użytkownika i od razu haszuje podane hasło za pomocą BCrypt.
     */
    public Uzytkownik(String login, String haslo, RolaUzytkownika rola) {
        Objects.requireNonNull(login, "login");
        if (login.isBlank()) {
            throw new IllegalArgumentException("Login nie może być pusty.");
        }
        if (login.contains("/")) {
            throw new IllegalArgumentException("Login nie może zawierać znaku '/'.");
        }
        if (login.equals(".") || login.equals("..")) {
            throw new IllegalArgumentException("Loginy \".\" i \"..\" są zarezerwowane.");
        }
        Objects.requireNonNull(haslo, "haslo");
        Objects.requireNonNull(rola, "rola");

        this.login = login;
        this.hashHasla = BCrypt.hashpw(haslo, BCrypt.gensalt());
        this.rola = rola;
    }

    /**
     * Sprawdza, czy podane hasło odpowiada zapisanemu hashowi BCrypt.
     */
    public boolean sprawdzHaslo(String proba) {
        if (proba == null || hashHasla == null) {
            return false;
        }
        return BCrypt.checkpw(proba, hashHasla);
    }

    /**
     * Zmienia hasło użytkownika, zapisując wyłącznie nowy hash BCrypt.
     */
    public void ustawHaslo(String noweHaslo) {
        Objects.requireNonNull(noweHaslo, "noweHaslo");
        this.hashHasla = BCrypt.hashpw(noweHaslo, BCrypt.gensalt());
    }

    /**
     * Czy użytkownik ma rolę administratora.
     */
    public boolean czyAdministrator() {
        return rola == RolaUzytkownika.ADMINISTRATOR;
    }

    public String getLogin() {
        return login;
    }

    public RolaUzytkownika getRola() {
        return rola;
    }
}
