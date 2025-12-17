package modele;
import java.util.Objects;

/**
 * Classe sui represente la maison dans le reseau.
 * Elle est caracterisee par son nom et son type de consommation.
 */
public class Maison {

    /** Nom de la maison. */
    private String nom;//Nom de la maison
    
    /** Enum qui represente le niveau de consommation de la maison. */
    private TypeConsommation consommation;//Enum qui represente la consommation de la maison

    /**
     * Constructeur d'une maison.
     * @param nom de la maison.
     * @param consommation (le type de consommation de la maison (BASSE, NORMAL, FORTE)).
     */
    public Maison(String nom, TypeConsommation consommation) { 
        this.nom = nom;
        this.consommation = consommation;
    }


    /**
     * Getter qui retourne le nom de la maison.
     * @return Le nom.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Setter pour modifier le nom de la maison.
     * @param nom Le nouveau nom.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Getter qui retourne le type consommation (Enum).
     * @return Le type consommation.
     */
    public TypeConsommation getConsommation() {
        return consommation;
    }

    /**
     * Setter pour modifier le type consommation.
     * @param consommation Le nouveau type de consommation.
     */
    public void setConsommation(TypeConsommation consommation) {
        this.consommation = consommation;
    }

    /**
     * Redifinition de equals qui compare deux maisons par leur noms (insensible a la casse).
     * L'égalité est basée uniquement sur le nom.
     * @param obj L'objet à comparer.
     * @return true si les noms sont identiques, false sinon.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Maison maison = (Maison) obj;
        return nom.equalsIgnoreCase(maison.nom);
    }

    /**
     * Redifinition de hashCode. Calcule le hash code base sur le nom (insensible à la casse)
     * pour garantir la cohérence avec la méthode equals.
     * @return Le hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(nom.toLowerCase());
    }

    /**
     * Représentation textuelle de la maison 
     * (ex: Maison1 (NORMAL - 20 kW)).
     * @return La chaîne de caractères représentant la maison.
     */
    @Override
    public String toString() {
        return nom + " (" + consommation + " - " + consommation.getConsommation() + " kW)";
    }
}