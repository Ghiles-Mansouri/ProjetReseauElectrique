package modele;
import java.util.Objects;

/**
 * Représente un générateur de production d'électricité
 * Ne contient QUE les informations de base du générateur
 * Les calculs (tauxUtilisation, surcharge) sont gérés par la classe Triplet
 */
public class Generateur {
    private String nom;
    private int capaciteMax;

    public Generateur(String nom, int capaciteMax) {
        this.nom = nom;
        this.capaciteMax = capaciteMax;
    }

    // === GETTERS ET SETTERS ===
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

    // === MÉTHODES UTILITAIRES ===
    
    /**
     * Compare deux générateurs par leur nom (insensible à la casse)
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Generateur generateur = (Generateur) obj;
        return nom.equalsIgnoreCase(generateur.nom);
    }

    /**
     * HashCode basé sur le nom (insensible à la casse)
     */
    @Override
    public int hashCode() {
        return Objects.hash(nom.toLowerCase());
    }

    /**
     * Représentation textuelle du générateur
     */
    @Override
    public String toString() {
        return nom + " (" + capaciteMax + " kW)";
    }
}