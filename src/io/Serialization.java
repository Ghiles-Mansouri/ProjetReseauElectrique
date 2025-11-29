package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import modele.Generateur;
import modele.Maison;
import modele.Triplet;
import modele.TypeConsommation;

import java.io.EOFException;

/**
 * Classe chargeant un reseau electrique depuis un fichier texte
 */
public class Serialization {

	/**
     * Charge un reseau electrique a partir d'un fichier texte.
     * @param cheminFichier chemin vers le fichier
     * @return Triplet complet
     * @throws IOException si probleme de lecture
     * @throws EOFException si le fichier se termine brutalement
     * @throws IllegalArgumentException si une ligne ne respecte pas le format
     */
    public static Triplet chargerReseau(String cheminFichier)
            throws IOException, EOFException, IllegalArgumentException {

        Triplet reseau = new Triplet();

        try (BufferedReader lecteur = new BufferedReader(new FileReader(cheminFichier))) {

            String ligne;
            int ligneNumero = 0;

            while ((ligne = lecteur.readLine()) != null) {
                ligneNumero++;

                // On nettoie juste les espaces inutiles
                ligne = nettoyer(ligne);

                if (ligne.startsWith("generateur(")) {
                    traiterGenerateur(ligne, reseau, ligneNumero);
                } else if (ligne.startsWith("maison(")) {
                    traiterMaison(ligne, reseau, ligneNumero);
                } else if (ligne.startsWith("connexion(")) {
                    traiterConnexion(ligne, reseau, ligneNumero);
                } else {
                    throw new IllegalArgumentException(
                        "Format inconnu ligne " + ligneNumero + " : " + ligne
                    );
                }
            }

        } catch (EOFException eof) {
            System.err.println("Fin de fichier inattendue, fichier incomplet");
            throw eof;

        } catch (IOException io) {
            System.err.println("Erreur de lecture du fichier : " + io.getMessage());
            throw io;
        }

        return reseau;
    }

    
    private static void traiterGenerateur(String ligne, Triplet r, int num)
            throws IllegalArgumentException {

        try {
            String contenu = extraireContenu(ligne, "generateur(");
            String[] t = contenu.split(",");

            if (t.length != 2)
                throw new IllegalArgumentException("Format incorrect pour generateur");

            String nom = nettoyer(t[0]);
            int capacite = Integer.parseInt(nettoyer(t[1]));

            Generateur g = r.getGenerateurParNom(nom);
            if (g != null) g.setCapaciteMax(capacite);
            else r.ajouterGenerateur(new Generateur(nom, capacite));

        } catch (Exception e) {
            throw new IllegalArgumentException("Erreur ligne " + num + " generateur : " + e.getMessage());
        }
    }

    
    private static void traiterMaison(String ligne, Triplet r, int num)
            throws IllegalArgumentException {

        try {
            String contenu = extraireContenu(ligne, "maison(");
            String[] t = contenu.split(",");

            if (t.length != 2)
                throw new IllegalArgumentException("Format incorrect pour maison");

            String nom = nettoyer(t[0]);
            TypeConsommation conso = TypeConsommation.valueOf(nettoyer(t[1]).toUpperCase());

            Maison m = r.getMaisonParNom(nom);
            if (m != null) m.setConsommation(conso);
            else r.ajouterMaison(new Maison(nom, conso));

        } catch (Exception e) {
            throw new IllegalArgumentException("Erreur ligne " + num + " maison : " + e.getMessage());
        }
    }

   
    private static void traiterConnexion(String ligne, Triplet r, int num)
            throws IllegalArgumentException, EOFException {

        try {
            String contenu = extraireContenu(ligne, "connexion(");
            String[] t = contenu.split(",");

            if (t.length != 2)
                throw new IllegalArgumentException("Format incorrect pour connexion");

            String nomGen = nettoyer(t[0]);
            String nomMaison = nettoyer(t[1]);

            Generateur g = r.getGenerateurParNom(nomGen);
            Maison m = r.getMaisonParNom(nomMaison);

            if (g == null) throw new IllegalArgumentException("Generateur introuvable : " + nomGen);
            if (m == null) throw new IllegalArgumentException("Maison introuvable : " + nomMaison);

            if (r.estConnectee(m)) r.supprimerConnexion(m);
            r.ajouterConnexion(m, g);

        } catch (Exception e) {
            throw new IllegalArgumentException("Erreur ligne " + num + " connexion : " + e.getMessage());
        }
    }

   
    private static String extraireContenu(String ligne, String tag) throws EOFException {
        ligne = ligne.trim();

        if(ligne.endsWith(")."))
            ligne = ligne.substring(0, ligne.length()-2); // supprime ".)"
        else if(ligne.endsWith(")"))
            ligne = ligne.substring(0, ligne.length()-1);
        else
            throw new EOFException("Erreur de syntaxe : parenthese manquante");

        return ligne.substring(tag.length()).trim();
    }


    private static String nettoyer(String v){
        return v.trim(); // juste trim
    }

}
