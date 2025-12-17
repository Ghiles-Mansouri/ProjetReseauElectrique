package application;

import java.io.IOException;
import java.util.Scanner;
import modele.Reseau;
import modele.Generateur;
import modele.Maison;
import modele.TypeConsommation;
import io.Parser;
import io.Sauvegarder;


/**
 * Classe principale gérant l'exécution du programme.
 * Elle gère l'interface en ligne de commande, les menus et le déroulement des deux parties du projet (mode manuel et optimisation).
 */
public class Programme {
	/**
	* Point d'entrée principal du programme.
	* Gère l'initialisation et les arguments.
	* Détermine si le mode Fichier (Menu 2) ou le mode Manuel (Menu 1) est utilisé.
	* @param args Arguments de la ligne de commande (0 pour Manuel).

	*/
	public void start(String[] args) {

	    Reseau reseau = new Reseau();
	    Scanner sc = new Scanner(System.in);
	    double severite = 10.0; // Valeur par défaut
	    boolean modeFichierValide = false; 

	    // CAS 1 : MODE AUTOMATIQUE (Exactement 2 arguments)
	    if (args.length == 2) {
	        String cheminFichier = args[0];
	        
	        try {
	            //On récupère la sévérité
	            severite = Double.parseDouble(args[1]);
	            
	            //On tente de charger le réseau
	            reseau = Parser.chargerReseau(cheminFichier);
	            reseau.setSeveritePenalisation(severite);

	            System.out.println("Réseau chargé avec succès depuis : " + cheminFichier);
	            System.out.println("Sévérité appliquée : " + severite);
	            modeFichierValide = true;
	            
	        } catch (NumberFormatException e) {
	            System.err.println("Erreur : La sévérité '" + args[1] + "' n'est pas un nombre valide.");
	        } catch (IllegalArgumentException e) { 
	            System.err.println("Erreur de validation du fichier : " + e.getMessage());
	        } catch (IOException e) {
	            System.err.println("Erreur d'accès au fichier : " + e.getMessage());
	        }
	    } 
	    
	    // CAS 2 : MODE MANUEL (0 argument ou erreur dans le cas précédent)
	    // Si l'utilisateur donne 1 argument ou plus de 2, on affiche un petit rappel
	    else if (args.length != 0) {
	        System.out.println("Note : Pour charger un fichier, passez 2 arguments (Fichier Sévérité).");
	    }

	    
	    if (modeFichierValide) {
	        // Accès direct aux outils d'optimisation
	        menuPartie2(sc, reseau);
	    } else {
	        // Initialisation par défaut et passage au menu d'édition
	        System.out.println("\nLancement du mode manuel (Sévérité par défaut : 10.0).");
	        reseau.setSeveritePenalisation(10.0);
	        menuPartie1(sc, reseau);
	    }

	    sc.close();
	}

   
    
