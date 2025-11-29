package modele;
import java.util.Objects;

//Class représentant une maison
public class Maison {

    private String nom;
    private TypeConsommation consommation;

    public Maison(String nom, TypeConsommation consommation) { // Constructeur 
        this.nom = nom;
        this.consommation = consommation;
    }

  //Getters & setters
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
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Maison maison = (Maison) obj;
        return nom.equalsIgnoreCase(maison.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom.toLowerCase());
    }

    @Override
    public String toString() {
        return nom + " (" + consommation + " - " + consommation.getConsommation() + " kW)";
    }
}
