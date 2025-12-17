package modele;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class TypeConsommationTest {

    @Test
    @DisplayName("Vérification des valeurs numériques de l'Enum")
    public void testValeursConsommation() {
        assertAll("Intégrité des données de consommation",
            () -> assertEquals(10, TypeConsommation.BASSE.getConsommation(), "BASSE doit valoir 10 kW"),
            () -> assertEquals(20, TypeConsommation.NORMAL.getConsommation(), "NORMAL doit valoir 20 kW"),
            () -> assertEquals(40, TypeConsommation.FORTE.getConsommation(), "FORTE doit valoir 40 kW")
        );
    }

    @Test
    @DisplayName("Vérification de la structure de l'Enum")
    public void testStructureEnum() {
        // Vérifie que nous avons exactement 3 niveaux de consommation
        assertEquals(3, TypeConsommation.values().length, "L'Enum doit contenir exactement 3 constantes");
        
        // Vérifie la récupération par nom (utilisé lors du parsing du fichier texte)
        assertAll("Récupération par libellé",
            () -> assertEquals(TypeConsommation.BASSE, TypeConsommation.valueOf("BASSE")),
            () -> assertEquals(TypeConsommation.NORMAL, TypeConsommation.valueOf("NORMAL")),
            () -> assertEquals(TypeConsommation.FORTE, TypeConsommation.valueOf("FORTE"))
        );
    }
}