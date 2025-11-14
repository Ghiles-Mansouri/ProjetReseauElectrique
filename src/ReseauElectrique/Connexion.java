package ReseauElectrique;

//Class représentant une connexion entre une maison et un générateur
public class Connexion {

    private Maison maison;
    private Generateur generateur;

    public Connexion(Maison maison, Generateur generateur) {// Constructeur
        this.maison = maison;
        this.generateur = generateur;
    }

 //Getters & setters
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

  //Redéfinition de la méthode toString
    @Override
    public String toString() {
        return "Connexion [maison=" + maison.getNom() +
               ", generateur=" + generateur.getNom() + "]";
    }
}
