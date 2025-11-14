package ReseauElectrique;
import java.util.Scanner;

public class Main {

    public static void creerMenu(Triplet t) {// Fonction static qui créer le menu et qui appelle le deuxième menu ensuite  
    	Scanner sc = new Scanner(System.in);
        
        int choix;

        do {
            System.out.println("1) Ajouter un générateur");
            System.out.println("2) Ajouter une maison");
            System.out.println("3) Ajouter une connexion");
            System.out.println("4) Supprimer une connexion");
            System.out.println("5) Fin");
            choix = sc.nextInt();
            sc.nextLine();// Consomme le retour à la ligne

            switch (choix) {

                case 1:// Création ou mise à jour d’un générateur
                    System.out.println("Entrer le nom et la capacité maximale du générateur : ");
                    String infos = sc.nextLine();
                    
                    // Séparation du nom et de la capacité
                    String[] parties = infos.split(" ");
                    String nom = parties[0];
                    int capacite = Integer.parseInt(parties[1]);

                    boolean existe = false;
                    Generateur trouve = null;
                    
                    // Vérifie si le générateur existe déjà
                    for (Generateur gene : t.getGenerateurs()) {
                        if (gene.getNom().equalsIgnoreCase(nom)) {
                            trouve = gene;
                            existe = true;
                            break;
                        }
                    }
                    
                    // Création d’un nouveau générateur s'il n'existe pas déjà
                    if (!existe) {
                        Generateur g = new Generateur(nom, capacite);
                        t.ajouterGenerateur(g);
                        System.out.println("Générateur " + nom + " ajouté avec " + capacite + " kW.");
                    } else {
                    	// Sinon mise à jour de la capacité
                        trouve.setCapaciteMax(capacite);
                        System.out.println("Le générateur " + nom + " existe déjà, mise à jour de sa capacité à " + trouve.getCapaciteMax() + " kW.");
                    }
                    break;

                case 2:// Création ou mise à jour d'une maison
                    System.out.println("Entrer le nom et la consommation de la maison (BASSE/NORMAL/FORTE) : ");
                    String infosM = sc.nextLine();
                    
                    // Séparation du nom et de la consommation
                    String[] partiesM = infosM.split(" ");
                    String nomM = partiesM[0];
                    // Conversion du texte en valeur de l’énumération
                    TypeConsommation consoM = TypeConsommation.valueOf(partiesM[1].toUpperCase());

                    boolean existeM = false;
                    Maison trouveM = null;
                    
                    // Vérifie si la maison existe déjà
                    for (Maison m : t.getMaisons()) {
                        if (m.getNom().equalsIgnoreCase(nomM)) {
                            trouveM = m;
                            existeM = true;
                            break;
                        }
                    }
                    
                    // Création d’une nouvelle maison si elle n'existe pas déjà
                    if (!existeM) {
                        Maison m = new Maison(nomM, consoM);
                        t.ajouterMaison(m);
                        System.out.println("Maison " + nomM + " ajoutée avec une consommation "+consoM);
                    } else {
                    	//Sinon mise à jour de la consommation
                        trouveM.setConsommation(consoM);
                        System.out.println("Consommation de la maison " + nomM + " mise à jour à " + trouveM.getConsommation());
                    }
                    break;

                case 3:// Création d'une connexion (maison-générateur)
                    System.out.println("Entrer le nom du générateur et de la maison (ordre libre) : ");
                    String infoC = sc.nextLine();

                    String[] partiesC = infoC.split(" ");
                    String g1, m1;

                    if (partiesC[0].toUpperCase().startsWith("M")) {// Si la chaîne commence par 'M', cela signifie que la maison a été saisie en premier
                        g1 = partiesC[1];
                        m1 = partiesC[0];
                    } else {//Sinon le générateur en premier
                        g1 = partiesC[0];
                        m1 = partiesC[1];
                    }

                    Generateur Gtrouver = null;
                    Maison Mtrouver = null;

                    // Recherche du générateur
                    for (Generateur G : t.getGenerateurs()) {
                        if (G.getNom().equalsIgnoreCase(g1)) {
                            Gtrouver = G;
                            break;
                        }
                    }
                    
                    // Recherche de la maison
                    for (Maison M : t.getMaisons()) {
                        if (M.getNom().equalsIgnoreCase(m1)) {
                            Mtrouver = M;
                            break;
                        }
                    }
 
                    // Vérification de l’existence des deux
                    if (Gtrouver == null) {
                        System.err.println("Erreur : le générateur " + g1 + " n'existe pas !");
                        break;
                    }
                    if (Mtrouver == null) {
                        System.err.println("Erreur : la maison " + m1 + " n'existe pas !");
                        break;
                    }

               
                    // Création de la connexion
                    Connexion C = new Connexion(Mtrouver, Gtrouver);
                    Gtrouver.ajouterConnexion(C);
                    t.ajouterConnexion(C);
                    Mtrouver.addConnexion(C);

                    System.out.println("Connexion créée avec succès !");
                    break;
                    
                    
                case 4:// Suppression d'une connexion
                	System.out.println("Entrer le nom du générateur et de la maison (ordre libre) : ");
                    String infoConnexion = sc.nextLine();

                    String[] partiesConnexion = infoConnexion.split(" ");
                    String g2, m2;

                    if (partiesConnexion[0].toUpperCase().startsWith("M")) {// Si la chaîne commence par 'M', cela signifie que la maison a été saisie en premier
                        g2 = partiesConnexion[1];
                        m2 = partiesConnexion[0];
                    } else {//Sinon le générateur en premier
                        g2 = partiesConnexion[0];
                        m2 = partiesConnexion[1];
                    }

                    Generateur generateurTrouver = null;
                    Maison maisonTrouver = null;

                    // Recherche du générateur
                    for (Generateur G : t.getGenerateurs()) {
                        if (G.getNom().equalsIgnoreCase(g2)) {
                            generateurTrouver = G;
                            break;
                        }
                    }

                    // Recherche de la maison
                    for (Maison M : t.getMaisons()) {
                        if (M.getNom().equalsIgnoreCase(m2)) {
                            maisonTrouver = M;
                            break;
                        }
                    }
                    
                 // Affiche un message d'erreur si le générateur ou la maison n'existe pas 
                    if (generateurTrouver == null) {
                        System.err.println("Erreur : le générateur " + g2 + " n'existe pas !");
                        break;
                    }
                    if (maisonTrouver == null) {
                        System.err.println("Erreur : la maison " + m2 + " n'existe pas !");
                        break;
                    }
                    
                    // Recherche de la connexion à supprimer
                    Connexion aSupprimer = null;
                    for (Connexion c : t.getConnexions()) {
                        if (c.getMaison().equals(maisonTrouver) && c.getGenerateur().equals(generateurTrouver)) {
                            aSupprimer = c;
                            break;
                        }
                    }

                    // Suppression si trouvée
                    if (aSupprimer != null) {
                        t.getConnexions().remove(aSupprimer);      
                        generateurTrouver.getConnexions().remove(aSupprimer); 
                        maisonTrouver.getConnexions().remove(aSupprimer);
                        System.out.println("Connexion supprimée avec succès !");
                    } else {//Sinon message d'erreur
                        System.err.println("Connexion introuvable !");
                    }
                    break;
                	 

                case 5:// Vérification avant d’aller au menu 2
                	
                	boolean erreur = false;// Booléen qui détecte s'il y a des erreurs
                	 
                	 // Vérifie que chaque maison a exactement une connexion
                     	for (Maison m : t.getMaisons()) {
                     		if (m.getConnexions().isEmpty()) {
                     			System.err.println("La maison "+m.getNom()+" ne contient aucune connexion \n");
                     			erreur = true;//erreur : La maison ne contient aucune connexion
                     		}
                     		
                     		if(m.getConnexions().size() > 1) {
                   			 System.err.println("La maison "+m.getNom()+" contient plus d'une connexion");
                   			 erreur = true;//erreur : La maison continent plusieurs connexions
                     	}
                     }
                     	
                    	if (erreur) {
                    		System.err.println("Veuillez corriger les erreurs");
                    		sc.nextLine();//Laisser le message s'afficher correctement
                    		choix =1;// Forcer le retour au menu principal
                    	}else {
                            menu2(sc,t);// Sinon, passage au deuxième menu
                            choix = 5;
                     }
                    break;

                default://Choix invalide
                    System.out.println("Choix invalide.");
            }

        } while (choix != 5);
       
        
        }
    
