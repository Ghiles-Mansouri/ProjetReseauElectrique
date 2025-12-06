package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import modele.Generateur;
import modele.Maison;
import modele.Reseau;
import modele.TypeConsommation;

/**
 * Classe chargeant un reseau electrique depuis un fichier texte,
 * en effectuant toutes les validations requises par la Partie 2 (ordre, syntaxe et intégrité).
 */
public class Serialization {

    // Constantes pour vérifier l'ordre d'apparition des éléments
    private static final int PHASE_GENERATEUR = 0;
    private static final int PHASE_MAISON = 1;
    private static final int PHASE_CONNEXION = 2;

    /**
     * Charge et valide un reseau electrique à partir d'un fichier texte.
     * @param cheminFichier chemin vers le fichier
     * @return Reseau complet et valide
     * @throws IOException si un problème de lecture survient
     * @throws IllegalArgumentException si une ligne ne respecte pas le format, l'ordre ou les contraintes d'intégrité.
     */
    public static Reseau chargerReseau(String cheminFichier)
            throws IOException, IllegalArgumentException {

        Reseau reseau = new Reseau();
        int phaseLecture = PHASE_GENERATEUR; // Début par la phase Générateur

        try (BufferedReader lecteur = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            int ligneNumero = 0;

            while ((ligne = lecteur.readLine()) != null) {
                ligneNumero++;
                String lignePropre = ligne.trim();

                if (lignePropre.isEmpty()) continue; // Ignorer les lignes vides
                
                // --- 1. VÉRIFICATION DU POINT FINAL
                if (!lignePropre.endsWith(".")) {
                    throw new IllegalArgumentException(
                        "Ligne " + ligneNumero + ": Manque le point final '.' : " + lignePropre
                    );
                }
                
                // Enlever le point final pour faciliter l'analyse du contenu
                lignePropre = lignePropre.substring(0, lignePropre.length() - 1); 

                // --- 2. VÉRIFICATION DU MOT-CLÉ ET DE L'ORDRE

                if (lignePropre.startsWith("generateur(")) {
                    if (phaseLecture > PHASE_GENERATEUR) {
                        throw new IllegalArgumentException(
                            "Ligne " + ligneNumero + ": Générateur après une Maison ou Connexion. Ordre non respecté."
                        );
                    }
                    phaseLecture = PHASE_GENERATEUR; // Maintient la phase Générateur
                    traiterGenerateur(lignePropre, reseau, ligneNumero);

                } else if (lignePropre.startsWith("maison(")) {
                    if (phaseLecture == PHASE_CONNEXION) {
                        throw new IllegalArgumentException(
                            "Ligne " + ligneNumero + ": Maison après une Connexion. Ordre non respecté."
                        );
                    }
                    phaseLecture = PHASE_MAISON; // Passe à la phase Maison
                    traiterMaison(lignePropre, reseau, ligneNumero);

                } else if (lignePropre.startsWith("connexion(")) {
                    // Les connexions doivent être après les générateurs ET les maisons
                    if (phaseLecture < PHASE_MAISON) { 
                         throw new IllegalArgumentException(
                            "Ligne " + ligneNumero + ": Connexion avant la fin de la définition des Maisons. Ordre non respecté."
                        );
                    }
                    phaseLecture = PHASE_CONNEXION; // Passe à la phase Connexion
                    traiterConnexion(lignePropre, reseau, ligneNumero);
                    
                } else {
                    throw new IllegalArgumentException(
                        "Ligne " + ligneNumero + ": Élément non reconnu (attendu : generateur, maison ou connexion)."
                    );
                }
            }

        } // Le bloc try-with-resources gère la fermeture du BufferedReader

        // --- 3. VÉRIFICATION FINALE DES CONTRAINTES DE LA PARTIE 1
        if (!verifierContraintesPartie1(reseau)) {
            // Lève une erreur si des maisons n'ont pas été connectées
            throw new IllegalArgumentException(
                "Contrainte Partie 1 non respectée : Toutes les maisons n'ont pas été connectées à un unique générateur."
            );
        }

        return reseau;
    }

    // ================== LOGIQUE DE PARSING (Minimalement modifiée) ==================

    // Ces méthodes sont similaires aux vôtres, mais elles ne gèrent plus le point final
    
