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
    public Generateur(String nom, int capaciteMax) {//Constructeur
        this.nom = nom;
        this.capaciteMax = capaciteMax;
    }

    
    /**
     * Getter qui retourne le nom du generateur.
     * @return Le nom du générateur.
     */
    public String getNom() {//Getter qui retourne le nom du generateur
        return nom;
    }

    /**
     * Setter pour modifier le nom du generateur.
     * @param nom Le nouveau nom du générateur.
     */
    public void setNom(String nom) {//Setter pour modifier le nom du generateur
        this.nom = nom;
    }

    /**
     * Getter pour retourner la capacite maximale du generateur.
     * @return La capacité maximale en kW.
     */
    public int getCapaciteMax() {//Getter pour retourner la capacite maximale du generateur
        return capaciteMax;
    }

    /**
     * Setter pour modifier la capacite maximale.
     * @param capaciteMax La nouvelle capacité maximale en kW.
     */
    public void setCapaciteMax(int capaciteMax) {//Setter pour modifier la capacite maximale 
        this.capaciteMax = capaciteMax;
    }

    
    
    /**
     * Redifinition de equals qui compare deux generateur par leur noms (insensible a la casse).
     * L'égalité est basee uniquement sur le nom.
     * @param obj (l'objet à comparer).
     * @return true si les noms sont identiques, false sinon.
     */
    @Override
    public boolean equals(Object obj) {//Redifinition de equals qui compare deux generateur par leur noms (insensible a la casse)
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Generateur generateur = (Generateur) obj;
        return nom.equalsIgnoreCase(generateur.nom);
    }

    
    /**
     * Redifinition de hashCode. 
     * Calcule le hash code basé sur le nom (insensible à la casse) 
     * Pour garantir la cohérence avec la méthode equals.
     * @return Le hash code.
     */
    @Override
    public int hashCode() {//Redifinition de hashCode
        return Objects.hash(nom.toLowerCase());
    }

    
    /**
     * Representation textuelle du générateur.
     * @return La chaîne de caractères représentant le générateur.
     */
    @Override
    public String toString() {
        return nom + " (" + capaciteMax + " kW)";
    }
}