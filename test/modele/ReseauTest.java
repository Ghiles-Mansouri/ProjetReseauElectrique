package modele;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class ReseauTest {
    
    private Reseau reseau;
    private Generateur gen1, gen2;
    private Maison maison1, maison2;
    
    @BeforeEach
    public void setUp() {
        reseau = new Reseau();
        
        gen1 = new Generateur("GEN1", 60);
        gen2 = new Generateur("GEN2", 45);
        
        maison1 = new Maison("MAISON1", TypeConsommation.NORMAL); 
        maison2 = new Maison("MAISON2", TypeConsommation.BASSE);  
    }
    
    @Test
    public void testEtatInitial() {
        assertAll("Listes initiales vides",
            () -> assertTrue(reseau.getMaisons().isEmpty()),
            () -> assertTrue(reseau.getGenerateurs().isEmpty()),
            () -> assertTrue(reseau.getConnexions().isEmpty())
        );
    }
    
    @Test
    public void testAjoutEntites() {
        reseau.ajouterGenerateur(gen1);
        reseau.ajouterMaison(maison1);
        
        assertAll("Recherche par nom",
            () -> assertEquals(gen1, reseau.getGenerateurParNom("GEN1")),
            () -> assertEquals(maison1, reseau.getMaisonParNom("MAISON1")),
            () -> assertEquals(1, reseau.getGenerateurs().size())
        );
    }
    
    @Test
    public void testConnexions() {
        reseau.ajouterConnexion(maison1, gen1);
        
        assertTrue(reseau.estConnectee(maison1));
        assertEquals(gen1, reseau.getGenerateurDeMaison(maison1));
        
        reseau.supprimerConnexion(maison1);
        assertFalse(reseau.estConnectee(maison1), "La maison ne devrait plus être connectée.");
    }
    
    @Test
    public void testSurchargeAvecDepassement() {
        Generateur genPetit = new Generateur("PETIT", 25);
        reseau.ajouterGenerateur(genPetit);
        
        reseau.ajouterConnexion(maison1, genPetit);
        reseau.ajouterConnexion(maison2, genPetit);
        
        assertEquals(0.2, reseau.surcharge(genPetit), 0.001);
    }
    
    @Test
    public void testDispersion() {
        reseau.ajouterGenerateur(gen1); 
        reseau.ajouterGenerateur(gen2); 
        reseau.ajouterConnexion(maison1, gen1); 
        
        assertEquals(0.333, reseau.dispersion(), 0.01);
    }
    
    @Test
    public void testCout() {
        reseau.setSeveritePenalisation(10.0);
        reseau.ajouterGenerateur(gen1);
        reseau.ajouterMaison(maison1);
        reseau.ajouterConnexion(maison1, gen1);
        
        double dispersion = reseau.dispersion();
        double surcharge = reseau.surchargeTotale();
        double coutAttendu = dispersion + (10.0 * surcharge);
        
        assertEquals(coutAttendu, reseau.cout(), 0.001);
    }
    
    @Test
    public void testGetMaisonsDeGenerateur() {
        reseau.ajouterConnexion(maison1, gen1);
        reseau.ajouterConnexion(maison2, gen1);
        
        ArrayList<Maison> liste = reseau.getMaisonsDeGenerateur(gen1);
        assertAll("Vérification de la liste de maisons",
            () -> assertEquals(2, liste.size()),
            () -> assertTrue(liste.contains(maison1)),
            () -> assertTrue(liste.contains(maison2))
        );
    }

    @Test
    public void testToString() {
        reseau.ajouterGenerateur(gen1);
        reseau.ajouterMaison(maison1);
        reseau.ajouterConnexion(maison1, gen1);
        
        String output = reseau.toString();
        assertAll("Présence des mots clés dans l'affichage",
            () -> assertTrue(output.contains("RÉSEAU ÉLECTRIQUE")),
            () -> assertTrue(output.contains("GEN1")),
            () -> assertTrue(output.contains("kW"))
        );
    }
}