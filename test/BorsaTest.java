import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;

public class BorsaTest {

    private Borsa borsa;
    private Attrezzo osso;
    private Attrezzo lanterna;

    @Before
    public void setUp() {
        borsa = new Borsa();
        osso = new Attrezzo("osso", 1);
        lanterna = new Attrezzo("lanterna", 3);
    }

    @Test
    public void testBorsaVuotaPesoZero() {
        assertEquals(0, borsa.getPeso());
    }

    @Test
    public void testAddAttrezzo() {
        borsa.addAttrezzo(osso);
        assertTrue(borsa.hasAttrezzo("osso"));
    }

    @Test
    public void testGetPesoDopoInserimento() {
        borsa.addAttrezzo(osso);
        borsa.addAttrezzo(lanterna);
        assertEquals(4, borsa.getPeso());
    }

    @Test
    public void testGetAttrezzoPresente() {
        borsa.addAttrezzo(osso);
        assertEquals(osso, borsa.getAttrezzo("osso"));
    }

    @Test
    public void testRemoveAttrezzo() {
        borsa.addAttrezzo(osso);
        Attrezzo rimosso = borsa.removeAttrezzo("osso");
        assertEquals(osso, rimosso);
        assertFalse(borsa.hasAttrezzo("osso"));
    }
}