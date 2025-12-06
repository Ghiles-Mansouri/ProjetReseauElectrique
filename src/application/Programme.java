package application;

import java.io.IOException;
import java.util.Scanner;
import modele.Reseau;
import modele.Generateur;
import modele.Maison;
import modele.TypeConsommation;
import io.Serialization;
import io.Sauvegarder;


public class Programme {

	// Dans application/Programme.java (méthode start)

	public void start(String[] args) {

	    Reseau reseau = new Reseau();
	    Scanner sc = new Scanner(System.in);
	    String cheminFichier = null;
	    double severite = 10.0; // Valeur par défaut (pour le mode manuel)
	    boolean modeFichierValide = false; // Indicateur de succès du mode fichier

	    // --- 1. GESTION DES ARGUMENTS ---

	    if (args.length == 2) {
	        // Cas 1: Deux arguments (Mode Fichier)
	        cheminFichier = args[0];
	        try {
	            severite = Double.parseDouble(args[1]);
	            
	            // Tenter de charger le réseau (toutes les validations sont dans Serialization)
	            reseau = Serialization.chargerReseau(cheminFichier);
	            reseau.setSeveritePenalisation(severite);

	            System.out.println("Réseau chargé et valide depuis " + cheminFichier + ". Sévérité : " + severite + ".");
	            modeFichierValide = true; // Succès du chargement
	            
	        } catch (NumberFormatException e) {
	            System.err.println("ERREUR D'USAGE: La sévérité de pénalisation doit être un nombre valide.");
	        } catch (IllegalArgumentException e) { 
	            System.err.println("ERREUR de validation du fichier : " + e.getMessage());
	        } catch (IOException e) {
	            System.err.println("ERREUR d'accès au fichier : " + e.getMessage());
	        } catch (Exception e) {
	            System.err.println("Une erreur inattendue est survenue lors du chargement: " + e.getMessage());
	        }
	    } 
	    
	    // Cas 2: Un nombre d'arguments incorrect (0, 1, 3, etc.)
	    else if (args.length == 1) {
	        // Cas spécifique que vous voulez traiter : Fichier sans sévérité.
	        // C'est une ERREUR D'USAGE.
	        System.err.println("ERREUR D'USAGE: Vous avez fourni le fichier ('" + args[0] + "') mais la sévérité de pénalisation est manquante.");
	        System.err.println("Le Mode Fichier requiert deux arguments. Bascule en Mode Manuel.");
	    } else if (args.length > 2) {
	        System.err.println("ERREUR D'USAGE: Trop d'arguments. Le Mode Fichier requiert deux arguments. Bascule en Mode Manuel.");
	    }


	    // --- 2. EXÉCUTION DU PROGRAMME ---

	    if (modeFichierValide) {
	        // Le mode fichier a réussi
	        menuPartie2(sc, reseau);
	    } else {
	        // Mode manuel (si 0 argument ou si le chargement en mode fichier a échoué)
	        System.out.println("\nPassage en mode manuel (Partie 1). Sévérité par défaut: " + severite + ".");
	        menuPartie1(sc, reseau);
	    }

	    sc.close();
	}

    /* =============== PARTIE 1 =============== */
    private void menuPartie1(Scanner sc, Reseau t){

        int choix = 0;

        while(choix != 7){ // NOTE : Sortie au choix 7

            System.out.println("\n====== MENU PARTIE 1 (Mode Manuel) ======");
            System.out.println("1) Ajouter generateur");
            System.out.println("2) Ajouter maison");
            System.out.println("3) Ajouter connexion");
            System.out.println("4) Supprimer connexion");
            System.out.println("5) Afficher reseau et cout actuel"); 
            System.out.println("6) Sauvegarder la solution actuelle"); 
            System.out.println("7) Quitter"); 
            System.out.print("Choix : ");

            try{
                choix = Integer.parseInt(sc.nextLine());
            }catch(IllegalArgumentException e){
                System.err.println("Veuillez entrer un entier.");
                continue;
            }

            switch(choix){
            case 1: ajouterGenerateur(sc,t); break;
            case 2: ajouterMaison(sc,t); break;
            case 3: ajouterConnexion(sc,t); break;
            case 4: supprimerConnexion(sc,t); break;
            
            case 5: // Afficher le réseau (Ancien case 5)
                System.out.println(t); 
                break;
                
            case 6: // Sauvegarde: la vérification se fait automatiquement ici
                System.out.println("\n--- VÉRIFICATION AVANT SAUVEGARDE ---");
                
                if (!verifierReseauComplet(t)) {
                	sc.nextLine();
                    // Affichage du message d'erreur si la contrainte n'est pas respectée
                    System.err.println("ERREUR : SAUVEGARDE ANNULÉE. Le réseau n'est pas complet. Veuillez connecter toutes les maisons.");
                    break;
                }

                // Si la validation passe, on procède à la sauvegarde.
                System.out.println("Le réseau est complet et valide.");
                System.out.print("Nom du fichier de sauvegarde : ");
                String fichier = sc.nextLine();
                
                try {
                    Sauvegarder.verifierNom(fichier, t);
                } catch(IllegalArgumentException e){
                    System.err.println("Erreur de nom : " + e.getMessage());
                } catch (IOException e) {
                    System.err.println("Erreur d'écriture : " + e.getMessage());
                }
                break;
                
            case 7: // Quitter
                System.out.println("Fin du programme");
                return;
                
            default: System.err.println("Choix invalide.");
            
        }
            }
        }

