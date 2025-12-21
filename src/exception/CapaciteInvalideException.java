package exception;

/**
 * Exception lancée lorsqu'une capacité de générateur est jugée non conforme.
 * Utilisée pour signaler une capacité négative ou un format numérique incorrect 
 * lors de la définition d'un générateur.
 */
public class CapaciteInvalideException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Construit une nouvelle exception avec un message de détail spécifique.
     * @param s Le message expliquant pourquoi la capacité est invalide.
     */
    public CapaciteInvalideException(String s) {
        super(s);
    }
}