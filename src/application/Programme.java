package application;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import modele.Reseau;
import modele.Generateur;
import modele.Maison;
import modele.TypeConsommation;
import io.Parser;
import io.Sauvegarder;
import exception.*;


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
	            System.out.println("Sévérité appliquée : " + severite+"\n");
	            modeFichierValide = true;
	            
	        } catch (NumberFormatException e) {
	            System.err.println("Erreur : La sévérité '" + args[1] + "' n'est pas un nombre valide.");
	        } catch (IllegalArgumentException e) { 
	            System.err.println("Erreur de validation du fichier : " + e.getMessage());
	        }catch (FileNotFoundException e) {
	        	System.err.println(e.getMessage());
	        }catch (IOException e) {
	            System.err.println("Erreur d'accès au fichier : " + e.getMessage());
	        }
	    } 
	    
	    // CAS 2 : MODE MANUEL (0 argument ou erreur dans le cas précédent)
	    else if (args.length == 0) {
	    	 System.out.println("Lancement du mode manuel (Sévérité par défaut : 10.0).");
		     reseau.setSeveritePenalisation(10.0);
		     menuPartie1(sc, reseau);
	    }
	 // Si l'utilisateur donne 1 argument ou plus de 2, on affiche une erreur
	    else {
	    	System.err.println("Note : Pour charger un fichier, passez 2 arguments (Fichier + Sévérité).");
	    }
	 
	    
	    if (modeFichierValide) {
	        // Accès direct aux outils d'optimisation
	        menuPartie2(sc, reseau);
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
            	try {
            	ajouterGenerateur(sc,t);
            	}catch(IllegalArgumentException e) {
            		System.err.println(e.getMessage());
            	}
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
                    System.err.println("Le réseau n'est pas complet.");
                    
                    // IMPORTANT : On change 'choix' pour qu'il ne soit plus égal à 7.
                    // Ainsi, la condition du 'while' restera vraie et le Menu 1 s'affichera à nouveau.
                    choix = 0; 
                    
                    // On sort du switch pour retourner au début du while
                    break; 
                }
                
                System.out.println(t.toString());
                System.out.printf("Le coût du réseau est : %.3f\n\n",t.cout()); 
                // Si on arrive ici, c'est que le réseau est complet
                System.out.println("\nPassage en mode optimisation \n");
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

        	System.out.println("  MENU 2 : OPTIMISATION");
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
                   System.out.println("\nRÉSOLUTION AUTOMATIQUE \n");
            	   double debut = System.currentTimeMillis();
                   // Appel à la classe AlgoOptimisation
                   t = algorithme.AlgoOptimisation.optimiser(t); 
                   double fin = System.currentTimeMillis();
                   System.out.println("Le temps d'execution est : " +(fin-debut)+" ms\n");
               break;
             
                case 2:
                    System.out.print("Nom du fichier de sauvegarde : ");
                    String fichier = sc.nextLine();

                    // Vérification avant sauvegarde
                    if (!verifierReseauComplet(t)) {
                        System.err.println("Le réseau n'est pas conforme.");
                        break;
                    }

                    try {
                        // Utilisation de la méthode de sauvegarde avec validation
                        Sauvegarder.sauvegarderReseauAvecValidation(fichier, t);
                    } catch(IllegalArgumentException e){
                        System.err.println("Erreur de nom : " + e.getMessage()+"\n");
                    }catch (FileNotFoundException e) {
                    	System.err.println(e.getMessage());
                    }catch (IOException e) {
                    	System.out.print("Erreur d'écriture : "+ e.getMessage()+"\n" );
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
       
        try {
        	if (S.length != 2) {
                throw new IllegalArgumentException("Erreur : Format de saisie incorrect. Deux noms requis.");
            }
            String nom = S[0].trim();

            // On vérifie le nom avant toute autre opération
            if (!nom.matches("^[a-zA-Z0-9]+$")) {
                throw new AlphanumeriqueException("Erreur : Le nom '" + nom + "' doit être purement alphanumérique (lettres et chiffres uniquement).");
            }
        	 int cap = Integer.parseInt(S[1]);
             if(cap < 0) {
             	throw new CapaciteInvalideException("La capacité ne peut pas être négative");
             }
            Generateur g = t.getGenerateurParNom(nom);
            if(g==null) {
                t.ajouterGenerateur(new Generateur(nom,cap));
                System.out.println("Générateur " + nom + " ajouté.");
            }
            else {
                g.setCapaciteMax(cap);
                System.out.println("Générateur " + nom + " mis à jour.");
            }
        }catch(AlphanumeriqueException e) {
        	System.err.println(e.getMessage());
        }catch(CapaciteInvalideException e){ 
        	System.err.println(e.getMessage());
        }catch(NumberFormatException e) {
        	System.err.println("Erreur : la capacité doit être un entier.");//on ne peut pas faire (e.getMessage()), on doit personnalisé le message pour eviter l'affichage tecnique (For input string ...)
        }catch(IllegalArgumentException e) {
        	System.err.println(e.getMessage());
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
        
        try {
        	if (S.length != 2) {
                throw new IllegalArgumentException("Erreur : Format de saisie incorrect. Deux noms requis.");
            }
        	
            String nom = S[0].trim();

            // On vérifie le nom avant toute autre opération
            if (!nom.matches("^[a-zA-Z0-9]+$")) {
                throw new AlphanumeriqueException("Erreur : Le nom '" + nom + "' doit être purement alphanumérique (lettres et chiffres uniquement).");
            }
            TypeConsommation c;
            try {
                c = TypeConsommation.valueOf(S[1].toUpperCase());
            } catch (IllegalArgumentException e) {
            	// Si l'utilisateur tape n'importe quoi, on lance notre exception qui remplace l'IllegalArgumentException lancée par valueOf()
                throw new ConsommationInvalideException("Erreur : Type de consommation '" + S[1] + "' inconnu. (Attendu : BASSE, NORMAL, FORTE)");
            }
            Maison m = t.getMaisonParNom(nom);
            if(m==null) {
                t.ajouterMaison(new Maison(S[0],c));
                System.out.println("Maison " + nom + " ajoutée.");
            }
            else {
            	m.setConsommation(c);
            	System.out.println("La maison existe déjà, et sa consommation est mise à jour à "+ c);
            }
        }catch(AlphanumeriqueException e){ 
        	System.err.println(e.getMessage());
        }catch (ConsommationInvalideException e) {
        	System.err.println(e.getMessage());
        }catch(IllegalArgumentException e) {
        	System.err.println(e.getMessage());
        }
    }

    /**
     * Ajoute une connexion entre une maison et un générateur (ordre libre).
     * @param sc Scanner pour la saisie.
     * @param t Le réseau.
     */
    private void ajouterConnexion(Scanner sc, Reseau t){
        System.out.print("Entrer les deux entités à connecter : ");
        String input = sc.nextLine();
        String[] S = input.split(" ");

        try {
            if (S.length != 2) {
                throw new IllegalArgumentException("Erreur : Format de saisie incorrect. Deux noms requis.");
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
                    throw new IllegalArgumentException("Erreur : Une des deux entités n'est pas reconnue ou n'existe pas.");
                }
            }

            if (t.estConnectee(m)){
                throw new IllegalArgumentException("Erreur : La maison " + m.getNom() + " est déjà connectée au générateur : " + t.getGenerateurDeMaison(m).getNom());
            }

            t.ajouterConnexion(m,g);
            System.out.println("Connexion ajoutée : " + m.getNom() + " -> " + g.getNom());

        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
    
    /**
     * Supprime la connexion de la maison désignée (déconnecte la maison de son générateur).
     * @param sc Scanner pour la saisie.
     * @param t Le réseau.
     */
    private void supprimerConnexion(Scanner sc, Reseau t){
        System.out.print("Entrer le nom de la maison à déconnecter : ");
        String nomMaison = sc.nextLine().trim();

        try {
            Maison maison = t.getMaisonParNom(nomMaison);

            if (maison == null) {
                throw new IllegalArgumentException("Erreur : Maison introuvable : " + nomMaison);
            }

            if (!t.estConnectee(maison)) {
                throw new IllegalArgumentException("Erreur : La maison " + nomMaison + " n'est pas connectée.");
            }
            

            t.supprimerConnexion(maison);
            System.out.println("Connexion supprimée pour la maison : " + maison.getNom());

        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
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

        try {
            Maison maison = t.getMaisonParNom(nomMaison);

            if (maison == null) {
                throw new IllegalArgumentException("Erreur : Maison introuvable : " + nomMaison);
            }

            if (!t.estConnectee(maison)) {
                throw new IllegalArgumentException("Erreur : La maison n'est pas connectée. Utilisez le menu 'Ajouter connexion' (3).");
            }
            
            // La maison est connectée, on demande le nouveau générateur.
            Generateur ancienGen = t.getGenerateurDeMaison(maison);
            System.out.println("Maison actuellement connectée à : " + ancienGen.getNom());
            
            System.out.print("Entrer le nom du nouveau générateur : ");
            String nomNouveauGen = sc.nextLine().trim();
            
            Generateur nouveauGen = t.getGenerateurParNom(nomNouveauGen);
            
            if (nouveauGen == null) {
                throw new IllegalArgumentException("Erreur : Générateur introuvable : " + nomNouveauGen);
            }
            
            //Supprimer l'ancienne connexion 
            t.supprimerConnexion(maison); 
            
            //Ajouter la nouvelle
            t.ajouterConnexion(maison, nouveauGen);
            System.out.println("Connexion modifiée : " + maison.getNom() + " -> " + nouveauGen.getNom());

        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}