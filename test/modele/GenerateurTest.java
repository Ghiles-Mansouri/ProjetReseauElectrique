package modele;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

/** 
 * Tests unitaires la classe Generateur
 * */
public class GenerateurTest {
    
    private Generateur generateur1;
    private Generateur generateur2;
    
    /**
     * Initialisation avant chaque test.
     */
    @BeforeEach
    public void setUp() {
        generateur1 = new Generateur("GEN1", 60);
        generateur2 = new Generateur("gen2", 45);
    }
    
    /**
     * Test de l'état inital.
     */
    @Test
    @DisplayName("Vérification de l'état inital")
    public void testEtatInitial() {
        assertAll("Vérification des attributs",
            () -> assertEquals("GEN1", generateur1.getNom()),
            () -> assertEquals(60, generateur1.getCapaciteMax())
        );
    }
    
    /**
     * Test des setters.
     */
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
    
    /**
     * Test de l'égalité insensible à la casse.
     */
    @Test
    @DisplayName("Test de l'égalité (insensible à la casse)")
    public void testEquals() {
        Generateur genMin = new Generateur("gen1", 50);
        
        assertAll("Cas d'égalité et d'inégalité",
            
            () -> assertTrue(generateur1.equals(genMin), "GEN1 devrait être égal à gen1"),
       
            () -> assertNotEquals(generateur1, generateur2, "GEN1 et gen2 sont différents"),
            
            () -> assertNotEquals(generateur1, null),
            () -> assertNotEquals(generateur1, "Une chaine")
        );
    }
    
    /**
     * Test de la cohérence du hashCode.
     */
    @Test
    @DisplayName("Test de cohérence du HashCode")
    public void testHashCode() {
        Generateur genMin = new Generateur("gen1", 60);
        assertEquals(generateur1.hashCode(), genMin.hashCode(), 
            "Deux générateurs avec le même nom (casse mise à part) doivent avoir le même HashCode.");
    }
    
    /**
     * Test de la représentation textuelle.
     */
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