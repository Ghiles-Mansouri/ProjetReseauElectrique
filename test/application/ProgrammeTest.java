package application;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/**
 * Tests unitaires de la classe Parser
 * */
public class ProgrammeTest {

    /**
     * Simule une saisie utilisateur.
     */
    private void simulerSaisie(String data) {
        // Ajout de "3\n" à la fin pour s'assurer que le programme finit toujours par quitter
        InputStream in = new ByteArrayInputStream((data + "\n3\n").getBytes());
        System.setIn(in);
    }

    /**
     * Test d'un scénario manuel complet.
     */
    @Test
    @DisplayName("Scénario manuel complet")
    public void testScenarioManuelComplet() {
        // Scénario simulé :
        // 1 G1 100 -> Ajoute générateur
        // 2 M1 NORMAL -> Ajoute maison
        // 3 M1 G1 -> Connecte
        // 6 -> Valide et passe au menu 2
        // 3 -> Quitte le menu 2
        // 7 -> Quitte le menu 1 (sécurité)
        String scenario = "1\nG1 100\n2\nM1 NORMAL\n3\nM1 G1\n6\n3\n7";
        simulerSaisie(scenario);
        
        Programme p = new Programme();
        assertDoesNotThrow(() -> p.start(new String[]{}));
    }

    /**
     * Test avec entrée invalide.
     */
    @Test
    @DisplayName("Entrée invalide")
    public void testEntreeInvalide() {
        // On tape "abc" au lieu d'un choix de menu, puis on quitte
        simulerSaisie("abc\n7");
        Programme p = new Programme();
        assertDoesNotThrow(() -> p.start(new String[]{}));
    }

    /**
     * Test avec arguments de fichier.
     */
    @Test
    @DisplayName("Arguments de fichier")
    public void testArgumentsFichier() {
        Programme p = new Programme();
        
        // Fichier inexistant : doit afficher une erreur et basculer en manuel
        // On simule "7" pour quitter le menu manuel qui va s'ouvrir
        simulerSaisie("7");
        assertDoesNotThrow(() -> p.start(new String[]{"inexistant.txt", "10.0"}));
    }

    /**
     * Test des modifications de connexions.
     */
    @Test
    @DisplayName("Modifications de connexions")
    public void testModifsConnexions() {
        // 1. Ajouter Gen et Maison
        // 3. Connecter
        // 5. Supprimer
        // 4. Modifier (test de l'erreur car déconnectée)
        // 7. Quitter
        String scenario = "1\nG1 100\n2\nM1 NORMAL\n3\nM1 G1\n5\nM1\n4\nM1\n7";
        simulerSaisie(scenario);
        
        Programme p = new Programme();
        assertDoesNotThrow(() -> p.start(new String[]{}));
    }
}