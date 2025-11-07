package ReseauElectrique;
import java.util.Scanner;

public class Main {

	
    public static void creerMenu(Triplet t) {
    	Scanner sc = new Scanner(System.in);
        
        int choix;

        do {
            System.out.println("1) Ajouter un générateur");
            System.out.println("2) Ajouter une maison");
            System.out.println("3) Ajouter une connexion");
            System.out.println("4) Supprimer une connexion");
            System.out.println("5) Fin");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("Entrer le nom et la capacité maximale du générateur : ");
                    String infos = sc.nextLine();

                    String[] parties = infos.split(" ");
                    String nom = parties[0];
                    int capacite = Integer.parseInt(parties[1]);

                    boolean existe = false;
                    Generateur trouve = null;

                    for (Generateur gene : t.getGenerateurs()) {
                        if (gene.getNom().equalsIgnoreCase(nom)) {
                            trouve = gene;
                            existe = true;
                            break;
                        }
                    }

                    if (!existe) {
                        Generateur g = new Generateur(nom, capacite);
                        t.ajouterGenerateur(g);
                        System.out.println("Générateur " + nom + " ajouté avec " + capacite + " kW.");
                    } else {
                        trouve.setCapaciteMax(capacite);
                        System.out.println("Le générateur " + nom + " existe déjà, mise à jour de sa capacité à " + trouve.getCapaciteMax() + " kW.");
                    }
                    break;

                case 2:
                    System.out.println("Entrer le nom et la consommation de la maison (BASSE/NORMAL/HAUTE) : ");
                    String infosM = sc.nextLine();

                    String[] partiesM = infosM.split(" ");
                    String nomM = partiesM[0];
                    TypeConsommation consoM = TypeConsommation.valueOf(partiesM[1].toUpperCase());

                    boolean existeM = false;
                    Maison trouveM = null;

                    for (Maison m : t.getMaisons()) {
                        if (m.getNom().equalsIgnoreCase(nomM)) {
                            trouveM = m;
                            existeM = true;
                            break;
                        }
                    }

                    if (!existeM) {
                        Maison m = new Maison(nomM, consoM);
                        t.ajouterMaison(m);
                        System.out.println("Maison " + nomM + " ajoutée avec consommation " + consoM);
                    } else {
                        trouveM.setConsommation(consoM);
                        System.out.println("Consommation de la maison " + nomM + " mise à jour à " + trouveM.getConsommation());
                    }
                    break;

                case 3:
                    System.out.println("Entrer le nom du générateur et de la maison (ordre libre) : ");
                    String infoC = sc.nextLine();

                    String[] partiesC = infoC.split(" ");
                    String g1, m1;

                    if (partiesC[0].toUpperCase().startsWith("M")) {
                        g1 = partiesC[1];
                        m1 = partiesC[0];
                    } else {
                        g1 = partiesC[0];
                        m1 = partiesC[1];
                    }

                    Generateur Gtrouver = null;
                    Maison Mtrouver = null;

                    for (Generateur G : t.getGenerateurs()) {
                        if (G.getNom().equalsIgnoreCase(g1)) {
                            Gtrouver = G;
                            break;
                        }
                    }

                    for (Maison M : t.getMaisons()) {
                        if (M.getNom().equalsIgnoreCase(m1)) {
                            Mtrouver = M;
                            break;
                        }
                    }

                    if (Gtrouver == null) {
                        System.err.println("Erreur : le générateur " + g1 + " n'existe pas !");
                        break;
                    }
                    if (Mtrouver == null) {
                        System.err.println("Erreur : la maison " + m1 + " n'existe pas !");
                        break;
                    }

               
                    
                    Connexion C = new Connexion(Mtrouver, Gtrouver);
                    Gtrouver.ajouterConnexion(C);
                    t.ajouterConnexion(C);
                    Mtrouver.addConnexion(C);

                    System.out.println("Connexion créée avec succès !");
                    break;
                    
                    
                case 4:
                	System.out.println("Entrer le nom du générateur et de la maison (ordre libre) : ");
                    String infoConnexion = sc.nextLine();

                    String[] partiesConnexion = infoConnexion.split(" ");
                    String g2, m2;

                    if (partiesConnexion[0].toUpperCase().startsWith("M")) {
                        g2 = partiesConnexion[1];
                        m2 = partiesConnexion[0];
                    } else {
                        g2 = partiesConnexion[0];
                        m2 = partiesConnexion[1];
                    }

                    Generateur generateurTrouver = null;
                    Maison maisonTrouver = null;

                    for (Generateur G : t.getGenerateurs()) {
                        if (G.getNom().equalsIgnoreCase(g2)) {
                            generateurTrouver = G;
                            break;
                        }
                    }

                    for (Maison M : t.getMaisons()) {
                        if (M.getNom().equalsIgnoreCase(m2)) {
                            maisonTrouver = M;
                            break;
                        }
                    }

                    if (generateurTrouver == null) {
                        System.err.println("Erreur : le générateur " + g2 + " n'existe pas !");
                        break;
                    }
                    if (maisonTrouver == null) {
                        System.err.println("Erreur : la maison " + m2 + " n'existe pas !");
                        break;
                    }
                    Connexion aSupprimer = null;
                    for (Connexion c : t.getConnexions()) {
                        if (c.getMaison().equals(maisonTrouver) && c.getGenerateur().equals(generateurTrouver)) {
                            aSupprimer = c;
                            break;
                        }
                    }

                    if (aSupprimer != null) {
                        t.getConnexions().remove(aSupprimer);      
                        generateurTrouver.getConnexions().remove(aSupprimer); 
                        maisonTrouver.getConnexions().remove(aSupprimer);
                        System.out.println("Connexion supprimée avec succès !");
                    } else {
                        System.err.println("Connexion introuvable !");
                    }
                    break;
                	 

                case 5:
                	
                	boolean erreur = false;
                	
                     	for (Maison m : t.getMaisons()) {
                     		if (m.getConnexions().isEmpty()) {
                     			System.err.println("Attention ! ");
                     			System.err.println("La maison "+m.getNom()+" ne contient aucune connexion \n");
                     			erreur = true;
                     		}
                     		
                     		if(m.getConnexions().size() > 1) {
                   			 System.err.println("La maison "+m.getNom()+" contient plus d'une connexion");
                   			 erreur = true;
                     	}
                     }
                     	
                    	if (erreur) {
                    		System.err.println("Veuillez corriger les erreurs");
                    		choix =1;
                    	}else {
                            menu2(sc,t);
                            choix = 5;
                     }
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 5);
       
        
        }
    