    /**
     * Gère l'interface utilisateur pour le mode manuel (Menu 1).
     * Permet l'édition du réseau avant de passer au Menu 2.
     * @param sc Scanner pour la saisie utilisateur.
     * @param t Le réseau actuel.
     */
    private void menuPartie1(Scanner sc, Reseau t){

        int choix = 0;

       
        while(choix != 7){ 

            System.out.println("\n MENU 1 : ÉDITION DU RÉSEAU");
            System.out.println("1) Ajouter generateur");
            System.out.println("2) Ajouter maison");
            System.out.println("3) Ajouter connexion");
            System.out.println("4) Modifier une connexion");
            System.out.println("5) Supprimer une connexion"); 
            System.out.println("6) Valider le réseau");
            System.out.print("Choix : ");

            try{
                choix = Integer.parseInt(sc.nextLine());
            }catch(NumberFormatException e){
                System.err.println("Veuillez entrer un entier.");
                continue;
            }

            switch(choix){
            case 1: 
            	ajouterGenerateur(sc,t); 
            	break;
            case 2: 
            	ajouterMaison(sc,t); 
            	break;
            case 3: 
            	ajouterConnexion(sc,t); 
            	break;
            case 4: 
            	modifierConnexion(sc,t); 
            	break; 
            case 5 :
            	supprimerConnexion(sc,t);
            	break;
            case 6: 

                // Vérification : l'algorithme doit opérer sur un réseau complet
                if (!verifierReseauComplet(t)) {
                    System.err.println("\nLe réseau n'est pas complet. Connectez toutes les maisons avant d'optimiser.");
                    
                    // IMPORTANT : On change 'choix' pour qu'il ne soit plus égal à 7.
                    // Ainsi, la condition du 'while' restera vraie et le Menu 1 s'affichera à nouveau.
                    choix = 0; 
                    
                    // On sort du switch pour retourner au début du while
                    break; 
                }
                
                System.out.println(t.toString());
                System.out.println("Le coût du réseau est : "+t.cout()); 
                // Si on arrive ici, c'est que le réseau est complet
                System.out.println("\nPassage en mode optimisation");
                menuPartie2(sc, t);
                
                // On quitte le Menu 1 définitivement
                return;
               
            default: System.err.println("Choix invalide.");
            
        }
            }
        }

    
    /**
     * Gère l'interface utilisateur pour le mode Optimisation (Menu 2).
     * Permet d'appliquer l'algorithme, de sauvegarder ou de quitter le programme.
     * @param sc Scanner pour la saisie utilisateur.
     * @param t Le réseau actuel.
     */
    private void menuPartie2(Scanner sc, Reseau t){

        while(true){

            // Affiche le coût actuel dans le titre du menu
            System.out.println("1) Resolution automatique");
            System.out.println("2) Sauvegarder reseau"); 
            System.out.println("3) Quitter le programme");
            System.out.print("Choix : ");

            int c;
            try{ c = Integer.parseInt(sc.nextLine()); }
            catch(NumberFormatException e){
                System.err.println("Saisir un entier.");
                continue;
            }

            switch(c){

               case 1:
            	   double debut = System.currentTimeMillis();
             System.out.println("\nRESOLUTION AUTOMATIQUE ");
             // Appel à la classe AlgoOptimisation
             t = algorithme.AlgoOptimisation.optimiser(t); 
                   double fin = System.currentTimeMillis();
                   System.out.println("Le temps d'execution est : " +(fin-debut)+" ms");
               break;
             
                case 2:
                    System.out.print("Nom du fichier de sauvegarde : ");
                    String fichier = sc.nextLine();

                    // Vérification P1 avant sauvegarde
                    if (!verifierReseauComplet(t)) {
                        System.err.println("Le réseau n'est pas conforme.");
                        break;
                    }

                    try {
                        // Utilisation de la méthode de sauvegarde avec validation
                        Sauvegarder.sauvegarderReseauAvecValidation(fichier, t);
                    } catch(IllegalArgumentException e){
                        System.err.println("Erreur de nom : " + e.getMessage());
                    }catch (IOException e) {
                    	System.out.print("Erreur d'écriture : "+ e.getMessage() );
                    }
                    break;
                    
                case 3:
                    System.out.println("Fin du programme.");
                    return; //Le Scanner sera fermé dans start()
                default:
                    System.err.println("Choix incorrect.");
            }
        }
    }
    
    

    /**
     * Vérifie si le réseau contient les éléments minimaux et si toutes les maisons sont connectées.
     * Un réseau valide doit avoir au moins un générateur, une maison, et aucune maison isolée.
     * @param t Le réseau à vérifier.
     * @return true si le réseau est complet et prêt, false sinon.
     */
    private boolean verifierReseauComplet(Reseau t) {
        // 1. Vérification du contenu minimal
        if (t.getGenerateurs().isEmpty() || t.getMaisons().isEmpty()) {
            System.err.println("Erreur : Le réseau doit contenir au moins un générateur et une maison.");
            return false;
        }

        // 2. Vérification des connexions (aucune maison isolée)
        boolean toutesConnectees = true;
        for (Maison m : t.getMaisons()) {
            if (!t.estConnectee(m)) {
                System.err.println("Maison " + m.getNom() + " non connectée.");
                toutesConnectees = false;
            }
        }

        return toutesConnectees;
    }

    /**
     * Ajoute un générateur ou met à jour sa capacité en mode manuel.
     * @param sc Scanner pour la saisie.
     * @param t Le réseau.
     */
    private void ajouterGenerateur(Scanner sc, Reseau t){
        System.out.print("Entrer le nom et la capacite maximale du generateur : ");
        String[] S = sc.nextLine().split(" ");
        if(S.length!=2) {
            System.err.println("Format de saisie incorrect. Format attendu: Nom Capacité");
            return;
        }
        try{
            int cap = Integer.parseInt(S[1]);
            Generateur g = t.getGenerateurParNom(S[0]);
            if(g==null) {
                t.ajouterGenerateur(new Generateur(S[0],cap));
                System.out.println("Générateur " + S[0] + " ajouté.");
            }
            else {
                g.setCapaciteMax(cap);
                System.out.println("Générateur " + S[0] + " mis à jour.");
            }
        }catch(NumberFormatException e){ 
        	System.err.println("Capacite invalide.");
        }
    }

