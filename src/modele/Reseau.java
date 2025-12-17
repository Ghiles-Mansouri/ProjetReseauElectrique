package modele;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe centrale representant le reseau electrique.
 * Gere les maisons, les generateurs ainsi que leurs connexions.
 */

public class Reseau {

    private HashMap<String,Maison> maisons;  /** HashMap pour stocker les maisons en passant son nom comme cle et l'objet en valeur, ce qui nous permet une recherche rapide, on accede directement a l'element souhaite, ce qui nous donne une complexite de O(1) */          
    private HashMap<String,Generateur> generateurs;  /** HashMap pour stocker les generateurs en passant son nom (en minuscule) comme cle et l'objet en valeur, ce qui nous permet une recherche rapide, on accede directement a l'element souhaite, ce qui nous donne une complexite de O(1) */
    private HashMap<Maison, Generateur> connexions; /** Connexion Maison -> Generateur */
    private double severitePenalisation = 10.0; /** Severite de penalisation par defaut 10 */

    /**
     * Constructeur par defaut
     * */
    public Reseau() { 
        this.maisons = new HashMap<>();
        this.generateurs = new HashMap<>();
        this.connexions = new HashMap<>();
    }


    /**
     * Ajoute une maison au reseau. 
     * Utilise le nom de la maison comme cle pour la rapidite.
     * @param maison (la maison a ajouter).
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
     * Recherche une maison par son nom (insensible a la casse) en O(1).
     * @param nom (le nom de la maison a chercher).
     * @return La maison trouvee, ou null si elle n'existe pas.
     */ 
    public Maison getMaisonParNom(String nom) {
       return maisons.get(nom.toLowerCase());
    }


    /**
     * Ajoute un generateur au reseau. 
     * Utilise le nom du generateur comme cle pour la rapidite.
     * @param generateur le generateur a ajouter.
     */
    public void ajouterGenerateur(Generateur generateur) { 
        generateurs.put(generateur.getNom().toLowerCase(), generateur);
}

    /**
     * Retourne une copie de la liste des generateur (les valeurs de la Map).
     * @return Une nouvelle ArrayList contenant les generateurs.
     */
    public ArrayList<Generateur> getGenerateurs() { 
        return new ArrayList<>(generateurs.values()); 
        }

    /**
     * Recherche un generateur par son nom (insensible a la casse) en O(1).
     * @param nom (le nom du generateur a chercher).
     * @return Le generateur trouve, ou null si il n'existe pas.
     */
    public Generateur getGenerateurParNom(String nom) {
        return generateurs.get(nom.toLowerCase());
    }



    /**
     * Connecte une maison a un generateur. 
     * Si la maison etait deja connectee, la connexion est mise a jour.
     * @param m La maison.
     * @param g Le generateur de destination.
     */
    public void ajouterConnexion(Maison m, Generateur g) { 
        connexions.put(m, g); 
        }

    /**
     * Supprime la connexion d'une maison donnee.
     * @param m La maison dont on supprime la connexion.
     */
    public void supprimerConnexion(Maison m) { 
        connexions.remove(m); 
        }

    /**
     * Retourne une copie de la Map complete les connexions (Maison - Generateur).
     * @return Une nouvelle HashMap contenant les connexions.
     */
    public HashMap<Maison, Generateur> getConnexions(){
        return new HashMap<>(connexions); 
        }

    /**
     * Verifie si une maison est reliee a un generateur.
     * @param m La maison a verifier.
     * @return true si la maison est connectee, false sinon.
     */
    public boolean estConnectee(Maison m) { 
        return connexions.containsKey(m); 
        }

    /**
     * Retourne le generateur auquel est reliee une maison.
     * @param m La maison.
     * @return Le generateur, ou null si la maison n'est pas connectee.
     */
    public Generateur getGenerateurDeMaison(Maison m){ 
        return connexions.get(m); 
        }

    /**
     * Liste des maisons alimentees par un generateur donne.
     * @param g Le generateur.
     * @return Une liste des maisons connectees a ce generateur.
     */
    public ArrayList<Maison> getMaisonsDeGenerateur(Generateur g){
        ArrayList<Maison> list = new ArrayList<>();
        for(Map.Entry<Maison,Generateur> e : connexions.entrySet())
            if(e.getValue().equals(g)) list.add(e.getKey());
        return list;
    }

    /**
     * Definit le coefficient de severite de penalisation (P dans la formule du cout).
     * @param s La nouvelle valeur de severite.
     */
    public void setSeveritePenalisation (double s) {
        severitePenalisation = s;
    }
    
    /**
     * Retourne le coefficient de severite de penalisation.
     * @return La severite de penalisation.
     */
    public double getSeveritePenalisation () {
        return severitePenalisation;
    }

    
    /**
     * Calcule le taux d'utilisation d'un generateur (charge consommee / capacite max).
     * @param g Le generateur.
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
     * Calcule la surcharge d'un generateur en pourcentage (0 si aucune surcharge).
     * @param g Le generateur.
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
     * Calcule le taux moyen d'utilisation de tous les generateurs du reseau.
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
     * Calcule la dispersion du reseau (somme des ecarts absolus a la moyenne).
     * Mesure l'equilibre de la charge.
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
     * Calcule la surcharge totale du reseau (somme des surcharges de tous les generateurs).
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
     * Calcule le cout global du reseau (Dispersion + P * Surcharge Totale)
     * @return Le cout total.
     */
    public double cout(){
        return dispersion()+(this.severitePenalisation*surchargeTotale()); 
    }

    /**
     * Fournit une representation textuelle complete de l'etat du reseau.
     * @return Une chaine de caracteres detaillant les generateurs, les maisons connectees et les statistiques.
     */
    @Override
    public String toString(){
        StringBuilder sb=new StringBuilder();
        sb.append("\n                  RESEAU ELECTRIQUE \n\n");


        sb.append("GENERATEURS:\n");
        if(generateurs.isEmpty()) sb.append(" Aucun generateur\n");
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
                if(lm.isEmpty()) sb.append(" -> Aucune maison reliee\n");
                else{
                    sb.append(" -> Maisons reliees:\n");
                    for(Maison m:lm) sb.append("   - ").append(m.getNom())
                                             .append(" (").append(m.getConsommation()).append(")\n");
                }
                sb.append("\n");
            }
        }

    
        sb.append("\nMAISONS NON CONNECTEES:\n");
        boolean aucune=true;
        for(Maison m:maisons.values()) {
            if(!estConnectee(m)){ sb.append(" - ").append(m.getNom()).append("\n"); aucune=false; 
            }
            }
        if(aucune) {
            sb.append("Aucune\n");
        }

        return sb.toString();
    }
}