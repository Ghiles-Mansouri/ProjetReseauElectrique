package application;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/**
 * Classe de tests unitaires pour la classe Programme (Menu Principal).
 * Simule les interactions utilisateur pour vérifier le comportement global de l'application.
 */
public class ProgrammeTest {

    /**
     * Simule une saisie utilisateur en redirigeant l'InputStream standard.
     * Ajoute automatiquement les commandes de sortie de secours pour éviter les boucles infinies.
     * @param data La chaîne de caractères représentant les choix de l'utilisateur.
     */
    private void simulerSaisie(String data) {
        // Ajout de "3\n" et "7\n" pour s'assurer que les menus de phase 1 et 2 se ferment
        InputStream in = new ByteArrayInputStream((data + "\n3\n7\n").getBytes());
        System.setIn(in);
    }

    /**
     * Test d'un scénario complet de création de réseau en mode manuel.
     * Vérifie l'ajout d'entités, la connexion, et le passage à la phase de simulation.
     */
    @Test
    @DisplayName("Scénario manuel complet")
    public void testScenarioManuelComplet() {
        // Scénario : 
        // 1 (Générateur) -> G1 100
        // 2 (Maison) -> M1 NORMAL
        // 3 (Connecter) -> M1 G1
        // 6 (Valider)
        // 3 (Quitter menu simulation)
        // 7 (Quitter menu principal)
        String scenario = "1\nG1 100\n2\nM1 NORMAL\n3\nM1 G1\n6\n3\n7";
        simulerSaisie(scenario);
        
        Programme p = new Programme();
        assertDoesNotThrow(() -> p.start(new String[]{}));
    }

    /**
     * Test de la robustesse face à des entrées de menu invalides.
     * Vérifie que le programme ne crash pas si l'utilisateur saisit du texte au lieu d'un chiffre.
     */
    @Test
    @DisplayName("Entrée invalide dans le menu")
    public void testEntreeInvalide() {
        // On tape "abc" au lieu d'un choix de menu, puis on quitte (7)
        simulerSaisie("abc\n7");
        Programme p = new Programme();
        assertDoesNotThrow(() -> p.start(new String[]{}));
    }

    /**
     * Test de la gestion des arguments de la ligne de commande.
     * Vérifie le comportement lorsqu'un fichier inexistant est passé en paramètre.
     */
    @Test
    @DisplayName("Lancement avec fichier inexistant")
    public void testArgumentsFichier() {
        Programme p = new Programme();
        
        // Fichier inexistant : doit afficher une erreur (FileNotFoundException capturée) 
        // puis basculer en manuel. On simule "7" pour quitter le menu manuel.
        simulerSaisie("7");
        assertDoesNotThrow(() -> p.start(new String[]{"inexistant.txt", "10.0"}));
    }

    /**
     * Test de la gestion dynamique des connexions.
     * Vérifie l'enchaînement ajout, connexion, suppression et modification de liens.
     */
    @Test
    @DisplayName("Modifications des connexions en direct")
    public void testModifsConnexions() {
        // Scénario : Ajout, Connexion, Suppression de connexion, tentative de modif (doit échouer proprement), Quitter
        String scenario = "1\nG1 100\n2\nM1 NORMAL\n3\nM1 G1\n5\nM1\n4\nM1\n7";
        simulerSaisie(scenario);
        
        Programme p = new Programme();
        assertDoesNotThrow(() -> p.start(new String[]{}));
    }
}