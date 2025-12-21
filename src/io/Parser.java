package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;

import modele.Generateur;
import modele.Maison;
import modele.Reseau;
import modele.TypeConsommation;
import exception.*;

/**
 * Classe chargeant un reseau depuis un fichier texte.
 * Elle effectue toutes les validations requises (ordre, syntaxe et contraintes d'intégrité).
 */
public class Parser {
	
	 // Les exceptions du type RuntimeException ne demandent pas forcément un "throws" dans la signature (on peut s'en dispenser)

    // Constantes pour vérifier l'ordre d'apparition des éléments (Generateur, Maison, Connexion)
    private static final int PHASE_GENERATEUR = 0;
    private static final int PHASE_MAISON = 1;
    private static final int PHASE_CONNEXION = 2;

    /**
     * Charge et valide un réseau à partir d'un fichier texte.
     * @param cheminFichier (chemin vers le fichier)
     * @return Reseau complet et valide
     * @throws FileNotFoundException et IOException si un problème de lecture survient (e.g., fichier non trouvé, problème d'accès)
     */ 
    public static Reseau chargerReseau(String cheminFichier) throws  FileNotFoundException ,  IOException{
    	//On distingue l'abscence de fichier(FileNoteFoudException) et une erreur de lecture (IOException), même si FNFE hérite de IOE
    	
        Reseau reseau = new Reseau();
        int phaseLecture = PHASE_GENERATEUR; // Début par la phase Générateur

        // try-with-resources pour la fermeture automatique du BufferedReader
        try (BufferedReader lecteur = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            int ligneNumero = 0;

            while ((ligne = lecteur.readLine()) != null) {
                ligneNumero++;
                String lignePropre = ligne.trim();

                if (lignePropre.isEmpty()) {
                	continue; // Ignorer les lignes vides
                }
                
                try {
                    // 1. VÉRIFICATION DU POINT FINAL
                    if (!lignePropre.endsWith(".")) {
                        throw new IllegalArgumentException("Manque le point final '.'.");
                    }
                    
                    // Enlever le point final pour faciliter l'analyse du contenu
                    lignePropre = lignePropre.substring(0, lignePropre.length() - 1); 

                    // 2. VÉRIFICATION DU MOT-CLÉ ET DE L'ORDRE
                    if (lignePropre.startsWith("generateur(")) {
                        if (phaseLecture > PHASE_GENERATEUR) {
                            throw new IllegalArgumentException("Générateur après une Maison ou Connexion. Ordre non respecté.");
                        }
                        phaseLecture = PHASE_GENERATEUR; // Maintient la phase Générateur
                        traiterGenerateur(lignePropre, reseau); 

                    } else if (lignePropre.startsWith("maison(")) {
                        if (phaseLecture == PHASE_CONNEXION) {
                            throw new IllegalArgumentException("Maison après une Connexion. Ordre non respecté.");
                        }
                        phaseLecture = PHASE_MAISON; // Passe à la phase Maison
                        traiterMaison(lignePropre, reseau); 

                    } else if (lignePropre.startsWith("connexion(")) {
                        // Les connexions doivent être après les générateurs et les maisons (phase 1 ou 2)
                        if (phaseLecture < PHASE_MAISON) {  
                               throw new IllegalArgumentException("Connexion avant la fin de la définition des Maisons. Ordre non respecté.");
                        }
                        phaseLecture = PHASE_CONNEXION; // Passe à la phase Connexion
                        traiterConnexion(lignePropre, reseau); 
                        
                    } else {
                        throw new IllegalArgumentException("Élément non reconnu (attendu : generateur, maison ou connexion).");
                    }
                } catch (RuntimeException e) { 
                    // Catch unique : capture toutes les exceptions non vérifiées (IAE, NFE, etc.)
                    // et ajoute l'information de la ligne.
                    String message = e.getMessage() != null ? e.getMessage() : "Erreur de format inconnue.";
                    throw new IllegalArgumentException("Ligne " + ligneNumero + ": " + message, e);
                }
            }
        } catch (FileNotFoundException e) {
        	// On attrape l'erreur d'ouverture pour personnaliser le message
            // Mais on la "re-lance" pour respecter la signature 'throws'
            throw new FileNotFoundException("Erreur : Le fichier est introuvable au chemin spécifié : " + cheminFichier);
        }// Fin try-with-resources

        // VÉRIFICATION FINALE DES CONTRAINTES DE LA PARTIE 1
        if (!verifierContraintesPartie1(reseau)) {
            throw new IllegalArgumentException("Le réseau n'est pas complet.");
        }

        return reseau;
    }

    
    /**
     * Traite la ligne generateur(nom,capacite).
     * @param ligneSansPoint Ligne à traiter sans le point final.
     * @param r Réseau à modifier.
     */
    private static void traiterGenerateur(String ligneSansPoint, Reseau r) {
        // La gestion des erreurs (try-catch) est propagée à chargerReseau
    	
        String contenu = extraireContenu(ligneSansPoint, "generateur(");
        String[] t = contenu.split(",");
        if (t.length != 2) {
            throw new IllegalArgumentException("Format attendu : (nom,capacité)");
        }

        String nom = nettoyer(t[0]);
        if (!nom.matches("^[a-zA-Z0-9]+$")) {
        	throw new AlphanumeriqueException("Nom invalide : " + nom);
        }
        
        int capacite;
        
        try {
            capacite = Integer.parseInt(nettoyer(t[1])); 
        } catch (NumberFormatException e) {
            // On relance une NumberFormatException mais avec notre message clair, pour éviter le "Ligne X : For input string", levé par chargerReseau  
            throw new NumberFormatException("La capacité du générateur '" + nom + "' doit être un nombre entier.");
        }
            if (capacite <= 0) {
                throw new CapaciteInvalideException("La capacité du générateur '" + nom + "' ne peut pas être négative, ou égale à 0.");
            }
        

        if (r.getGenerateurParNom(nom) != null) {
            throw new IllegalArgumentException("Le générateur " + nom + " est défini plusieurs fois.");
        }
        r.ajouterGenerateur(new Generateur(nom, capacite));
    }

