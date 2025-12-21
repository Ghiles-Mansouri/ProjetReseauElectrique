package io;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;

import modele.Reseau;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import exception.*;

/**
 * Tests unitaires de la classe Parser
 * */
public class ParserTest {

    @TempDir
    Path tempDir;

    /**
     * Test du chargement d'un fichier valide.
     */
    @Test
    @DisplayName("Chargement d'un fichier valide")
    public void testChargementValide() throws IOException {
        Path fichier = tempDir.resolve("reseau_valide.txt");
        List<String> lignes = List.of(
            "generateur(G1, 100).",
            "maison(M1, NORMAL).",
            "connexion(G1, M1)."
        );
        Files.write(fichier, lignes);

        Reseau r = Parser.chargerReseau(fichier.toString());

        assertAll("Vérification du réseau chargé",
            () -> assertEquals(1, r.getGenerateurs().size()),
            () -> assertEquals(1, r.getMaisons().size()),
            () -> assertTrue(r.estConnectee(r.getMaisonParNom("M1")))
        );
    }

    /**
     * Test avec point final manquant.
     */
    @Test
    @DisplayName("Point final manquant")
    public void testManquePointFinal() throws IOException {
        Path fichier = tempDir.resolve("erreur_point.txt");
        Files.write(fichier, List.of("generateur(G1, 100)")); // Pas de point

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Parser.chargerReseau(fichier.toString());
        });
        assertTrue(ex.getMessage().contains("Manque le point final"), "Le message d'erreur doit mentionner le point.");
    }

    /**
     * Test avec ordre invalide.
     */
    @Test
    @DisplayName("Ordre invalide")
    public void testOrdreInvalide() throws IOException {
        Path fichier = tempDir.resolve("erreur_ordre.txt");
        Files.write(fichier, List.of(
            "maison(M1, NORMAL).",
            "generateur(G1, 100)." // Erreur : générateur après maison
        ));

        assertThrows(IllegalArgumentException.class, () -> Parser.chargerReseau(fichier.toString()));
    }

    /**
     * Test avec doublon de maison.
     */
    @Test
    @DisplayName("Doublon de maison")
    public void testDoublonMaison() throws IOException {
        Path fichier = tempDir.resolve("doublon.txt");
        Files.write(fichier, List.of(
        	"generateur(G1, 100).",
            "maison(M1, NORMAL).",
            "maison(M1, BASSE)."
        ));

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Parser.chargerReseau(fichier.toString());
        });
        assertTrue(ex.getMessage().contains("définie plusieurs fois"));
    }

    /**
     * Test avec maison non connectée.
     */
    @Test
    @DisplayName("Maison non connectée")
    public void testMaisonNonConnectee() throws IOException {
        Path fichier = tempDir.resolve("non_connectee.txt");
        Files.write(fichier, List.of(
            "generateur(G1, 100).",
            "maison(M1, NORMAL)."
            // Manque la connexion
        ));

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Parser.chargerReseau(fichier.toString());
        });
        assertTrue(ex.getMessage().contains("Le réseau n'est pas complet"));
    }

    /**
     * Test avec consommation invalide.
     */
    @Test
    @DisplayName("Consommation invalide")
    public void testConsommationInvalide() throws IOException {
        Path fichier = tempDir.resolve("conso_bad.txt");
        Files.write(fichier, List.of(
            "generateur(G1, 100).", // OBLIGATOIRE : pour passer la phase générateur
            "maison(M1, SUPER_FORTE)."
        ));

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Parser.chargerReseau(fichier.toString());
        });

        // Vérification de la cause (ton exception personnalisée)
        assertTrue(ex.getCause() instanceof ConsommationInvalideException);
        assertTrue(ex.getMessage().contains("SUPER_FORTE"));
    }
    
    /**
     * Test la capacité négative
     * */
    @Test
    @DisplayName("Capacité négative")
    public void testCapaciteNegative() throws IOException {
        Path fichier = tempDir.resolve("capa_neg.txt");
        Files.write(fichier, List.of("generateur(G1, -50)."));

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Parser.chargerReseau(fichier.toString());
        });

        // Vérification de la cause
        assertTrue(ex.getCause() instanceof CapaciteInvalideException);
    }
}