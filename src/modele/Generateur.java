package modele;
import java.util.Objects;


/**
 * Classe qui represente le generateur dans le reseau
 */
public class Generateur {
	
    /** Nom du générateur */
    private String nom;
    
    /** La capacite maximale du generateur */
    private int capaciteMax;

    /**
     * Constructeur du générateur.
     */
    public Generateur(String nom, int capaciteMax) {
        this.nom = nom;
        this.capaciteMax = capaciteMax;
    }

    
    /**
     * Getter qui retourne le nom du generateur.
     * @return Le nom du générateur.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Setter pour modifier le nom du générateur.
     * @param nom Le nouveau nom du générateur.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Getter pour retourner la capacité maximale du générateur.
     * @return La capacité maximale en kW.
     */
    public int getCapaciteMax() {
        return capaciteMax;
    }

    /**
     * Setter pour modifier la capacité maximale.
     * @param capaciteMax La nouvelle capacité maximale en kW.
     */
    public void setCapaciteMax(int capaciteMax) {
        this.capaciteMax = capaciteMax;
    }

    
    
    /**
     * Redéfinition de equals qui compare deux générateur par leur noms (insensible à la casse).
     * L'égalité est basée uniquement sur le nom.
     * @param obj (l'objet à comparer).
     * @return true si les noms sont identiques, false sinon.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Generateur generateur = (Generateur) obj;
        return nom.equalsIgnoreCase(generateur.nom);
    }

    
    /**
     * Redéfinition de hashCode. 
     * Calcule le hash code basé sur le nom (insensible à la casse) 
     * Pour garantir la cohérence avec la méthode equals.
     * @return Le hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(nom.toLowerCase());
    }

    
    /**
     * Représentation textuelle du générateur.
     * @return La chaîne de caractères représentant le générateur.
     */
    @Override
    public String toString() {
        return nom + " (" + capaciteMax + " kW)";
    }
}