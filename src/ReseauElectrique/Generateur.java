package ReseauElectrique;
import java.util.ArrayList;

//Class représentant un générateur
public class Generateur {

    private String nom;
    private int capaciteMax;
    private ArrayList<Connexion> connexions;// Liste des connexions vers les maisons

    public Generateur(String nom, int capaciteMax) { // Constructeur
        this.nom = nom;
        this.capaciteMax = capaciteMax;
        this.connexions = new ArrayList<>();
    }

    public double tauxUtilisation() {// Calcule le taux d'utilisation du générateur : somme consommation / capacité max
        double somme = 0;
        if (connexions.isEmpty()) return 0;// Pas de maisons connectées

        for (Connexion c : connexions) {
            somme += c.getMaison().getConsommation().getConsommation();
        }
        return somme / capaciteMax;
    }

    public double surcharge() { // Calcule la surcharge éventuelle du générateur (0 si pas surchargé)
        double somme = 0;
        if (connexions.isEmpty()) return 0;

        for (Connexion c : connexions) {
            somme += c.getMaison().getConsommation().getConsommation();
        }

        return Math.max(0, (somme - capaciteMax) / capaciteMax);
    }

    public void ajouterConnexion(Connexion connexion) { // Ajoute une nouvelle connexion à ce générateur
        connexions.add(connexion);
    }
   
    // Getters et setters
    
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getCapaciteMax() {
        return capaciteMax;
    }

    public void setCapaciteMax(int capaciteMax) {
        this.capaciteMax = capaciteMax;
    }

    public ArrayList<Connexion> getConnexions() {
        return connexions;
    }

   
//Redéfinition de la méthode toString
    @Override
    public String toString() {
        return "Generateur [nom=" + nom + ", capaciteMax=" + capaciteMax +
                ", connexions=" + connexions.size() + "]";
    }
}
