package ReseauElectrique;

import java.util.ArrayList;

public class Triplet {
    
    private ArrayList<Maison> maisons;
    private ArrayList<Generateur> generateurs;
    private ArrayList<Connexion> connexions;

    public Triplet() {
        this.maisons = new ArrayList<>();
        this.generateurs = new ArrayList<>();
        this.connexions = new ArrayList<>();
    }

    public void ajouterMaison(Maison maison) {
        maisons.add(maison);
    }

    public void ajouterGenerateur(Generateur generateur) {
        generateurs.add(generateur);
    }

    public void ajouterConnexion(Connexion connexion) {
        connexions.add(connexion);
    }

    public double moyenne() {
        if (generateurs.isEmpty()) return 0;

        double somme = 0;
        for (Generateur g : generateurs) {
            somme += g.tauxUtilisation();
        }
        return somme / generateurs.size();
    }

    public double dispersion() {
        if (generateurs.isEmpty()) return 0;

        double somme = 0;
        for (Generateur g : generateurs) {
            somme += Math.abs(g.tauxUtilisation() - moyenne());
        }
        return somme;
    }

    public double surcharge() {
        if (generateurs.isEmpty()) return 0;

        double somme = 0;
        for (Generateur g : generateurs) {
            somme += g.surcharge();
        }
        return somme;
    }

    public double cout() {
        return dispersion() + (10 * surcharge());
    }

    public ArrayList<Maison> getMaisons() {
        return maisons;
    }

    public ArrayList<Generateur> getGenerateurs() {
        return generateurs;
    }

    public ArrayList<Connexion> getConnexions() {
        return connexions;
    }
  

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("\nÉtat du Réseau Électrique \n\n");

        sb.append("Générateurs :\n");
        if (generateurs.isEmpty()) {
            sb.append("  Aucun générateur ajouté.\n");
        } else {
            for (Generateur g : generateurs) {
                sb.append(" - ").append(g.getNom())
                  .append(" (").append(g.getCapaciteMax()).append(" kW)")
                  .append(" : - Maisons : ");

                if (g.getConnexions().isEmpty()) {
                    sb.append("Aucune");
                } else {
                    for (Connexion c : g.getConnexions()) {
                        sb.append(c.getMaison().getNom()).append(" ");
                    }
                }
                sb.append("\n");
            }
        }

        sb.append("\nMaisons :\n");
        if (maisons.isEmpty()) {
            sb.append("  Aucune maison ajoutée.\n");
        } else {
            for (Maison m : maisons) {
                sb.append(" - ").append(m.getNom())
                  .append(" : ");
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
