package modele;

/**
 * Enum représentant les trois niveaux possibles de consommation d'une maison.
 * Chaque consommation est associee a une valeur en kW.
 */
public enum TypeConsommation {
    
    BASSE(10),
    NORMAL(20),
    FORTE(40);

    /** Valeur numérique associée au type de consommation (en kW) */
    private final int consommation;

    /**
     * Constructeur interne de l'enum (private par defaut).
     * @param consommation La valeur de consommation associée à ce type.
     */
    TypeConsommation(int consommation) {
        this.consommation = consommation;
    }

    /**
     * Getter qui retourne la valeur associee a la consommation.
     * @return La consommation en kW.
     */
    public int getConsommation() {
        return consommation;
    }
}