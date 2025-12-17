package modele;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class GenerateurTest {
    
    private Generateur generateur1;
    private Generateur generateur2;
    
    @BeforeEach
    public void setUp() {
        generateur1 = new Generateur("GEN1", 60);
        generateur2 = new Generateur("gen2", 45);
    }
    
    @Test
    @DisplayName("Vérification du constructeur et des getters")
    public void testConstructeur() {
        assertAll("Vérification des attributs",
            () -> assertEquals("GEN1", generateur1.getNom()),
            () -> assertEquals(60, generateur1.getCapaciteMax())
        );
    }
    
    @Test
    @DisplayName("Vérification des setters")
    public void testSetters() {
        generateur1.setNom("NouveauNom");
        generateur1.setCapaciteMax(150);
        
        assertAll("Vérification des modifications",
            () -> assertEquals("NouveauNom", generateur1.getNom()),
            () -> assertEquals(150, generateur1.getCapaciteMax())
        );
    }
    
    @Test
    @DisplayName("Test de l'égalité (insensible à la casse)")
    public void testEquals() {
        Generateur genMin = new Generateur("gen1", 50);
        
        assertAll("Cas d'égalité et d'inégalité",
            // Test d'égalité (insensible à la casse)
            () -> assertTrue(generateur1.equals(genMin), "GEN1 devrait être égal à gen1"),
            
            // Utilisation de generateur2 pour ÉVITER LE WARNING
            () -> assertNotEquals(generateur1, generateur2, "GEN1 et gen2 sont différents"),
            
            // Test avec null et autre type
            () -> assertNotEquals(generateur1, null),
            () -> assertNotEquals(generateur1, "Une chaine")
        );
    }
    
    @Test
    @DisplayName("Test de cohérence du HashCode")
    public void testHashCode() {
        Generateur genMin = new Generateur("gen1", 60);
        assertEquals(generateur1.hashCode(), genMin.hashCode(), 
            "Deux générateurs avec le même nom (casse mise à part) doivent avoir le même HashCode.");
    }
    
    @Test
    @DisplayName("Test de la représentation textuelle")
    public void testToString() {
        String str = generateur1.toString();
        assertAll("Contenu du toString",
            () -> assertTrue(str.contains("GEN1")),
            () -> assertTrue(str.contains("60"))
        );
    }
}