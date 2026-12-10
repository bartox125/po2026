package systemplikow.wyjatki;

/**
 * Wyjątek zgłaszany, gdy użytkownik nie ma wymaganych uprawnień do wykonania operacji
 * (np. brak uprawnienia na węźle, próba operacji dostępnej tylko dla administratora lub brak sesji).
 */
public class BrakUprawnienException extends SystemPlikowException {

    public BrakUprawnienException(String komunikat) {
        super(komunikat);
    }
}
