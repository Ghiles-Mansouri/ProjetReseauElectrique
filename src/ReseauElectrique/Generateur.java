package ReseauElectrique;
import java.util.ArrayList;

public class Generateur {

    private String nom;
    private int capaciteMax;
    private ArrayList<Connexion> connexions;

    public Generateur(String nom, int capaciteMax) {
        this.nom = nom;
        this.capaciteMax = capaciteMax;
        this.connexions = new ArrayList<>();
    }

    public double tauxUtilisation() {
        double somme = 0;
        if (connexions.isEmpty()) return 0;

        for (Connexion c : connexions) {
            somme += c.getMaison().getConsommation().getConsommation();
        }
        return somme / capaciteMax;
    }

    public double surcharge() {
        double somme = 0;
        if (connexions.isEmpty()) return 0;

        for (Connexion c : connexions) {
            somme += c.getMaison().getConsommation().getConsommation();
        }

        return Math.max(0, (somme - capaciteMax) / capaciteMax);
    }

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

    public void ajouterConnexion(Connexion connexion) {
        connexions.add(connexion);
    }

    @Override
    public String toString() {
        return "Generateur [nom=" + nom + ", capaciteMax=" + capaciteMax +
                ", connexions=" + connexions.size() + "]";
    }
}
