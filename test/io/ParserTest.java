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

public class ParserTest {

    // JUnit 5 crée et supprime automatiquement ce dossier temporaire
    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Test de chargement réussi (Fichier valide)")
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

    @Test
    @DisplayName("Erreur : Point final manquant")
    public void testManquePointFinal() throws IOException {
        Path fichier = tempDir.resolve("erreur_point.txt");
        Files.write(fichier, List.of("generateur(G1, 100)")); // Pas de point

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Parser.chargerReseau(fichier.toString());
        });
        assertTrue(ex.getMessage().contains("Manque le point final"), "Le message d'erreur doit mentionner le point.");
    }

    @Test
    @DisplayName("Erreur : Ordre non respecté (Maison avant Générateur)")
    public void testOrdreInvalide() throws IOException {
        Path fichier = tempDir.resolve("erreur_ordre.txt");
        Files.write(fichier, List.of(
            "maison(M1, NORMAL).",
            "generateur(G1, 100)." // Erreur : générateur après maison
        ));

        assertThrows(IllegalArgumentException.class, () -> Parser.chargerReseau(fichier.toString()));
    }

    @Test
    @DisplayName("Erreur : Maison définie deux fois")
    public void testDoublonMaison() throws IOException {
        Path fichier = tempDir.resolve("doublon.txt");
        Files.write(fichier, List.of(
            "maison(M1, NORMAL).",
            "maison(M1, BASSE)."
        ));

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Parser.chargerReseau(fichier.toString());
        });
        assertTrue(ex.getMessage().contains("définie plusieurs fois"));
    }

    @Test
    @DisplayName("Erreur : Contrainte Partie 1 (Maison non connectée)")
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
        assertTrue(ex.getMessage().contains("Toutes les maisons n'ont pas été connectées"));
    }

    @Test
    @DisplayName("Erreur : Type de consommation inconnu")
    public void testConsommationInvalide() throws IOException {
        Path fichier = tempDir.resolve("conso_bad.txt");
        Files.write(fichier, List.of(
            "maison(M1, SUPER_FORTE)." // Type n'existe pas dans l'Enum
        ));

        assertThrows(IllegalArgumentException.class, () -> Parser.chargerReseau(fichier.toString()));
    }
}