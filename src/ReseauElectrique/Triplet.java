package ReseauElectrique;

import java.util.ArrayList;

//Class centrale qui regroupe toutes les maisons, générateurs et connexions du réseau
public class Triplet {
    
    private ArrayList<Maison> maisons;// Liste des maisons du réseau
    private ArrayList<Generateur> generateurs;// Liste des générateurs
    private ArrayList<Connexion> connexions;// Liste des connexion

    public Triplet() {// Constructeur
        this.maisons = new ArrayList<>();
        this.generateurs = new ArrayList<>();
        this.connexions = new ArrayList<>();
    }

    public void ajouterMaison(Maison maison) { // Ajoute une maison au réseau
        maisons.add(maison);
    }

    public void ajouterGenerateur(Generateur generateur) {// Ajoute un générateur au réseau
        generateurs.add(generateur);
    }

    public void ajouterConnexion(Connexion connexion) {// Ajoute une connexion au réseau
        connexions.add(connexion);
    }

    public double moyenne() {// Calcule la moyenne du taux d'utilisation des générateurs
        if (generateurs.isEmpty()) return 0;//0 si y a pas de générateurs

        double somme = 0;
        for (Generateur g : generateurs) {
            somme += g.tauxUtilisation();
        }
        return somme / generateurs.size();
    }

    public double dispersion() {// Calcule la dispersion des taux d'utilisation (somme des écarts absolus à la moyenne)
        if (generateurs.isEmpty()) return 0;//0 si y a pas de générateurs

        double somme = 0;
        for (Generateur g : generateurs) {
            somme += Math.abs(g.tauxUtilisation() - moyenne());
        }
        return somme;
    }

    public double surcharge() {// Additionne les surcharges de tous les générateurs
        if (generateurs.isEmpty()) return 0;//0 si y a pas de générateurs

        double somme = 0;
        for (Generateur g : generateurs) {
            somme += g.surcharge();
        }
        return somme;
    }

    public double cout() {//Calcule le coût du réseau
        return dispersion() + (10 * surcharge());
    }

  //Getters & setters
    public ArrayList<Maison> getMaisons() {
        return maisons;
    }

    public ArrayList<Generateur> getGenerateurs() {
        return generateurs;
    }

    public ArrayList<Connexion> getConnexions() {
        return connexions;
    }
  
  //Redéfinition de la méthode toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("\nÉtat du Réseau Électrique\n\n");

        sb.append("Générateurs :\n");
        if (generateurs.isEmpty()) {
            sb.append("  Aucun générateur ajouté.\n");
        } else {
            for (Generateur g : generateurs) {
                sb.append(" - ")
                  .append(g.getNom())
                  .append(" (")
                  .append(g.getCapaciteMax())
                  .append(" kW)\n");
            }
        }

        sb.append("\nMaisons :\n");
        if (maisons.isEmpty()) {
            sb.append("  Aucune maison ajoutée.\n");
        } else {
            for (Maison m : maisons) {
                sb.append(" - ").append(m.getNom()).append(" : ");
                if (m.getConnexions().isEmpty()) {
                    sb.append("Non connectée");
                } else {
                    sb.append("connectée à ")
                      .append(m.getConnexions().get(0).getGenerateur().getNom());
                }
                sb.append("\n");
            }
        }

        sb.append("\n");
        return sb.toString();
    }


}
