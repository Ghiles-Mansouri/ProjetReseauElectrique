package modele;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

 /**
 * Classe centrale représentant le réseau.
 * Gère les maisons, les générateurs ainsi que leurs connexions.
 */
 public class Reseau {

    private HashMap<String,Maison> maisons;  /** HashMap stockant les maisons par nom. L'utilisation du nom comme clé permet une recherche directe de l'objet avec une complexité de O(1) */          
    private HashMap<String,Generateur> generateurs;  /** HashMap stockant les générateurs par nom. L'utilisation du nom comme clé permet une recherche directe de l'objet avec une complexité de O(1) */
    private HashMap<Maison, Generateur> connexions; /** Connexion Maison -> Générateur */
    private double severitePenalisation = 10.0; /** Sévérité de pénalisation par défaut 10 */

    /**
     * Constructeur par défaut.
     */
    public Reseau() { 
        this.maisons = new HashMap<>();
        this.generateurs = new HashMap<>();
        this.connexions = new HashMap<>();
    }


    /**
     * Ajoute une maison au réseau. 
     * Utilise le nom de la maison comme clé pour la rapidité.
     * @param maison (la maison à ajouter).
     */
    public void ajouterMaison(Maison maison) { 
        maisons.put(maison.getNom().toLowerCase(), maison); 
        }

    /**
     * Retourne une copie de la liste des maisons (les valeurs de la Map).
     * @return Une nouvelle ArrayList contenant les maisons.
     */
    public ArrayList<Maison> getMaisons() { 
        return new ArrayList<>(maisons.values()); }

    /**
     * Recherche une maison par son nom (insensible à la casse) en O(1).
     * @param nom (le nom de la maison à chercher).
     * @return La maison trouvée, ou null si elle n'existe pas.
     */ 
    public Maison getMaisonParNom(String nom) {
       return maisons.get(nom.toLowerCase());
    }


    /**
     * Ajoute un générateur au réseau. 
     * Utilise le nom du générateur comme clé pour la rapidité.
     * @param generateur (le générateur à ajouter).
     */
    public void ajouterGenerateur(Generateur generateur) { 
        generateurs.put(generateur.getNom().toLowerCase(), generateur);
}

    /**
     * Retourne une copie de la liste des générateurs (les valeurs de la Map).
     * @return Une nouvelle ArrayList contenant les générateurs.
     */
    public ArrayList<Generateur> getGenerateurs() { 
        return new ArrayList<>(generateurs.values()); 
        }

    /**
     * Recherche un générateur par son nom (insensible à la casse) en O(1).
     * @param nom (le nom du générateur à chercher).
     * @return Le générateur trouvé, ou null s'il n'existe pas.
     */
    public Generateur getGenerateurParNom(String nom) {
        return generateurs.get(nom.toLowerCase());
    }



    /**
     * Connecte une maison à un générateur. 
     * Si la maison était déjà connectée, la connexion est mise à jour.
     * @param m La maison.
     * @param g Le générateur de destination.
     */
    public void ajouterConnexion(Maison m, Generateur g) { 
        connexions.put(m, g); 
        }

    /**
     * Supprime la connexion d'une maison donnée.
     * @param m La maison dont on supprime la connexion.
     */
    public void supprimerConnexion(Maison m) { 
        connexions.remove(m); 
        }

    /**
     * Retourne une copie de la Map complète.
     * @return Une nouvelle HashMap contenant les connexions.
     */
    public HashMap<Maison, Generateur> getConnexions(){
        return new HashMap<>(connexions); 
        }

    /**
     * Vérifie si une maison est reliée à un générateur.
     * @param m La maison à vérifier.
     * @return true si la maison est connectée, false sinon.
     */
    public boolean estConnectee(Maison m) { 
        return connexions.containsKey(m); 
        }

    /**
     * Retourne le générateur auquel est reliée une maison.
     * @param m La maison.
     * @return Le générateur, ou null si la maison n'est pas connectée.
     */
    public Generateur getGenerateurDeMaison(Maison m){ 
        return connexions.get(m); 
        }

    /**
     * Liste des maisons alimentées par un générateur donné.
     * @param g Le générateur.
     * @return Une liste des maisons connectées à ce générateur.
     */
    public ArrayList<Maison> getMaisonsDeGenerateur(Generateur g){
        ArrayList<Maison> list = new ArrayList<>();
        for(Map.Entry<Maison,Generateur> e : connexions.entrySet())
            if(e.getValue().equals(g)) list.add(e.getKey());
        return list;
    }

    /**
     * Définit le coefficient de sévérité de pénalisation (P dans la formule du coût).
     * @param s La nouvelle valeur de sévérité.
     */
    public void setSeveritePenalisation (double s) {
        severitePenalisation = s;
    }
    
    /**
     * Retourne le coefficient de sévérité de pénalisation.
     * @return La sévérité de pénalisation.
     */
    public double getSeveritePenalisation () {
        return severitePenalisation;
    }

    
    /**
     * Calcule le taux d'utilisation d'un générateur (charge consommée / capacité max).
     * @param g Le générateur.
     * @return Le taux d'utilisation (valeur entre 0 et > 1.0 en cas de surcharge).
     */
    public double tauxUtilisation(Generateur g){
        ArrayList<Maison> list = getMaisonsDeGenerateur(g);
        if(list.isEmpty()) return 0;

        double charge=0;
        for(Maison m:list) charge+=m.getConsommation().getConsommation();
        return charge/g.getCapaciteMax();
    }


    /**
     * Calcule la surcharge d'un générateur en pourcentage (0 si aucune surcharge).
     * @param g Le générateur.
     * @return La surcharge (valeur >= 0).
     */
    public double surcharge(Generateur g){
        ArrayList<Maison> list=getMaisonsDeGenerateur(g);
        if(list.isEmpty()) return 0;

        double charge=0;
        for(Maison m:list) charge+=m.getConsommation().getConsommation();
        return Math.max(0,(charge-g.getCapaciteMax())/g.getCapaciteMax());
    }


    /**
     * Calcule le taux moyen d'utilisation de tous les générateurs du réseau.
     * @return Le taux moyen d'utilisation.
     */
    public double moyenneTauxUtilisation(){
        if(generateurs.isEmpty()) return 0;
        double sum=0;
        for(Generateur g:generateurs.values()) {
            sum+=tauxUtilisation(g);
        }
        return sum/generateurs.size();
    }


    /**
     * Calcule la dispersion du réseau (somme des écarts absolus à la moyenne).
     * Mesure l'équilibre de la charge.
     * @return La dispersion.
     */
    public double dispersion(){
        if(generateurs.isEmpty()) return 0;
        double moy=moyenneTauxUtilisation(), ecart=0;
        for(Generateur g:generateurs.values()) { 
            ecart+=Math.abs(tauxUtilisation(g)-moy);
        }
        return ecart;
        }
        
    
    /**
     * Calcule la surcharge totale du réseau (somme des surcharges de tous les générateurs).
     * @return La surcharge totale.
     */
    public double surchargeTotale(){
        double sum=0;
        for(Generateur g:generateurs.values()) {
            sum+=surcharge(g);
        }
        return sum;
    }

    
    /**
     * Calcule le coût global du réseau (Dispersion + P * Surcharge Totale).
     * @return Le coût total.
     */
    public double cout(){
        return dispersion()+(this.severitePenalisation*surchargeTotale()); 
    }

    /**
     * Fournit une représentation textuelle complète de l'état du réseau.
     * @return Une chaîne de caractères détaillant les générateurs, les maisons connectées et les statistiques.
     */
    @Override
    public String toString(){
        StringBuilder sb=new StringBuilder();
        sb.append("\n                 RÉSEAU ÉLECTRIQUE \n\n");


        sb.append("GÉNÉRATEURS:\n");
        if(generateurs.isEmpty()) sb.append(" Aucun générateur\n");
        else {
            for(Generateur g:generateurs.values()){
                sb.append(" Nom : ").append(g.getNom()).append("\n Capacité : (")
                  .append(g.getCapaciteMax()).append(" kW)\n");
                sb.append(" Charge : ").append(String.format("%.1f",tauxUtilisation(g)*g.getCapaciteMax()))
                  .append("/").append(g.getCapaciteMax()).append(" kW\n");
                sb.append(" Taux   : ").append(String.format("%.1f",tauxUtilisation(g)*100)).append("%\n");

                if(surcharge(g)>0)
                    sb.append(" SURCHARGE : ").append(String.format("%.1f",surcharge(g)*100)).append("% !!!\n");

                ArrayList<Maison> lm=getMaisonsDeGenerateur(g);
                if(lm.isEmpty()) sb.append(" -> Aucune maison reliée\n");
                else{
                    sb.append(" -> Maisons reliées:\n");
                    for(Maison m:lm) sb.append("   - ").append(m.getNom())
                                             .append(" (").append(m.getConsommation()).append(")\n");
                }
                sb.append("\n");
            }
        }

        return sb.toString();
    }
}