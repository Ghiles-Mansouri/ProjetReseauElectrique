package modele;

// Imports JUnit 5 (Jupiter)
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;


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
    @DisplayName("Vérification du constructeur et des getters")
    public void testConstructeur() {
        assertAll("Vérification des attributs initiaux",
            () -> assertEquals("MAISON1", maison1.getNom()),
            () -> assertEquals(TypeConsommation.NORMAL, maison1.getConsommation()),
            () -> assertEquals(20, maison1.getConsommation().getConsommation())
        );
    }
    
    @Test
    @DisplayName("Vérification des setters")
    public void testSetters() {
        maison1.setNom("NouveauNom");
        maison1.setConsommation(TypeConsommation.FORTE);
        
        assertAll("Vérification des modifications",
            () -> assertEquals("NouveauNom", maison1.getNom()),
            () -> assertEquals(TypeConsommation.FORTE, maison1.getConsommation())
        );
    }
    
    @Test
    @DisplayName("Test de l'égalité (insensible à la casse)")
    public void testEqualsInsensibleCasse() {
        Maison maisonMin = new Maison("maison1", TypeConsommation.NORMAL);
        Maison maisonMaj = new Maison("MAISON1", TypeConsommation.NORMAL);
        
        assertTrue(maisonMin.equals(maisonMaj), "Les maisons devraient être égales malgré la casse.");
    }

    @Test
    @DisplayName("Test d'inégalité (noms différents ou objets invalides)")
    public void testNotEquals() {
        assertAll("Vérification des cas de non-égalité",
            // Ici on utilise enfin maison2 !
            () -> assertNotEquals(maison1, maison2, "Deux maisons différentes ne doivent pas être égales."), 
            () -> assertNotEquals(maison1, null),
            () -> assertNotEquals(maison1, "Une Chaine")
        );
    }
    
    @Test
    @DisplayName("Test de cohérence du HashCode")
    public void testHashCode() {
        Maison maisonMin = new Maison("maison1", TypeConsommation.NORMAL);
        Maison maisonMaj = new Maison("MAISON1", TypeConsommation.NORMAL);
        
        assertEquals(maisonMin.hashCode(), maisonMaj.hashCode(), 
            "Deux objets égaux doivent avoir le même HashCode.");
    }
    
    @Test
    @DisplayName("Test de la représentation textuelle (toString)")
    public void testToString() {
        String str = maison1.toString();
        assertAll("Contenu de la chaîne toString",
            () -> assertTrue(str.contains("MAISON1")),
            () -> assertTrue(str.contains("NORMAL")),
            () -> assertTrue(str.contains("20"))
        );
    }
}