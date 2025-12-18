package algorithme;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import modele.Reseau;
import modele.Maison;
import modele.Generateur;
import modele.TypeConsommation;

/**
 * Tests unitaires de la classe Parser
 * */
public class AlgoOptimisationTest {

    private Reseau reseau;

    /**
     * Initialisation avant chaque test.
     */
    @BeforeEach
    public void setUp() {
        reseau = new Reseau();
    }

    /**
     * Test de convergence de l'algorithme.
     */
    @Test
    @DisplayName("Test de convergence")
    public void testConvergence() {
        // Configuration avec un déséquilibre flagrant
        Generateur g1 = new Generateur("G1", 100);
        Generateur g2 = new Generateur("G2", 100);
        reseau.ajouterGenerateur(g1);
        reseau.ajouterGenerateur(g2);

        // On ajoute 10 maisons
        for (int i = 0; i < 10; i++) {
            reseau.ajouterMaison(new Maison("M" + i, TypeConsommation.NORMAL));
        }

        // On crée une situation initiale très mauvaise (toutes les maisons sur G1)
        for (Maison m : reseau.getMaisons()) {
            reseau.ajouterConnexion(m, g1);
        }
        
        double coutInitial = reseau.cout();

        // Exécution de l'optimisation
        Reseau optimise = AlgoOptimisation.optimiser(reseau);

        assertTrue(optimise.cout() < coutInitial, 
            "L'algorithme aurait dû trouver une meilleure configuration que la surcharge totale sur un seul générateur.");
    }

    /**
     * Test d'optimum global sur un cas simple.
     */
    @Test
    @DisplayName("Test d'optimum global cas simple")
    public void testOptimumGlobalCasSimple() {
        // 2 générateurs identiques, 2 maisons identiques
        Generateur g1 = new Generateur("G1", 50);
        Generateur g2 = new Generateur("G2", 50);
        Maison m1 = new Maison("M1", TypeConsommation.NORMAL); // 20kW
        Maison m2 = new Maison("M2", TypeConsommation.NORMAL); // 20kW
        
        reseau.ajouterGenerateur(g1);
        reseau.ajouterGenerateur(g2);
        reseau.ajouterMaison(m1);
        reseau.ajouterMaison(m2);

        // Dans ce cas, la solution parfaite est 1 maison par générateur
        Reseau optimise = AlgoOptimisation.optimiser(reseau);

        assertEquals(0.0, optimise.cout(), 0.001,"Sur un cas aussi simple et équilibré, l'algorithme doit trouver le coût 0.0.");
    }

    /**
     * Test avec réseau vide.
     */
    @Test
    @DisplayName("Test avec réseau vide")
    public void testReseauVide() {
        // On n'ajoute rien au réseau
        // L'algorithme doit gérer le cas sans crash (grâce à tes vérifications if isEmpty)
        assertDoesNotThrow(() -> {
            AlgoOptimisation.optimiser(reseau);
        });
    }

    /**
     * Test de non-altération de l'original.
     */
    @Test
    @DisplayName("Test de non-altération de l'original")
    public void testNonAlterationOriginal() {
        Generateur g = new Generateur("G", 100);
        Maison m = new Maison("M", TypeConsommation.NORMAL);
        reseau.ajouterGenerateur(g);
        reseau.ajouterMaison(m);
        reseau.ajouterConnexion(m, g);

        AlgoOptimisation.optimiser(reseau);

        // Vérifie que l'objet réseau passé en paramètre n'a pas été modifié 
        // (car l'algorithme travaille sur des copies via copierReseau)
        assertEquals(1, reseau.getConnexions().size());
        assertNotNull(reseau.getGenerateurDeMaison(m));
    }
}