    /* =============== PARTIE 2 (ENONCE PART 2) =============== */
    private void menuPartie2(Scanner sc, Reseau t){

        while(true){

            System.out.println("\n====== MENU PARTIE 2 ======");
            System.out.println("1) Resolution automatique");
            System.out.println("2) Sauvegarder reseau");
            System.out.println("3) Quitter");
            System.out.print("Choix : ");

            int c;
            try{ c = Integer.parseInt(sc.nextLine()); }
            catch(IllegalArgumentException e){
                System.err.println("Saisir un entier.");
                continue;
            }

            switch(c){
                case 1:
                    System.out.println("\n Resolution automatique (a implementer)");
                    System.out.println("Cout actuel : "+t.cout());
                    break;
                case 2:
                    System.out.print("Nom du fichier de sauvegarde : ");
                    String fichier = sc.nextLine();

                    try {
                        Sauvegarder.verifierNom(fichier, t);
                    } catch(IllegalArgumentException e){
                        System.err.println("Erreur : " + e.getMessage());
                    }catch (IOException e) {
                    	System.out.print("Erreur : "+ e.getMessage() );
                    }
                    break;
                case 3:
                    System.out.println("Fin du programme.");
                    return; // on sort : Scanner ferme dans start()
                default:
                    System.err.println("Choix incorrect.");
            }
        }
    }

    /* =============== FONCTIONS UTILES =============== */

    private boolean verifierReseauComplet(Reseau t){
        boolean ok = true;
        for(Maison m:t.getMaisons()){
            if(!t.estConnectee(m)){
                System.err.println("Maison "+m.getNom()+" non connectee.");
                ok = false;
            }
        }
        return ok;
    }

    private void ajouterGenerateur(Scanner sc, Reseau t){
        System.out.print("Entrer le nom et la capacite maximale du generateur : ");
        String[] S = sc.nextLine().split(" ");
        if(S.length!=2) return;
        try{
            int cap = Integer.parseInt(S[1]);
            Generateur g = t.getGenerateurParNom(S[0]);
            if(g==null) t.ajouterGenerateur(new Generateur(S[0],cap));
            else g.setCapaciteMax(cap);
        }catch(IllegalArgumentException e){ System.err.println("Capacite invalide"); }
    }

    private void ajouterMaison(Scanner sc, Reseau t){
        System.out.print("Entrer le nom et la consommation de la maison : ");
        String[] S = sc.nextLine().split(" ");
        if(S.length!=2) return;
        try{
            TypeConsommation c = TypeConsommation.valueOf(S[1].toUpperCase());
            Maison m = t.getMaisonParNom(S[0]);
            if(m==null) t.ajouterMaison(new Maison(S[0],c));
            else {
            	m.setConsommation(c);
            	System.out.println("La maison existe déjà, et sa consommation est mit à jour à "+ c);
            }
        }catch(Exception e){ System.err.println("Consommation invalide"); }
    }

    private void ajouterConnexion(Scanner sc, Reseau t){
        System.out.print("Entrer le connexion (ordre libre) ");
        String[] S = sc.nextLine().split(" ");

        if (S.length != 2) {
            System.err.println("Format attendu : genX maisonY");
            return;
        }

        // On identifie automatiquement qui est le générateur et qui est la maison
        String gen = S[0].toLowerCase().contains("g")    ? S[0] : S[1];
        String mai = S[0].toLowerCase().contains("m") ? S[0] : S[1];

        Generateur g = t.getGenerateurParNom(gen);
        Maison m = t.getMaisonParNom(mai);

        if (g == null){
            System.err.println("Generateur introuvable : " + gen);
            return;
        }
        if (m == null){
            System.err.println("Maison introuvable : " + mai);
            return;
        }
        if (t.estConnectee(m)){
            System.err.println("Maison déjà connectée à un générateur.");
            return;
        }

        t.ajouterConnexion(m,g);
        System.out.println("Connexion ajoutée.");
    }



    private void supprimerConnexion(Scanner sc, Reseau t){
        System.out.print("Entrer la connexion à supprimer (ordre libre) : ");
        String[] S=sc.nextLine().split(" ");
        String m=S[0].startsWith("M")?S[0]:S[1];
        Maison ma=t.getMaisonParNom(m);
        if(ma!=null) t.supprimerConnexion(ma);
    }
}
