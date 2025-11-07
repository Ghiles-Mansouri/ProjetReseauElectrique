package ReseauElectrique;
import java.util.ArrayList;
public class Maison {

    private String nom;
    private TypeConsommation consommation;
    private ArrayList <Connexion> connexions;

    public Maison(String nom, TypeConsommation consommation) {
        this.nom = nom;
        this.consommation = consommation;
        this.connexions = new ArrayList <>();
    }

    public ArrayList <Connexion> getConnexions() {
        return connexions;
    }

    public void addConnexion(Connexion connexion) {
        connexions.add(connexion);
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

    @Override
    public String toString() {
        return "Maison [nom=" + nom + ", consommation=" + consommation + "]";
    }
}
