import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.Partita;

public class PartitaTest {

    private Partita partita;

    @Before
    public void setUp() {
        partita = new Partita();
    }

    @Test
    public void testPartitaNonFinitaAllInizio() {
        assertFalse(partita.isFinita());
    }

    @Test
    public void testPartitaFinitaDopoSetFinita() {
        partita.setFinita();
        assertTrue(partita.isFinita());
    }

    @Test
    public void testPartitaFinitaQuandoCFUZero() {
        partita.setCfu(0);
        assertTrue(partita.isFinita());
    }

    @Test
    public void testPartitaNonVintaAllInizio() {
        assertFalse(partita.vinta());
    }

    @Test
    public void testPartitaVintaQuandoInStanzaVincente() {
        partita.setStanzaCorrente(partita.getStanzaVincente());
        assertTrue(partita.vinta());
    }
}