    /**
     * Traite la ligne maison(nom,type).
     * @param ligneSansPoint Ligne à traiter sans le point final.
     * @param r Réseau à modifier.
     */
    private static void traiterMaison(String ligneSansPoint, Reseau r) {
        // La gestion des erreurs (try-catch) est propagée à chargerReseau
        
        String contenu = extraireContenu(ligneSansPoint, "maison(");
        String[] t = contenu.split(",");
        if (t.length != 2) {
        	throw new IllegalArgumentException("Format attendu : (nom,type)");
        }

        String nom = nettoyer(t[0]);
        if (!nom.matches("^[a-zA-Z0-9]+$")) {
        	throw new AlphanumeriqueException("Nom invalide : " + nom);
        }
        
        // On nettoie et convertit en majuscules pour correspondre à l'Enum
        String typeSaisie = nettoyer(t[1]).toUpperCase();
        
        TypeConsommation conso;
        try {
            // valueOf lève une IllegalArgumentException si le type n'existe pas
            conso = TypeConsommation.valueOf(typeSaisie);
        } catch (IllegalArgumentException e) {
        	// On transforme l'erreur système en notre exception personnalisée
            throw new ConsommationInvalideException("Erreur dans le fichier : Type de consommation '" + typeSaisie + "' inconnu (Attendu : BASSE, NORMAL, FORTE).");
        }

        if (r.getMaisonParNom(nom) != null) 
            throw new IllegalArgumentException("La maison " + nom + " est définie plusieurs fois.");
        
        r.ajouterMaison(new Maison(nom, conso));
    }

    /**
     * Traite la ligne connexion(entité1,entité2).
     * @param ligneSansPoint Ligne à traiter sans le point final.
     * @param r Réseau à modifier.
     */
    private static void traiterConnexion(String ligneSansPoint, Reseau r) {
        // La gestion des erreurs (try-catch) est propagée à chargerReseau

        String contenu = extraireContenu(ligneSansPoint, "connexion(");
        String[] t = contenu.split(",");
        if (t.length != 2) {
        	throw new IllegalArgumentException("Format attendu : (entité1,entité2)");
        }

        String nom1 = nettoyer(t[0]);
        String nom2 = nettoyer(t[1]);

        // Tenter d'identifier les entités (un doit être Generateur, l'autre Maison)
        Generateur g = r.getGenerateurParNom(nom1) != null ? r.getGenerateurParNom(nom1) : r.getGenerateurParNom(nom2);
        Maison m = r.getMaisonParNom(nom1) != null ? r.getMaisonParNom(nom1) : r.getMaisonParNom(nom2);
        
        // Vérification des contraintes d'intégrité
        if (g == null || m == null || g.getNom().equalsIgnoreCase(m.getNom())) {
            throw new IllegalArgumentException("Connexion invalide : les entités (" + nom1 + ", " + nom2 + ") doivent être un générateur et une maison définis.");
        }

        // Vérification de la contrainte "unique générateur"
        if (r.estConnectee(m)) {
            throw new IllegalArgumentException("La maison " + m.getNom() + " est connectée plusieurs fois dans les instructions de connexion.");
        }

        r.ajouterConnexion(m, g);
    }
    

    /**
     * Extrait le contenu entre parenthèses d'une clause, après le tag .
     * @param ligneSansPoint (Ligne sans le point final).
     * @param tag (Le préfixe de la clause à supprimer).
     * @return Le contenu propre entre parenthèses.
     */
    private static String extraireContenu(String ligneSansPoint, String tag) {
        ligneSansPoint = ligneSansPoint.trim();

        if (ligneSansPoint.endsWith(")"))
            // Supprime la parenthèse fermante
            ligneSansPoint = ligneSansPoint.substring(0, ligneSansPoint.length() - 1);
        else
            throw new IllegalArgumentException("Erreur de syntaxe : parenthèse fermante ')' manquante.");

        // Supprime le tag (ex: "generateur(")
        return ligneSansPoint.substring(tag.length()).trim();
    }

    /** * Vérifie si le réseau est complet.
     * @param reseau Le réseau à vérifier.
     * @return true si toutes les maisons sont connectées, false sinon.
     */
    private static boolean verifierContraintesPartie1(Reseau reseau) {
    	// Vérifier s'il y a au moins un générateur et au moins une maison
        if (reseau.getGenerateurs().isEmpty() || reseau.getMaisons().isEmpty()) {
            System.err.println("Erreur : Le réseau doit contenir au moins un générateur et une maison.");
            return false;
        }
        // Parcourir toutes les maisons et vérifier la connexion
        for (Maison m : reseau.getMaisons()) {
            if (!reseau.estConnectee(m)) {
                // Affichage d'une erreur pour l'utilisateur, même si l'exception est levée juste après
                System.err.println("Maison non connectée détectée : " + m.getNom()); 
                return false;
            }
        }
        return true;
    }
    
    /**
     * Nettoie une valeur en retirant les espaces inutiles.
     * @param v La valeur à nettoyer.
     * @return La chaîne nettoyée.
     */
    private static String nettoyer(String v){
        return v.trim(); 
    }
}