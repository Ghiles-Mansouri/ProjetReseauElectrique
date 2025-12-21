package io;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;

import modele.Reseau;
import modele.Maison;
import modele.Generateur;
import modele.TypeConsommation;
import exception.AlphanumeriqueException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Classe de tests unitaires pour la classe Sauvegarder.
 * Vérifie la validité du format de sortie et le respect des contraintes d'intégrité.
 */
public class SauvegarderTest {

    private Reseau reseau;

    @TempDir
    Path tempDir;

    /**
     * Initialisation d'un nouveau réseau vierge avant chaque test.
     */
    @BeforeEach
    public void setUp() {
        reseau = new Reseau();
    }

    /**
     * Test de la sauvegarde d'un réseau valide.
     * Vérifie que le fichier est créé avec le bon nombre de lignes et le bon format (point final).
     * @throws IOException si une erreur d'écriture survient.
     */
    @Test
    @DisplayName("Sauvegarde valide")
    public void testSauvegardeValide() throws IOException {
        // Préparation des données
        Generateur g = new Generateur("G1", 100);
        Maison m = new Maison("M1", TypeConsommation.NORMAL);
        reseau.ajouterGenerateur(g);
        reseau.ajouterMaison(m);
        reseau.ajouterConnexion(m, g);

        Path fichier = tempDir.resolve("sortie.txt");
        
        // Exécution
        Sauvegarder.sauvegarderReseauAvecValidation(fichier.toString(), reseau);

        // Vérification du contenu
        List<String> lignes = Files.readAllLines(fichier);
        
        assertAll("Analyse du fichier généré",
            () -> assertEquals(3, lignes.size(), "Le fichier devrait avoir 3 lignes"),
            () -> assertTrue(lignes.get(0).startsWith("generateur"), "La 1ère ligne doit être le générateur"),
            () -> assertTrue(lignes.get(1).startsWith("maison"), "La 2ème ligne doit être la maison"),
            () -> assertTrue(lignes.get(2).startsWith("connexion"), "La 3ème ligne doit être la connexion"),
            () -> assertTrue(lignes.get(0).endsWith("."), "Chaque ligne doit finir par un point")
        );
    }

    /**
     * Test de la validation des noms lors de la sauvegarde.
     * Vérifie qu'une AlphanumeriqueException est levée si un générateur a un nom invalide.
     */
    @Test
    @DisplayName("Validation nom invalide générateur")
    public void testValidationNomInvalideGenerateur() {
        reseau.ajouterGenerateur(new Generateur("G_1", 100)); // "_" est interdit
        
        Path fichier = tempDir.resolve("test_fail.txt");
        
        // On attend AlphanumeriqueException car Sauvegarder ne l'emballe pas dans une IllegalArgumentException
        Exception ex = assertThrows(AlphanumeriqueException.class, () -> {
            Sauvegarder.sauvegarderReseauAvecValidation(fichier.toString(), reseau);
        });
        
        assertTrue(ex.getMessage().contains("alphanumérique"));
    }

    /**
     * Test de la validation de la longueur des noms.
     * Vérifie qu'un nom vide déclenche une AlphanumeriqueException.
     */
    @Test
    @DisplayName("Validation nom vide")
    public void testValidationNomVide() {
        reseau.ajouterMaison(new Maison("", TypeConsommation.BASSE));
        
        Path fichier = tempDir.resolve("test_fail_vide.txt");
        
        assertThrows(AlphanumeriqueException.class, () -> {
            Sauvegarder.sauvegarderReseauAvecValidation(fichier.toString(), reseau);
        });
    }

    /**
     * Test de la robustesse de la validation alphanumérique.
     * Vérifie qu'un nom mélangeant lettres et chiffres est accepté sans erreur.
     */
    @Test
    @DisplayName("Validation alphanumérique complète")
    public void testAlphanumeriqueComplet() {
        reseau.ajouterGenerateur(new Generateur("Gen123XYZ", 500));
        Path fichier = tempDir.resolve("test_alpha.txt");
        
        assertDoesNotThrow(() -> {
            Sauvegarder.sauvegarderReseauAvecValidation(fichier.toString(), reseau);
        });
    }
}