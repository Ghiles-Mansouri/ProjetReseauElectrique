package modele;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

/**
 * Tests unitaires pour l'énumération TypeConsommation.
 */
public class TypeConsommationTest {

    /**
     * Test des valeurs numériques associées à chaque type de consommation.
     */
    @Test
    @DisplayName("Vérification des valeurs numériques de l'Enum")
    public void testValeursConsommation() {
        assertAll("Intégrité des données de consommation",
            () -> assertEquals(10, TypeConsommation.BASSE.getConsommation(), 
                             "BASSE doit valoir 10 kW"),
            () -> assertEquals(20, TypeConsommation.NORMAL.getConsommation(), 
                             "NORMAL doit valoir 20 kW"),
            () -> assertEquals(40, TypeConsommation.FORTE.getConsommation(), 
                             "FORTE doit valoir 40 kW")
        );
    }

    /**
     * Test de la structure de l'énumération.
     */
    @Test
    @DisplayName("Vérification de la structure de l'Enum")
    public void testStructureEnum() {
        // Vérifie que nous avons exactement 3 niveaux de consommation
        assertEquals(3, TypeConsommation.values().length, 
                    "L'Enum doit contenir exactement 3 constantes");
        
        // Vérifie la récupération par nom (utilisé lors du parsing du fichier texte)
        assertAll("Récupération par libellé",
            () -> assertEquals(TypeConsommation.BASSE, TypeConsommation.valueOf("BASSE"),
                             "BASSE doit être récupéré par son nom"),
            () -> assertEquals(TypeConsommation.NORMAL, TypeConsommation.valueOf("NORMAL"),
                             "NORMAL doit être récupéré par son nom"),
            () -> assertEquals(TypeConsommation.FORTE, TypeConsommation.valueOf("FORTE"),
                             "FORTE doit être récupéré par son nom")
        );
    }

    /**
     * Test de la méthode getConsommation pour chaque valeur de l'enum.
     */
    @Test
    @DisplayName("Test de la méthode getConsommation")
    public void testGetConsommation() {
        assertAll("Vérification de getConsommation",
            () -> assertEquals(10, TypeConsommation.BASSE.getConsommation(),
                             "getConsommation de BASSE doit retourner 10"),
            () -> assertEquals(20, TypeConsommation.NORMAL.getConsommation(),
                             "getConsommation de NORMAL doit retourner 20"),
            () -> assertEquals(40, TypeConsommation.FORTE.getConsommation(),
                             "getConsommation de FORTE doit retourner 40")
        );
    }

    /**
     * Test de l'ordre des valeurs dans l'enum.
     */
    @Test
    @DisplayName("Test de l'ordre des valeurs dans l'Enum")
    public void testOrdreEnum() {
        TypeConsommation[] valeurs = TypeConsommation.values();
        
        assertEquals(TypeConsommation.BASSE, valeurs[0], 
                    "BASSE doit être en première position");
        assertEquals(TypeConsommation.NORMAL, valeurs[1], 
                    "NORMAL doit être en deuxième position");
        assertEquals(TypeConsommation.FORTE, valeurs[2], 
                    "FORTE doit être en troisième position");
    }

    /**
     * Test de la comparaison des valeurs d'enum.
     */
    @Test
    @DisplayName("Test de la comparaison des valeurs d'Enum")
    public void testComparaisonEnum() {
        assertAll("Comparaisons des valeurs enum",
            () -> assertNotEquals(TypeConsommation.BASSE, TypeConsommation.NORMAL,
                                 "BASSE et NORMAL doivent être différents"),
            () -> assertNotEquals(TypeConsommation.BASSE, TypeConsommation.FORTE,
                                 "BASSE et FORTE doivent être différents"),
            () -> assertNotEquals(TypeConsommation.NORMAL, TypeConsommation.FORTE,
                                 "NORMAL et FORTE doivent être différents"),
            () -> assertEquals(TypeConsommation.BASSE, TypeConsommation.BASSE,
                             "BASSE doit être égal à lui-même"),
            () -> assertEquals(TypeConsommation.NORMAL, TypeConsommation.NORMAL,
                             "NORMAL doit être égal à lui-même"),
            () -> assertEquals(TypeConsommation.FORTE, TypeConsommation.FORTE,
                             "FORTE doit être égal à lui-même")
        );
    }

