package ReseauElectrique;

//Enum représentant les trois niveaux possibles de consommation d'une maison
public enum TypeConsommation {
    BASSE(10),
    NORMAL(20),
    FORTE(40);

    private final int consommation;// Valeur numérique associée au type


    TypeConsommation(int consommation) {// Constructeur interne de l'enum (private par défaut)
        this.consommation = consommation;
    }

    //getter
    public int getConsommation() {
        return consommation;
    }
}
