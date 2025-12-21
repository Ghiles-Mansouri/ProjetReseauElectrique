package exception;

/**
 * Exception lancée lorsqu'un nom (maison ou générateur) ne respecte pas 
 * le format alphanumérique.
 * Garantit que les identifiants ne contiennent que des lettres et des chiffres.
 */
public class AlphanumeriqueException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Construit une nouvelle exception avec un message de détail spécifique.
     * @param s Le message précisant le nom fautif.
     */
    public AlphanumeriqueException(String s) {
        super(s);
    }
}