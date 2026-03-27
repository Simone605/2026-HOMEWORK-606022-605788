import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StanzaTest {

    private Stanza atrio;
    private Stanza biblioteca;
    private Attrezzo osso;
    private Attrezzo lanterna;

    @Before
    public void setUp() {
        atrio = new Stanza("Atrio");
        biblioteca = new Stanza("Biblioteca");
        osso = new Attrezzo("osso", 1);
        lanterna = new Attrezzo("lanterna", 3);
    }

    @Test
    public void testImpostaStanzaAdiacente() {
        atrio.impostaStanzaAdiacente("nord", biblioteca);
        assertEquals(biblioteca, atrio.getStanzaAdiacente("nord"));
    }

    @Test
    public void testGetStanzaAdiacenteDirezioneInesistente() {
        assertNull(atrio.getStanzaAdiacente("nord"));
    }

    @Test
    public void testAddAttrezzoEHasAttrezzo() {
        atrio.addAttrezzo(osso);
        assertTrue(atrio.hasAttrezzo("osso"));
    }

    @Test
    public void testGetAttrezzoPresente() {
        atrio.addAttrezzo(lanterna);
        assertEquals(lanterna, atrio.getAttrezzo("lanterna"));
    }

    @Test
    public void testGetAttrezzoAssente() {
        assertNull(atrio.getAttrezzo("spada"));
    }
    @Test
    public void testAddAttrezzoDueVolte() {
        atrio.addAttrezzo(osso);
        atrio.addAttrezzo(lanterna);
        assertTrue(atrio.hasAttrezzo("osso"));
        assertTrue(atrio.hasAttrezzo("lanterna"));
    }

    @Test
    public void testAggiornamentoStanzaAdiacente() {
        Stanza aulaN11 = new Stanza("Aula N11");
        atrio.impostaStanzaAdiacente("nord", biblioteca);
        atrio.impostaStanzaAdiacente("nord", aulaN11);
        assertEquals(aulaN11, atrio.getStanzaAdiacente("nord"));
    }
    @Test
    public void testRemoveAttrezzoPresente() {
        atrio.addAttrezzo(osso);
        Attrezzo rimosso = atrio.removeAttrezzo("osso");
        assertEquals(osso, rimosso);
        assertFalse(atrio.hasAttrezzo("osso"));
    }

    @Test
    public void testRemoveAttrezzoAssente() {
        assertNull(atrio.removeAttrezzo("spada"));
    }
}