    /**
     * Ajoute une maison ou met à jour sa consommation en mode manuel.
     * @param sc Scanner pour la saisie.
     * @param t Le réseau.
     */
    private void ajouterMaison(Scanner sc, Reseau t){
        System.out.print("Entrer le nom et la consommation de la maison : ");
        String[] S = sc.nextLine().split(" ");
        if(S.length!=2) {
            System.err.println("Format de saisie incorrect.");
            return;
        }
        try{
            TypeConsommation c = TypeConsommation.valueOf(S[1].toUpperCase());
            Maison m = t.getMaisonParNom(S[0]);
            if(m==null) {
                t.ajouterMaison(new Maison(S[0],c));
                System.out.println("Maison " + S[0] + " ajoutée.");
            }
            else {
            	m.setConsommation(c);
            	System.out.println("La maison existe déjà, et sa consommation est mise à jour à "+ c);
            }
        }catch(IllegalArgumentException e){ 
        	System.err.println("Type de consommation invalide. Attendu : BASSE, NORMAL ou FORTE.");
        	}
    }

    /**
     * Ajoute une connexion entre une maison et un générateur (ordre libre).
     * @param sc Scanner pour la saisie.
     * @param t Le réseau.
     */
    private void ajouterConnexion(Scanner sc, Reseau t){
        System.out.print("Entrer les deux entités à connecter : ");
        String[] S = sc.nextLine().split(" ");

        if (S.length != 2) {
            System.err.println("Erreur dans la saisie des noms.");
            return;
        }

        String nom1 = S[0].trim();
        String nom2 = S[1].trim();
        
        Generateur g = t.getGenerateurParNom(nom1);
        Maison m = t.getMaisonParNom(nom2);

        // Si nom1 est Générateur et nom2 est Maison
        if (g != null && m != null) {
            //Donc l'utilisateur a commencé par le generateur ensuite la maison
        } 
        // Si nom1 est Maison et nom2 est Générateur (ordre inversé)
        else {
            g = t.getGenerateurParNom(nom2); 
            m = t.getMaisonParNom(nom1);
            
            if (g == null || m == null) {
                System.err.println("Erreur: Une des deux entités n'est pas reconnue ou les entités n'existent pas.");
                return;
            }
        }

        if (t.estConnectee(m)){
            System.err.println("Maison " + m.getNom() + " est déjà connectée au générateur : " + t.getGenerateurDeMaison(m).getNom());
            return;
        }

        t.ajouterConnexion(m,g);
        System.out.println("Connexion ajoutée : " + m.getNom() + " -> " + g.getNom());
    }
    
    /**
     * Supprime la connexion de la maison désignée (déconnecte la maison de son générateur).
     * @param sc Scanner pour la saisie.
     * @param t Le réseau.
     */
    private void supprimerConnexion(Scanner sc, Reseau t){
        System.out.print("Entrer le nom de la maison à déconnecter : ");
        String nomMaison = sc.nextLine().trim();

        Maison maison = t.getMaisonParNom(nomMaison);

        if (maison == null) {
            System.err.println("Maison introuvable : " + nomMaison);
            return;
        }

        if (!t.estConnectee(maison)) {
            System.err.println("La maison " + nomMaison + " n'est pas connectée.");
            return;
        }

        t.supprimerConnexion(maison);
        System.out.println("Connexion supprimée pour la maison : " + maison.getNom());
    }
    /**
     * Modifie le générateur auquel une maison est connectée.
     * Nécessite que la maison soit déjà connectée.
     * @param sc Scanner pour la saisie.
     * @param t Le réseau.
     */
    private void modifierConnexion(Scanner sc, Reseau t){
        System.out.print("Entrer le nom de la maison dont vous voulez modifier la connexion : ");
        String nomMaison = sc.nextLine().trim();

        Maison maison = t.getMaisonParNom(nomMaison);

        if (maison == null) {
            System.err.println("Maison introuvable : " + nomMaison);
            return;
        }

        if (!t.estConnectee(maison)) {
            System.err.println("La maison n'est pas connectée. Utilisez le menu 'Ajouter connexion' (3).");
            return;
        }
        
        // La maison est connectée, on demande le nouveau générateur.
        Generateur ancienGen = t.getGenerateurDeMaison(maison);
        System.out.println("Maison actuellement connectée à : " + ancienGen.getNom());
        
        System.out.print("Entrer le nom du NOUVEAU générateur : ");
        String nomNouveauGen = sc.nextLine().trim();
        
        Generateur nouveauGen = t.getGenerateurParNom(nomNouveauGen);
        
        if (nouveauGen == null) {
            System.err.println("Générateur introuvable : " + nomNouveauGen);
            return;
        }
        
        //Supprimer l'ancienne connexion (sécurité, bien que put la remplace)
        t.supprimerConnexion(maison); 
        
        //Ajouter la nouvelle
        t.ajouterConnexion(maison, nouveauGen);
        System.out.println("Connexion modifiée : " + maison.getNom() + " -> " + nouveauGen.getNom());
    }
}