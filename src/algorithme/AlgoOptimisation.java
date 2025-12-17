package algorithme;

import modele.Reseau;
import modele.Maison;
import modele.Generateur;
import java.util.List;
import java.util.Random;

/**
 * Implémentation de l'algorithme d'optimisation Hill Climbing avec Redémarrages Aléatoires.
 * Cette technique permet d'échapper aux optima locaux et d'augmenter les chances de trouver 
 * l'optimum global (souvent Coût 0 dans les cas simples).
 */
public class AlgoOptimisation {
    
    private static final int MAX_CYCLES_SANS_AMELIORATION = 100;
    private static final int NB_REDEMARRAGES = 10; 

    /**
     * Tente de trouver la MEILLEURE solution locale en effectuant plusieurs redémarrages (Random Restarts).
     * @param S Le réseau initial (utilisé comme base pour les copies).
     * @return Le réseau ayant le coût le plus faible après tous les redémarrages.
     */
    public static Reseau optimiser(Reseau S) {
        
        Reseau meilleurReseauGlobal = null;
        double meilleurCoutGlobal = Double.MAX_VALUE;
        
        // --- Affichage Minimal au Démarrage (Optionnel, peut être supprimé si trop de détails) ---
        // System.out.println("--- DÉMARRAGE OPTIMISATION (Hill Climbing avec 10 Redémarrages) ---");
        
        // Boucle externe pour les redémarrages
        for (int r = 1; r <= NB_REDEMARRAGES; r++) {
            
            // 1. Crée une copie du réseau initial (sans ses connexions)
            Reseau reseauCourant = copierReseau(S); 
            
            // 2. Randomisation de la configuration de départ
            randomiserConnexions(reseauCourant); 
            
            double coutActuel = reseauCourant.cout();
            int cyclesSansAmelioration = 0;
            
            // --- CŒUR DU HILL CLIMBING ---
            while (cyclesSansAmelioration < MAX_CYCLES_SANS_AMELIORATION) {
                
                double meilleurCoutCycle = coutActuel;
                Maison meilleureMaison = null;
                Generateur meilleurGenerateur = null;

                // Recherche du meilleur voisin
                for (Maison m : reseauCourant.getMaisons()) {
                    Generateur ancienGenerateur = reseauCourant.getGenerateurDeMaison(m);
                    
                    for (Generateur g : reseauCourant.getGenerateurs()) {
                        if (ancienGenerateur != null && ancienGenerateur.equals(g)) continue;
                        
                        // Essai
                        reseauCourant.ajouterConnexion(m, g); 
                        double coutSimule = reseauCourant.cout();

                        if (coutSimule < meilleurCoutCycle) {
                            meilleurCoutCycle = coutSimule;
                            meilleureMaison = m;
                            meilleurGenerateur = g;
                        }
                        
                        // Annulation
                        reseauCourant.ajouterConnexion(m, ancienGenerateur);
                    }
                }
                
                // Application et Vérification
                if (meilleurCoutCycle < coutActuel) {
                    reseauCourant.ajouterConnexion(meilleureMaison, meilleurGenerateur);
                    coutActuel = meilleurCoutCycle;
                    cyclesSansAmelioration = 0;
                } else {
                    cyclesSansAmelioration++;
                }
            } // Fin du Hill Climbing
            
            // 3. VÉRIFICATION DU MEILLEUR RÉSULTAT GLOBAL
            if (coutActuel < meilleurCoutGlobal) {
                meilleurCoutGlobal = coutActuel;
                meilleurReseauGlobal = reseauCourant; 
                // Suppression de tout affichage intermédiaire
            }
        } 

        
        System.out.printf("Coût Minimum Atteint : %.3f\n", meilleurCoutGlobal);
        
        return meilleurReseauGlobal; // Retourne le meilleur réseau trouvé
    }

    
    /**
     * Crée une COPIE PROFONDE du réseau S, sans ses connexions, en vue d'une nouvelle tentative.
     */
    private static Reseau copierReseau(Reseau S) {
         Reseau nouveauReseau = new Reseau();
         nouveauReseau.setSeveritePenalisation(S.getSeveritePenalisation()); 
         
         // Copier les entités Maison et Generateur
         for (Generateur g : S.getGenerateurs()) nouveauReseau.ajouterGenerateur(g);
         for (Maison m : S.getMaisons()) nouveauReseau.ajouterMaison(m);
         
         return nouveauReseau;
    }
    
    /**
     * Connecte toutes les maisons du réseau à un générateur choisi aléatoirement.
     */
    private static void randomiserConnexions(Reseau reseau) {
        Random rand = new Random();
        List<Generateur> generateursList = List.of(reseau.getGenerateurs().toArray(new Generateur[0]));
        
        if (generateursList.isEmpty()) {
            return;
        }
        
        int nbGenerateurs = generateursList.size();
        
        // Pour chaque maison, choisir un générateur au hasard et se connecter
        for (Maison m : reseau.getMaisons()) {
            Generateur g_aleatoire = generateursList.get(rand.nextInt(nbGenerateurs));
            reseau.ajouterConnexion(m, g_aleatoire);
        }
    }
}