package modele;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class MaisonTest {
    
    private Maison maison1;
    private Maison maison2;
    
    /**
     * S'exécute avant chaque méthode de test pour garantir 
     * un état initial propre (Indépendance des tests).
     */
    @BeforeEach
    public void setUp() {
        maison1 = new Maison("MAISON1", TypeConsommation.NORMAL);
        maison2 = new Maison("maison2", TypeConsommation.BASSE);
    }
    
    @Test
    public void testEtatInitial() {
        assertAll("Vérification des attributs initiaux",
            () -> assertEquals("MAISON1", maison1.getNom()),
            () -> assertEquals(TypeConsommation.NORMAL, maison1.getConsommation()),
            () -> assertEquals(20, maison1.getConsommation().getConsommation())
        );
    }
    
    @Test
    public void testSetters() {
        maison1.setNom("NouveauNom");
        maison1.setConsommation(TypeConsommation.FORTE);
        
        assertAll("Vérification des modifications",
            () -> assertEquals("NouveauNom", maison1.getNom()),
            () -> assertEquals(TypeConsommation.FORTE, maison1.getConsommation())
        );
    }
    
    @Test
    public void testEqualsInsensibleCasse() {
        Maison maisonMin = new Maison("maison1", TypeConsommation.NORMAL);
        Maison maisonMaj = new Maison("MAISON1", TypeConsommation.NORMAL);
        
        assertTrue(maisonMin.equals(maisonMaj), "Les maisons devraient être égales malgré la casse.");
    }

    @Test
    public void testNotEquals() {
        assertAll("Vérification des cas de non-égalité",
            () -> assertNotEquals(maison1, maison2, "Deux maisons différentes ne doivent pas être égales."), 
            () -> assertNotEquals(maison1, null),
            () -> assertNotEquals(maison1, "Une Chaine")
        );
    }
    
    @Test
    public void testHashCode() {
        Maison maisonMin = new Maison("maison1", TypeConsommation.NORMAL);
        Maison maisonMaj = new Maison("MAISON1", TypeConsommation.NORMAL);
        
        assertEquals(maisonMin.hashCode(), maisonMaj.hashCode(), 
            "Deux objets égaux doivent avoir le même HashCode.");
    }
    
    @Test
    public void testToString() {
        String str = maison1.toString();
        assertAll("Contenu de la chaîne toString",
            () -> assertTrue(str.contains("MAISON1")),
            () -> assertTrue(str.contains("NORMAL")),
            () -> assertTrue(str.contains("20"))
        );
    }
}