    public static void menu2 (Scanner sc, Triplet t) {//Deuxième menu
    	int choix;
    	do {
    	System.out.println("\n Menu 2 : \n");
    	System.out.println("1) Calculer le coût du réseau électrique actuel");
        System.out.println("2) Modifier une connexion");
        System.out.println("3) Afficher le réseau");
        System.out.println("4) Fin");
        
        choix = sc.nextInt();
        
        switch (choix) {
        case 1 : // Calcul des statistiques du réseau
        System.out.println("Le coût du réseau est : "+String.format("%.2f", t.cout()));
        System.out.println("La somme des écarts de chaque générateur est : "+String.format("%.2f", t.dispersion()));
        System.out.println("La pénalisation des surchages "+String.format("%.2f", t.surcharge())+"\n");
        break;
        
        case 2 : // Modification d'une connexion existante
        	
        	sc.nextLine();// Consomme le retour à la ligne
        	
        	System.out.println("Veuillez saisir la connexion que vous souhaitez modifier : ");
        	String lesInfoDeConnexion = sc.nextLine();//Récupération des informations de la connexion à modifier
        	System.out.println("Veuillez saisir la nouvelle connexion : ");
        	String lesNvllInfo = sc.nextLine();//Récupération des informations de la nouvelle connexion
        	
        	// On les stocke dans des tableaux
        	String [] partiesInfo = lesInfoDeConnexion.split(" ");
        	String [] partiesNvllInfo = lesNvllInfo.split(" ");
        	
        	String g, m;

            if (partiesInfo[0].toUpperCase().startsWith("M")) {// Si la chaîne commence par 'M', cela signifie que la maison a été saisie en premier
                g = partiesInfo[1];
                m = partiesInfo[0];
            } else {//Sinon, générateur en premier
                g = partiesInfo[0];
                m = partiesInfo[1];
            }
            
            Generateur generateurTrouver = null;
            Maison maisonTrouver = null;
            
            // Recherche du générateur d'origine
            for (Generateur G : t.getGenerateurs()) {
                if (G.getNom().equalsIgnoreCase(g)) {
                    generateurTrouver = G;
                    break;
                }
            }

         // Recherche de la maison d'origine
            for (Maison M : t.getMaisons()) {
                if (M.getNom().equalsIgnoreCase(m)) {
                    maisonTrouver = M;
                    break;
                }
            }
            
         // Message d'erreur si l'un des deux n'existe pas
            if (generateurTrouver == null) {
                System.err.println("Erreur : le générateur " + g + " n'existe pas !");
                break;
            }
            
            if (maisonTrouver == null) {
                System.err.println("Erreur : la maison " + m + " n'existe pas !");
                break;
            }
            

            
            if (partiesNvllInfo[0].toUpperCase().startsWith("M")) {// Si la chaîne commence par 'M', cela signifie que la maison a été saisie en premier
                g = partiesNvllInfo[1];
                m = partiesNvllInfo[0];
            } else {//Sinon, générateur en premier
                g = partiesNvllInfo[0];
                m = partiesNvllInfo[1];
            }
            
            Generateur nvGene = null;
            Maison nvMais = null;
            
            // Recherche du nouveau générateur
            for (Generateur G : t.getGenerateurs()) {
                if (G.getNom().equalsIgnoreCase(g)) {
                    nvGene = G;
                    break;
                }
            }

            // Recherche de la nouvelle maison
            for (Maison M : t.getMaisons()) {
                if (M.getNom().equalsIgnoreCase(m)) {
                    nvMais = M;
                    break;
                }
            }
            
         // Si l'utilisateur a saisi exactement la même connexion
            if (nvMais.getNom().equalsIgnoreCase(maisonTrouver.getNom()) && nvGene.getNom().equalsIgnoreCase(generateurTrouver.getNom())) {
            	    System.err.println("Les connexions entrées sont les mêmes");
            	    break;
            	}
            
            boolean existe = false;
            Connexion aModifier = null;

         // Recherche de l'ancienne connexion à modifier
            for (Connexion c : t.getConnexions()) {
                if (c.getMaison().equals(maisonTrouver) &&
                    c.getGenerateur().equals(generateurTrouver)) {
                    aModifier = c;
                    existe = true;
                    break;
                }
            }

            if (existe) {
               
            	// Suppression de l'ancienne connexion
                t.getConnexions().remove(aModifier);
                generateurTrouver.getConnexions().remove(aModifier);
                maisonTrouver.getConnexions().remove(aModifier);

             // Ajout de la nouvelle connexion
                Connexion nouvelle = new Connexion(nvMais, nvGene);
                t.ajouterConnexion(nouvelle);
                nvGene.ajouterConnexion(nouvelle);
                nvMais.addConnexion(nouvelle);

                System.out.println("Connexion modifiée avec succès !");
            } else {//Sinon message d'erreur
                System.err.println("La connexion entrée n'existe pas !");
            }
	
	        	
	            break;
            
        case 3 : // Affichage du réseau complet
        System.out.println(t);// La méthode toString() est appelée automatiquement
        break;
        
        case 4 ://Quitter le programme
        System.out.println("Arrêt du programme");
        break;
        
        default ://Choix invalide
        System.out.println("Choix invalide");
        }
    }while (choix != 4);
    	
}


    public static void main(String[] args) {//Le main
    	Triplet t = new Triplet();//Création du réseau 
        creerMenu(t);// Appel de la méthode statique qui gère tout, avec le réseau en paramètre
    }
}
