package modele;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe centrale représentant le réseau électrique.
 * Gère les maisons, les générateurs ainsi que leurs connexions.
 * Remplace l'ancienne classe Connexion par une HashMap.
 */
public class Reseau {

    private ArrayList<Maison> maisons;           // Liste des maisons
    private ArrayList<Generateur> generateurs;   // Liste des générateurs
    private HashMap<Maison, Generateur> connexions; // Relation Maison -> Generateur
    private double severitePenalisation = 10.0;

    public Reseau() {
        this.maisons = new ArrayList<>();
        this.generateurs = new ArrayList<>();
        this.connexions = new HashMap<>();
    }

    // ================== MAISONS ==================

    /** Ajoute une maison au réseau */
    public void ajouterMaison(Maison maison) { maisons.add(maison); }

    /** Retourne la liste des maisons */
    public ArrayList<Maison> getMaisons() { return new ArrayList<>(maisons); }

    /** Recherche une maison par nom */
    public Maison getMaisonParNom(String nom) {
        for (Maison m : maisons) if(m.getNom().equalsIgnoreCase(nom)) return m;
        return null;
    }


    // ================== GENERATEURS ==================

    /** Ajoute un générateur au réseau */
    public void ajouterGenerateur(Generateur generateur) { generateurs.add(generateur); }

    /** Retourne la liste des générateurs */
    public ArrayList<Generateur> getGenerateurs() { return new ArrayList<>(generateurs); }

    /** Recherche un générateur par nom */
    public Generateur getGenerateurParNom(String nom) {
        for (Generateur g : generateurs) if(g.getNom().equalsIgnoreCase(nom)) return g;
        return null;
    }


    // ================== CONNEXIONS ==================

    /** Connecte une maison à un générateur */
    public void ajouterConnexion(Maison m, Generateur g) { connexions.put(m, g); }

    /** Supprime une connexion */
    public void supprimerConnexion(Maison m) { connexions.remove(m); }

    /** Retourne la map complète Maison->Generateur */
    public HashMap<Maison, Generateur> getConnexions(){ return new HashMap<>(connexions); }

    /** Vérifie si une maison est reliée */
    public boolean estConnectee(Maison m) { return connexions.containsKey(m); }

    /** Générateur auquel est reliée une maison */
    public Generateur getGenerateurDeMaison(Maison m){ return connexions.get(m); }

    /** Liste des maisons alimentées par un générateur */
    public ArrayList<Maison> getMaisonsDeGenerateur(Generateur g){
        ArrayList<Maison> list = new ArrayList<>();
        for(Map.Entry<Maison,Generateur> e : connexions.entrySet())
            if(e.getValue().equals(g)) list.add(e.getKey());
        return list;
    }

    public void setSeveritePenalisation (double s) {
    	severitePenalisation = s;
    }
    
    public double getSeveritePenalisation () {
    	return severitePenalisation;
    }

    // ================== CALCULS RÉSEAU ==================

    /** Taux d'utilisation = charge consommée / capacité max */
    public double tauxUtilisation(Generateur g){
        ArrayList<Maison> list = getMaisonsDeGenerateur(g);
        if(list.isEmpty()) return 0;

        double charge=0;
        for(Maison m:list) charge+=m.getConsommation().getConsommation();
        return charge/g.getCapaciteMax();
    }

    /** Surcharge d'un générateur en % au-delà de sa capacité */
    public double surcharge(Generateur g){
        ArrayList<Maison> list=getMaisonsDeGenerateur(g);
        if(list.isEmpty()) return 0;

        double charge=0;
        for(Maison m:list) charge+=m.getConsommation().getConsommation();
        return Math.max(0,(charge-g.getCapaciteMax())/g.getCapaciteMax());
    }

    /** Taux moyen d'utilisation du réseau */
    public double moyenneTauxUtilisation(){
        if(generateurs.isEmpty()) return 0;
        double sum=0;
        for(Generateur g:generateurs) sum+=tauxUtilisation(g);
        return sum/generateurs.size();
    }

    /** Dispersion = somme des écarts absolus à la moyenne */
    public double dispersion(){
        if(generateurs.isEmpty()) return 0;
        double moy=moyenneTauxUtilisation(), ecart=0;
        for(Generateur g:generateurs) ecart+=Math.abs(tauxUtilisation(g)-moy);
        return ecart;
    }

    /** Surcharge totale = somme de toutes les surcharges */
    public double surchargeTotale(){
        double sum=0;
        for(Generateur g:generateurs) sum+=surcharge(g);
        return sum;
    }

    /** Coût global = dispersion + 10 × surcharge totale */
    public double cout(){
    	return dispersion()+(this.severitePenalisation*surchargeTotale()); 
    }


    // ================== AFFICHAGE ==================

    @Override
    public String toString(){
        StringBuilder sb=new StringBuilder();
        sb.append("\n======= RESEAU ELECTRIQUE =======\n\n");

        // ----- Générateurs -----
        sb.append("GENERATEURS:\n");
        if(generateurs.isEmpty()) sb.append("  Aucun generateur\n");
        else {
            for(Generateur g:generateurs){
                sb.append("+ ").append(g.getNom()).append(" (")
                  .append(g.getCapaciteMax()).append(" kW)\n");
                sb.append("  Charge : ").append(String.format("%.1f",tauxUtilisation(g)*g.getCapaciteMax()))
                  .append("/").append(g.getCapaciteMax()).append(" kW\n");
                sb.append("  Taux   : ").append(String.format("%.1f",tauxUtilisation(g)*100)).append("%\n");

                if(surcharge(g)>0)
                    sb.append("  SURCHARGE : ").append(String.format("%.1f",surcharge(g)*100)).append("% !!!\n");

                ArrayList<Maison> lm=getMaisonsDeGenerateur(g);
                if(lm.isEmpty()) sb.append("  -> Aucune maison reliee\n");
                else{
                    sb.append("  Maisons reliees:\n");
                    for(Maison m:lm) sb.append("   - ").append(m.getNom())
                                        .append(" (").append(m.getConsommation()).append(")\n");
                }
                sb.append("\n");
            }
        }

        // ----- Maisons non connectées -----
        sb.append("\nMAISONS NON CONNECTEES:\n");
        boolean aucune=true;
        for(Maison m:maisons)
            if(!estConnectee(m)){ sb.append(" - ").append(m.getNom()).append("\n"); aucune=false; }
        if(aucune) sb.append("  Aucune, tout est OK.\n");

        // ----- Statistiques globales -----
        sb.append("\nSTATISTIQUES:\n");
        sb.append(" - Cout total        : ").append(String.format("%.3f",cout())).append("\n");
        sb.append(" - Dispersion        : ").append(String.format("%.3f",dispersion())).append("\n");
        sb.append(" - Surcharge totale  : ").append(String.format("%.3f",surchargeTotale())).append("\n");
        sb.append(" - Taux moyen        : ").append(String.format("%.1f",moyenneTauxUtilisation()*100)).append("%\n");

        return sb.toString();
    }
}
