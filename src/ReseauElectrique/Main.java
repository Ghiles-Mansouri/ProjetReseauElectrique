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
            System.out.println("4) Fin");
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
                        System.out.println("Erreur : le générateur " + g1 + " n'existe pas !");
                        break;
                    }
                    if (Mtrouver == null) {
                        System.out.println("Erreur : la maison " + m1 + " n'existe pas !");
                        break;
                    }

                    if (Mtrouver.getConnexion() != null) {
                        System.out.println("La maison ne peut avoir qu’une seule connexion !");
                        break;
                    }
                    
                    Connexion C = new Connexion(Mtrouver, Gtrouver);
                    Gtrouver.ajouterConnexion(C);
                    t.ajouterConnexion(C);
                    Mtrouver.setConnexion(C);

                    System.out.println("Connexion créée avec succès !");
                    break;

                case 4:
                	 if (t.getMaisons() != null) {
                     	for (Maison m : t.getMaisons()) {
                     		if (m.getConnexion() == null) {
                     			System.err.println("Attention ! ");
                     			System.out.println("La maison "+m.getNom()+" ne contient aucune connexion \n");
                     		}
                     	}
                     }
          
                    menu2(sc,t);
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 4);
       
        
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
        System.out.println("Le cout du réseau est : "+t.cout());
        System.out.println("La somme des écarts de chaque générateur est : "+t.dispersion());
        System.out.println("La pénalisation des surchages "+t.surcharge()+"\n");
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
