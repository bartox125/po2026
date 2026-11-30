package systemplikow.wyjatki;

/**
 * Bazowy, sprawdzany wyjątek domenowy symulatora systemu plików (D17, D31).
 */
public class SystemPlikowException extends Exception {

    public SystemPlikowException(String komunikat) {
        super(komunikat);
    }

    public SystemPlikowException(String komunikat, Throwable przyczyna) {
        super(komunikat, przyczyna);
    }
}
