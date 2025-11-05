package ReseauElectrique;

public enum TypeConsommation {
    BASSE(10),
    NORMAL(20),
    HAUTE(40);

    private final int consommation;

    TypeConsommation(int consommation) {
        this.consommation = consommation;
    }

    public int getConsommation() {
        return consommation;
    }
}
