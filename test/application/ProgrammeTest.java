package application;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class ProgrammeTest {

    /**
     * Utilitaire pour simuler la saisie au clavier.
     */
    private void simulerSaisie(String data) {
        InputStream in = new ByteArrayInputStream(data.getBytes());
        System.setIn(in);
    }

    @Test
    @DisplayName("Test du flux de sortie (Quitter le programme)")
    public void testQuitterProgramme() {
        // On simule l'entrée "3" (Quitter) dans le Menu 2
        // Note: Comme start() sans arguments lance le Menu 1, 
        // on teste ici une méthode spécifique ou le comportement global.
        
        simulerSaisie("3\n"); 
        Programme p = new Programme();
        
        // On vérifie que start() s'exécute sans erreur jusqu'à la fin
        assertDoesNotThrow(() -> p.start(new String[]{"fichier_inexistant.txt", "10.0"}));
    }

    @Test
    @DisplayName("Test de la logique de validation du réseau complet")
    public void testVerifierReseauCompletLogic() {
        // Ce test vérifie une méthode privée via un scénario (ou on la passe en protected pour le test)
        // Ici, on va tester la réaction du Menu 1 face à un réseau vide
        
        // Simulation : Choix 6 (Valider) puis 7 (qui n'existe pas pour forcer l'erreur)
        // Mais comme choix 6 appelle menuPartie2 si valide, on teste le blocage.
        simulerSaisie("6\n7\n"); 
        
        // On ne peut pas facilement tester les System.err, mais on vérifie que le code 
        // ne crash pas quand l'utilisateur fait des choix invalides.
        assertDoesNotThrow(() -> {
            // Test avec un argument invalide pour forcer le passage au menu manuel
            new Programme().start(new String[]{"test"}); 
        });
    }

    @Test
    @DisplayName("Test de robustesse : Arguments de ligne de commande")
    public void testArgumentsInvalides() {
        Programme p = new Programme();
        
        // Cas 1 : Trop d'arguments
        assertDoesNotThrow(() -> p.start(new String[]{"a", "b", "c"}));
        
        // Cas 2 : Séverité non numérique
        assertDoesNotThrow(() -> p.start(new String[]{"reseau.txt", "pas_un_nombre"}));
    }
}