package io;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import modele.Generateur;
import modele.Maison;
import modele.Reseau;
import exception.AlphanumeriqueException;

/**
 * Classe utilitaire permettant de sauvegarder un réseau électrique dans un fichier texte
 * en respectant le format spécifié (generateur, maison, connexion).
 */
public class Sauvegarder {
	
	 // Les exceptions du type RuntimeException ne demandent pas forcément un "throws" dans la signature (on peut s'en dispenser)

    /**
     * Tente de sauvegarder le réseau dans un fichier après avoir validé que les noms des entités sont bien alphanumériques.
     * @param cheminFichier le chemin du fichier de sortie
     * @param reseau le réseau à sauvegarder
     * @throws IOException si une erreur d'écriture survient (accès, disque, etc.)
     */
    public static void sauvegarderReseauAvecValidation(String cheminFichier, Reseau reseau) throws IOException {

        // 1. Validation des noms des entités
        for (Generateur g : reseau.getGenerateurs()) {
            if (!estAlphanumerique(g.getNom())) {
                throw new AlphanumeriqueException("Nom de générateur non alphanumérique : " + g.getNom());
            }
        }

        for (Maison m : reseau.getMaisons()) {
            if (!estAlphanumerique(m.getNom())) {
                throw new AlphanumeriqueException("Nom de maison non alphanumérique : " + m.getNom());
            }
        }
        
        // 2. Si la validation réussit, on procède à l'écriture (appel à la méthode interne)
        sauvegarderReseau(cheminFichier, reseau);
    }
    
    /**
     * Méthode interne (privée) qui effectue l'écriture effective du réseau dans le fichier.
     * @param cheminFichier le chemin du fichier de sortie
     * @param reseau (le réseau à sauvegarder)
     * @throws IOException si une erreur d'écriture survient
     */
    private static void sauvegarderReseau(String cheminFichier, Reseau reseau) throws FileNotFoundException, IOException {
        
    	//On distingue l'abscence de fichier(FileNoteFoudException) et une erreur de lecture (IOException), même si FNFE hérite de IOE
        // Utilisation du try-with-resources pour fermer automatiquement le writer
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(cheminFichier))) {

            // 1. Écriture des générateurs (OBLIGATOIREMENT en premier)
            ArrayList<Generateur> generateurs = reseau.getGenerateurs();
            for (Generateur g : generateurs) {
                String ligne = String.format("generateur(%s,%d).", g.getNom(), g.getCapaciteMax());
                writer.write(ligne);
                writer.newLine();
            }

            // 2. Écriture des maisons
            ArrayList<Maison> maisons = reseau.getMaisons();
            for (Maison m : maisons) {
                // Utilise le nom de l'enum (BASSE, NORMAL, FORTE)
                String ligne = String.format("maison(%s,%s).",
                    m.getNom(),
                    m.getConsommation().name()); 
                writer.write(ligne);
                writer.newLine();
            }

            // 3. Écriture des connexions (OBLIGATOIREMENT en dernier)
            for (Maison m : maisons) {
                Generateur g = reseau.getGenerateurDeMaison(m);
                if (g != null) {
                    // Format: connexion(generateur,maison)
                    String ligne = String.format("connexion(%s,%s).", g.getNom(), m.getNom());
                    writer.write(ligne);
                    writer.newLine();
                }
            }

            writer.flush();
            System.out.println("Réseau sauvegardé avec succès dans : " + cheminFichier+"\n");

        } // Le writer est automatiquement fermé ici
    catch(FileNotFoundException e) {
    	throw new FileNotFoundException ("Erreur : Impossible de créer le fichier '" + cheminFichier + "'. Vérifiez que le dossier parent existe.\n");
    }
    }
    

    /**
     * Vérifie si une chaîne est alphanumérique (lettres et chiffres uniquement).
     * @param str la chaîne à vérifier
     * @return true si la chaîne est alphanumérique, false sinon
     */
    private static boolean estAlphanumerique(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        // Utilisation d'une expression régulière pour vérifier [a-zA-Z0-9]
        return str.matches("^[a-zA-Z0-9]+$");
    }
}