package modele;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GenerateurTest {
    
    private Generateur generateur1;
    private Generateur generateur2;
    
    @BeforeEach
    public void setUp() {
        generateur1 = new Generateur("GEN1", 60);
        generateur2 = new Generateur("gen2", 45);
    }
    
    @Test
    public void testEtatInitial() {
        assertAll("Vérification des attributs",
            () -> assertEquals("GEN1", generateur1.getNom()),
            () -> assertEquals(60, generateur1.getCapaciteMax())
        );
    }
    
    @Test
    public void testSetters() {
        generateur1.setNom("NouveauNom");
        generateur1.setCapaciteMax(150);
        
        assertAll("Vérification des modifications",
            () -> assertEquals("NouveauNom", generateur1.getNom()),
            () -> assertEquals(150, generateur1.getCapaciteMax())
        );
    }
    
    @Test
    public void testEquals() {
        Generateur genMin = new Generateur("gen1", 50);
        
        assertAll("Cas d'égalité et d'inégalité",
            
            () -> assertTrue(generateur1.equals(genMin), "GEN1 devrait être égal à gen1"),
       
            () -> assertNotEquals(generateur1, generateur2, "GEN1 et gen2 sont différents"),
            
            () -> assertNotEquals(generateur1, null),
            () -> assertNotEquals(generateur1, "Une chaine")
        );
    }
    
    @Test
    public void testHashCode() {
        Generateur genMin = new Generateur("gen1", 60);
        assertEquals(generateur1.hashCode(), genMin.hashCode(), 
            "Deux générateurs avec le même nom (casse mise à part) doivent avoir le même HashCode.");
    }
    
    @Test
    public void testToString() {
        String str = generateur1.toString();
        assertAll("Contenu du toString",
            () -> assertTrue(str.contains("GEN1")),
            () -> assertTrue(str.contains("60"))
        );
    }
}