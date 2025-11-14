package ReseauElectrique;
import java.util.ArrayList;

//Class représentant une maison
public class Maison {

    private String nom;
    private TypeConsommation consommation;
    private ArrayList <Connexion> connexions;// Connexions vers les générateurs

    public Maison(String nom, TypeConsommation consommation) { // Constructeur 
        this.nom = nom;
        this.consommation = consommation;
        this.connexions = new ArrayList <>();
    }

   
    public void addConnexion(Connexion connexion) { // Ajoute une connexion à la maison
        connexions.add(connexion);
    }
    
  //Getters & setters
    public ArrayList <Connexion> getConnexions() {
        return connexions;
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

  //Redéfinition de la méthode toString
    @Override
    public String toString() {
        return "Maison [nom=" + nom + ", consommation=" + consommation + "]";
    }
}
