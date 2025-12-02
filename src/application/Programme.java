package application;

import java.io.IOException;
import java.util.Scanner;
import modele.Triplet;
import modele.Generateur;
import modele.Maison;
import modele.TypeConsommation;
import io.Serialization;
import io.Sauvegarder;

public class Programme {

  
    public void start(String[] args) {

        Triplet reseau = new Triplet();
        Scanner sc = new Scanner(System.in);

        // Mode fichier
        if(args.length == 1){
            try{
                reseau = Serialization.chargerReseau(args[0]);
                menuPartie2(sc, reseau);
                sc.close(); // correct, fin du programme apres menu 2
                return;
            }catch(Exception e){
                System.err.println("Echec lecture fichier. Passage en mode manuel.");
            }
        }

        // Mode manuel si pas de fichier
        menuPartie1(sc, reseau);
        sc.close(); // PLUS AUCUN WARNING
    }

    /* =============== PARTIE 1 =============== */
    private void menuPartie1(Scanner sc, Triplet t){

        int choix = 0;

        while(choix != 6){

            System.out.println("\n====== MENU PARTIE 1 ======");
            System.out.println("1) Ajouter generateur");
            System.out.println("2) Ajouter maison");
            System.out.println("3) Ajouter connexion");
            System.out.println("4) Supprimer connexion");
            System.out.println("5) Afficher reseau");
            System.out.println("6) Valider et passer Partie 2");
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
                case 5: System.out.println(t); break;
                case 6:
                    if(verifierReseauComplet(t)) menuPartie2(sc,t);
                    else choix = 1;
                    break;
                default: System.err.println("Choix invalide.");
            }
        }
    }

    /* =============== PARTIE 2 (ENONCE PART 2) =============== */
    private void menuPartie2(Scanner sc, Triplet t){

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

    private boolean verifierReseauComplet(Triplet t){
        boolean ok = true;
        for(Maison m:t.getMaisons()){
            if(!t.estConnectee(m)){
                System.err.println("Maison "+m.getNom()+" non connectee.");
                ok = false;
            }
        }
        return ok;
    }

    private void ajouterGenerateur(Scanner sc, Triplet t){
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

    private void ajouterMaison(Scanner sc, Triplet t){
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

    private void ajouterConnexion(Scanner sc, Triplet t){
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



    private void supprimerConnexion(Scanner sc, Triplet t){
        System.out.print("Supprimer (G1 M1) : ");
        String[] S=sc.nextLine().split(" ");
        String m=S[0].startsWith("M")?S[0]:S[1];
        Maison ma=t.getMaisonParNom(m);
        if(ma!=null) t.supprimerConnexion(ma);
    }
}
