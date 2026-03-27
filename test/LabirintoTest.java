import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.ambienti.Labirinto;

public class LabirintoTest {

    private Labirinto labirinto;

    @Before
    public void setUp() {
        labirinto = new Labirinto();
    }

    @Test
    public void testStanzaInizialeNonNull() {
        assertNotNull(labirinto.getStanzaIniziale());
    }

    @Test
    public void testStanzaFinaleNonNull() {
        assertNotNull(labirinto.getStanzaFinale());
    }

    @Test
    public void testNomeStanzaIniziale() {
        assertEquals("Atrio", labirinto.getStanzaIniziale().getNome());
    }

    @Test
    public void testNomeStanzaFinale() {
        assertEquals("Biblioteca", labirinto.getStanzaFinale().getNome());
    }
}