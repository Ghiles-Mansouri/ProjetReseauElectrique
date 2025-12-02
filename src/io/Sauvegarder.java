package io;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import modele.Generateur;
import modele.Maison;
import modele.Triplet;

/**
 * Classe permettant de sauvegarder un réseau électrique dans un fichier texte
 * en respectant le format spécifié.
 */
public class Sauvegarder {

    /**
     * Sauvegarde un réseau électrique dans un fichier texte.
     *
     * @param cheminFichier le chemin du fichier de sortie
     * @param reseau le réseau à sauvegarder
     * @throws IOException si une erreur d'écriture survient
     */
    public static void sauvegarderReseau(String cheminFichier, Triplet reseau) throws IOException {
    	if (cheminFichier == null) {
    	
    	}
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(cheminFichier))) {

            // 1. Écriture des générateurs (OBLIGATOIREMENT en premier)
            ArrayList<Generateur> generateurs = reseau.getGenerateurs();
            for (Generateur g : generateurs) {
                String ligne = String.format("generateur(%s,%d).", g.getNom(), g.getCapaciteMax());
                writer.write(ligne);
                writer.newLine();
            }

            // 2. Écriture des maisons (OBLIGATOIREMENT après les générateurs)
            ArrayList<Maison> maisons = reseau.getMaisons();
            for (Maison m : maisons) {
                String ligne = String.format("maison(%s,%s).",
                    m.getNom(),
                    m.getConsommation().name()); // Utilise le nom de l'enum (BASSE, NORMAL, FORTE)
                writer.write(ligne);
                writer.newLine();
            }

            // 3. Écriture des connexions (OBLIGATOIREMENT en dernier)
            // On utilise l'ordre "connexion(generateur,maison)" pour être cohérent avec l'exemple
            for (Maison m : maisons) {
                Generateur g = reseau.getGenerateurDeMaison(m);
                if (g != null) {
                    String ligne = String.format("connexion(%s,%s).", g.getNom(), m.getNom());
                    writer.write(ligne);
                    writer.newLine();
                }
            }

            writer.flush();
            System.out.println("Réseau sauvegardé avec succès dans : " + cheminFichier);

        } 
    }

    /**
     * Méthode alternative avec validation du contenu.
     * Vérifie que les noms sont bien alphanumériques avant la sauvegarde.
     *
     * @param cheminFichier le chemin du fichier de sortie
     * @param reseau le réseau à sauvegarder
     * @param validerNoms si true, vérifie que les noms sont alphanumériques
     * @throws IOException si une erreur d'écriture survient
     * @throws IllegalArgumentException si un nom n'est pas alphanumérique
     */
    public static void verifierNom(String cheminFichier, Triplet reseau)
            throws IOException, IllegalArgumentException {

       
            // Validation des noms des générateurs
            for (Generateur g : reseau.getGenerateurs()) {
                if (!estAlphanumerique(g.getNom())) {
                    throw new IllegalArgumentException(
                        "Nom de générateur non alphanumérique : " + g.getNom()
                    );
                }
            }

            // Validation des noms des maisons
            for (Maison m : reseau.getMaisons()) {
                if (!estAlphanumerique(m.getNom())) {
                    throw new IllegalArgumentException(
                        "Nom de maison non alphanumérique : " + m.getNom()
                    );
                }
            }
            sauvegarderReseau(cheminFichier, reseau);
        }

        
    

    /**
     * Vérifie si une chaîne est alphanumérique (lettres et chiffres uniquement).
     *
     * @param str la chaîne à vérifier
     * @return true si la chaîne est alphanumérique, false sinon
     */
    private static boolean estAlphanumerique(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]+$");
    }


}