    public static void menu2 (Scanner sc, Triplet t) {
    	int choix;
    	do {
    	System.out.println("Menu 2 : \n");
    	System.out.println("1) Calculer le coût du réseau électrique actuel");
        System.out.println("2) Modifier une connexion");
        System.out.println("3) Afficher le réseau");
        System.out.println("4) Fin");
        
        choix = sc.nextInt();
        
        switch (choix) {
        case 1 : 
        System.out.println("Le cout du réseau est : "+String.format("%.2f", t.cout()));
        System.out.println("La somme des écarts de chaque générateur est : "+String.format("%.2f", t.dispersion()));
        System.out.println("La pénalisation des surchages "+String.format("%.2f", t.surcharge())+"\n");
        break;
        
        case 2 : 
        	
        	sc.nextLine();
        	
        	System.out.println("Veuillez saisir la connexion que vous souhaitez modifier : ");
        	String lesInfoDeConnexion = sc.nextLine();
        	System.out.println("Veuillez saisir la nouvelle connexion : ");
        	String lesNvllInfo = sc.nextLine();
        	String [] partiesInfo = lesInfoDeConnexion.split(" ");
        	String [] partiesNvllInfo = lesNvllInfo.split(" ");
        	
        	String g, m;

            if (partiesInfo[0].toUpperCase().startsWith("M")) {
                g = partiesInfo[1];
                m = partiesInfo[0];
            } else {
                g = partiesInfo[0];
                m = partiesInfo[1];
            }
            
            Generateur generateurTrouver = null;
            Maison maisonTrouver = null;
            
            for (Generateur G : t.getGenerateurs()) {
                if (G.getNom().equalsIgnoreCase(g)) {
                    generateurTrouver = G;
                    break;
                }
            }

            for (Maison M : t.getMaisons()) {
                if (M.getNom().equalsIgnoreCase(m)) {
                    maisonTrouver = M;
                    break;
                }
            }
            if (generateurTrouver == null) {
                System.err.println("Erreur : le générateur " + g + " n'existe pas !");
                break;
            }
            if (maisonTrouver == null) {
                System.err.println("Erreur : la maison " + m + " n'existe pas !");
                break;
            }
            

            if (partiesNvllInfo[0].toUpperCase().startsWith("M")) {
                g = partiesNvllInfo[1];
                m = partiesNvllInfo[0];
            } else {
                g = partiesNvllInfo[0];
                m = partiesNvllInfo[1];
            }
            
            Generateur nvGene = null;
            Maison nvMais = null;
            
            for (Generateur G : t.getGenerateurs()) {
                if (G.getNom().equalsIgnoreCase(g)) {
                    nvGene = G;
                    break;
                }
            }

            for (Maison M : t.getMaisons()) {
                if (M.getNom().equalsIgnoreCase(m)) {
                    nvMais = M;
                    break;
                }
            }
            
            boolean existe = false;
            Connexion aModifier = null;

            for (Connexion c : t.getConnexions()) {
                if (c.getMaison().equals(maisonTrouver) &&
                    c.getGenerateur().equals(generateurTrouver)) {
                    aModifier = c;
                    existe = true;
                    break;
                }
            }

            if (existe) {
               
                t.getConnexions().remove(aModifier);
                generateurTrouver.getConnexions().remove(aModifier);
                maisonTrouver.getConnexions().remove(aModifier);

                
                Connexion nouvelle = new Connexion(maisonTrouver, nvGene);
                t.ajouterConnexion(nouvelle);
                nvGene.ajouterConnexion(nouvelle);
                maisonTrouver.addConnexion(nouvelle);

                System.out.println("Connexion modifiée avec succès !");
            } else {
                System.err.println("La connexion entrée n'existe pas !");
            }
	
	        	
	            break;
            
        case 3 : 
        System.out.println(t);
        break;
        
        case 4 :
        System.out.println("Arrêt du programme");
        break;
        
        default :
        System.out.println("Choix invalide");
        }
    }while (choix != 4);
    	
}


    public static void main(String[] args) {
    	Triplet t = new Triplet();
        creerMenu(t);
    }
}
