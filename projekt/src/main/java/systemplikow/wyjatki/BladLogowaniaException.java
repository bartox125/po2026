package systemplikow.wyjatki;

/**
 * Wyjątek zgłaszany przy nieudanym logowaniu (niepoprawny login lub hasło, D10).
 */
public class BladLogowaniaException extends SystemPlikowException {

    public BladLogowaniaException(String komunikat) {
        super(komunikat);
    }
}
