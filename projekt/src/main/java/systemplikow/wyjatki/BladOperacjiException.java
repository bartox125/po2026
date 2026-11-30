package systemplikow.wyjatki;

/**
 * Wyjątek zgłaszany przy błędach operacji na drzewie, kontach lub plikach persystencji (D17).
 */
public class BladOperacjiException extends SystemPlikowException {

    public BladOperacjiException(String komunikat) {
        super(komunikat);
    }

    public BladOperacjiException(String komunikat, Throwable przyczyna) {
        super(komunikat, przyczyna);
    }
}
