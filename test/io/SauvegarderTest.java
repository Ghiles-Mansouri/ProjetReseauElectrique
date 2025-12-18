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

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Tests unitaires de la classe Sauvegarde
 * */
public class SauvegarderTest {

    private Reseau reseau;

    @TempDir
    Path tempDir;

    /**
     * Initialisation avant chaque test.
     */
    @BeforeEach
    public void setUp() {
        reseau = new Reseau();
    }

    /**
     * Test de sauvegarde valide.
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
     * Test de validation avec nom invalide (générateur).
     */
    @Test
    @DisplayName("Validation nom invalide générateur")
    public void testValidationNomInvalideGenerateur() {
        reseau.ajouterGenerateur(new Generateur("G_1", 100)); // "_" n'est pas alphanumérique
        
        Path fichier = tempDir.resolve("test_fail.txt");
        
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Sauvegarder.sauvegarderReseauAvecValidation(fichier.toString(), reseau);
        });
        
        assertTrue(ex.getMessage().contains("alphanumérique"));
    }

    /**
     * Test de validation avec nom vide.
     */
    @Test
    @DisplayName("Validation nom vide")
    public void testValidationNomVide() {
        reseau.ajouterMaison(new Maison("", TypeConsommation.BASSE));
        
        Path fichier = tempDir.resolve("test_fail_vide.txt");
        
        assertThrows(IllegalArgumentException.class, () -> {
            Sauvegarder.sauvegarderReseauAvecValidation(fichier.toString(), reseau);
        });
    }

    /**
     * Test de validation alphanumérique complète.
     */
    @Test
    @DisplayName("Validation alphanumérique complète")
    public void testAlphanumeriqueComplet() {
        // Teste avec un nom valide mais complexe
        reseau.ajouterGenerateur(new Generateur("Gen123XYZ", 500));
        Path fichier = tempDir.resolve("test_alpha.txt");
        
        assertDoesNotThrow(() -> {
            Sauvegarder.sauvegarderReseauAvecValidation(fichier.toString(), reseau);
        });
    }
}