    /**
     * Test de la méthode name() de l'enum.
     */
    @Test
    @DisplayName("Test de la méthode name()")
    public void testName() {
        assertAll("Vérification des noms",
            () -> assertEquals("BASSE", TypeConsommation.BASSE.name(),
                             "Le nom de BASSE doit être 'BASSE'"),
            () -> assertEquals("NORMAL", TypeConsommation.NORMAL.name(),
                             "Le nom de NORMAL doit être 'NORMAL'"),
            () -> assertEquals("FORTE", TypeConsommation.FORTE.name(),
                             "Le nom de FORTE doit être 'FORTE'")
        );
    }

    /**
     * Test de la méthode ordinal() de l'enum.
     */
    @Test
    @DisplayName("Test de la méthode ordinal()")
    public void testOrdinal() {
        assertAll("Vérification des positions ordinales",
            () -> assertEquals(0, TypeConsommation.BASSE.ordinal(),
                             "BASSE doit avoir l'ordinal 0"),
            () -> assertEquals(1, TypeConsommation.NORMAL.ordinal(),
                             "NORMAL doit avoir l'ordinal 1"),
            () -> assertEquals(2, TypeConsommation.FORTE.ordinal(),
                             "FORTE doit avoir l'ordinal 2")
        );
    }

    /**
     * Test de la méthode toString() de l'enum.
     */
    @Test
    @DisplayName("Test de la méthode toString()")
    public void testToString() {
        assertAll("Vérification de toString",
            () -> assertEquals("BASSE", TypeConsommation.BASSE.toString(),
                             "toString de BASSE doit retourner 'BASSE'"),
            () -> assertEquals("NORMAL", TypeConsommation.NORMAL.toString(),
                             "toString de NORMAL doit retourner 'NORMAL'"),
            () -> assertEquals("FORTE", TypeConsommation.FORTE.toString(),
                             "toString de FORTE doit retourner 'FORTE'")
        );
    }

    /**
     * Test de la méthode valueOf avec casse incorrecte.
     */
    @Test
    @DisplayName("Test de valueOf avec casse incorrecte")
    public void testValueOfCasseIncorrecte() {
        assertThrows(IllegalArgumentException.class, () -> {
            TypeConsommation.valueOf("basse"); // minuscule
        }, "valueOf avec 'basse' minuscule doit lever une exception");

        assertThrows(IllegalArgumentException.class, () -> {
            TypeConsommation.valueOf("Normal"); // mixte
        }, "valueOf avec 'Normal' mixte doit lever une exception");

        assertThrows(IllegalArgumentException.class, () -> {
            TypeConsommation.valueOf("INEXISTANT"); // nom inexistant
        }, "valueOf avec nom inexistant doit lever une exception");
    }

    /**
     * Test des proportions relatives entre les consommations.
     */
    @Test
    @DisplayName("Test des proportions relatives entre les consommations")
    public void testProportionsConsommation() {
        assertAll("Vérification des proportions",
            () -> assertTrue(TypeConsommation.NORMAL.getConsommation() > 
                           TypeConsommation.BASSE.getConsommation(),
                           "NORMAL doit consommer plus que BASSE"),
            () -> assertTrue(TypeConsommation.FORTE.getConsommation() > 
                           TypeConsommation.NORMAL.getConsommation(),
                           "FORTE doit consommer plus que NORMAL"),
            () -> assertEquals(2, TypeConsommation.NORMAL.getConsommation() / 
                               TypeConsommation.BASSE.getConsommation(),
                             "NORMAL doit consommer 2 fois plus que BASSE"),
            () -> assertEquals(4, TypeConsommation.FORTE.getConsommation() / 
                               TypeConsommation.BASSE.getConsommation(),
                             "FORTE doit consommer 4 fois plus que BASSE"),
            () -> assertEquals(2, TypeConsommation.FORTE.getConsommation() / 
                               TypeConsommation.NORMAL.getConsommation(),
                             "FORTE doit consommer 2 fois plus que NORMAL")
        );
    }
}