    private static void traiterGenerateur(String ligneSansPoint, Reseau r, int num) throws IllegalArgumentException {
        try {
            String contenu = extraireContenu(ligneSansPoint, "generateur(");
            String[] t = contenu.split(",");
            if (t.length != 2) throw new IllegalArgumentException("Format attendu : (nom,capacité)");

            String nom = nettoyer(t[0]);
            int capacite = Integer.parseInt(nettoyer(t[1]));

            if (r.getGenerateurParNom(nom) != null) 
                 throw new IllegalArgumentException("Le générateur " + nom + " est défini plusieurs fois.");
            
            r.ajouterGenerateur(new Generateur(nom, capacite));

        } catch (NumberFormatException e) {
             throw new IllegalArgumentException("Ligne " + num + ": Capacité invalide ou non numérique.");
        } catch (IllegalArgumentException e) {
             throw new IllegalArgumentException("Ligne " + num + ": " + e.getMessage());
        }
    }

    private static void traiterMaison(String ligneSansPoint, Reseau r, int num) throws IllegalArgumentException {
        try {
            String contenu = extraireContenu(ligneSansPoint, "maison(");
            String[] t = contenu.split(",");
            if (t.length != 2) throw new IllegalArgumentException("Format attendu : (nom,type)");

            String nom = nettoyer(t[0]);
            TypeConsommation conso = TypeConsommation.valueOf(nettoyer(t[1]).toUpperCase());

            if (r.getMaisonParNom(nom) != null) 
                 throw new IllegalArgumentException("La maison " + nom + " est définie plusieurs fois.");
            
            r.ajouterMaison(new Maison(nom, conso));

        } catch (IllegalArgumentException e) {
             throw new IllegalArgumentException("Ligne " + num + ": Type de consommation ou format invalide. Message: " + e.getMessage());
        }
    }

    private static void traiterConnexion(String ligneSansPoint, Reseau r, int num) throws IllegalArgumentException {
        try {
            String contenu = extraireContenu(ligneSansPoint, "connexion(");
            String[] t = contenu.split(",");
            if (t.length != 2) throw new IllegalArgumentException("Format attendu : (entité1,entité2)");

            String nom1 = nettoyer(t[0]);
            String nom2 = nettoyer(t[1]);

            // Tenter d'identifier les entités (le format accepte Maison,Generateur ou Generateur,Maison)
            Generateur g = r.getGenerateurParNom(nom1) != null ? r.getGenerateurParNom(nom1) : r.getGenerateurParNom(nom2);
            Maison m = r.getMaisonParNom(nom1) != null ? r.getMaisonParNom(nom1) : r.getMaisonParNom(nom2);
            
            // Vérification que les deux entités sont trouvées et de types différents
            if (g == null || m == null || g.getNom().equalsIgnoreCase(m.getNom())) {
                throw new IllegalArgumentException("Connexion invalide : les entités (" + nom1 + ", " + nom2 + ") doivent être un générateur et une maison définis.");
            }

            // Vérification de la contrainte "unique générateur"
            if (r.estConnectee(m)) {
                 // Le sujet dit "une maison doit être connectée à un unique générateur", ce qui implique
                 // que l'affectation doit être unique. Si le fichier contient une maison connectée deux fois,
                 // c'est une erreur dans le fichier de définition initial.
                 throw new IllegalArgumentException("La maison " + m.getNom() + " est connectée plusieurs fois dans les instructions de connexion.");
            }

            r.ajouterConnexion(m, g);

        } catch (Exception e) {
            throw new IllegalArgumentException("Erreur ligne " + num + " connexion : " + e.getMessage());
        }
    }
    
    // ================== MÉTHODES UTILITAIRES (MODIFIÉES) ==================

    /** Extrait le contenu entre parenthèses d'une clause */
    private static String extraireContenu(String ligneSansPoint, String tag) throws IllegalArgumentException {
        ligneSansPoint = ligneSansPoint.trim();

        if (ligneSansPoint.endsWith(")"))
            // Supprime la parenthèse fermante
            ligneSansPoint = ligneSansPoint.substring(0, ligneSansPoint.length() - 1);
        else
            throw new IllegalArgumentException("Erreur de syntaxe : parenthèse fermante ')' manquante.");

        // Supprime le tag (ex: "generateur(")
        return ligneSansPoint.substring(tag.length()).trim();
    }

    /** Vérifie que toutes les maisons sont bien connectées après la lecture complète */
    private static boolean verifierContraintesPartie1(Reseau reseau) {
        // Parcourir toutes les maisons et vérifier la connexion
        for (Maison m : reseau.getMaisons()) {
            if (!reseau.estConnectee(m)) {
                System.err.println("Maison non connectée détectée : " + m.getNom());
                return false;
            }
        }
        return true;
    }
    
    private static String nettoyer(String v){
        return v.trim(); // juste trim
    }
}