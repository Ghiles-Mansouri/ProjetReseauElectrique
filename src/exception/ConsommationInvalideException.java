package exception;

/**
 * Exception lancée lorsque le type de consommation d'une maison est invalide.
 * Cette exception intervient lors de l'analyse du fichier ou de la saisie 
 * pour signaler que la valeur ne correspond pas aux types attendus (BASSE, NORMAL, FORTE).
 */
public class ConsommationInvalideException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Construit une nouvelle exception avec un message de détail spécifique.
     * @param s Le message expliquant l'erreur de consommation.
     */
    public ConsommationInvalideException(String s) {
        super(s);
    }
}