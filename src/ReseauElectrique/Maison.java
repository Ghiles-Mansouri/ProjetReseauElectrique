package ReseauElectrique;

public class Maison {

    private String nom;
    private TypeConsommation consommation;
    private Connexion connexion;

    public Maison(String nom, TypeConsommation consommation) {
        this.nom = nom;
        this.consommation = consommation;
        this.connexion = null;
    }

    public Connexion getConnexion() {
        return connexion;
    }

    public void setConnexion(Connexion connexion) {
        this.connexion = connexion;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public TypeConsommation getConsommation() {
        return consommation;
    }

    public void setConsommation(TypeConsommation consommation) {
        this.consommation = consommation;
    }

    @Override
    public String toString() {
        return "Maison [nom=" + nom + ", consommation=" + consommation + "]";
    }
}
