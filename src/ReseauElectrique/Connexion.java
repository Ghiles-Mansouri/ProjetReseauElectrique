package ReseauElectrique;

public class Connexion {

    private Maison maison;
    private Generateur generateur;

    public Connexion(Maison maison, Generateur generateur) {
        this.maison = maison;
        this.generateur = generateur;
    }

    public Maison getMaison() {
        return maison;
    }

    public void setMaison(Maison maison) {
        this.maison = maison;
    }

    public Generateur getGenerateur() {
        return generateur;
    }

    public void setGenerateur(Generateur generateur) {
        this.generateur = generateur;
    }

    @Override
    public String toString() {
        return "Connexion [maison=" + maison.getNom() +
               ", generateur=" + generateur.getNom() + "]";
    }
}
