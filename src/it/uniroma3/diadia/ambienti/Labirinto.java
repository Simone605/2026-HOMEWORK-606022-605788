package it.uniroma3.diadia.ambienti;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Labirinto {

	    private Stanza stanzaIniziale;
	    private Stanza stanzaFinale;

	    public Labirinto() {
	        this.creaStanze();
	    }

	    private void creaStanze() {
	        Attrezzo lanterna = new Attrezzo("lanterna",3);
	        Attrezzo osso = new Attrezzo("osso",1);

	        Stanza atrio = new Stanza("Atrio");
	        Stanza aulaN11 = new Stanza("Aula N11");
	        Stanza aulaN10 = new Stanza("Aula N10");
	        Stanza laboratorioCampus = new Stanza("Laboratorio Campus");
	        Stanza biblioteca = new Stanza("Biblioteca");

	        atrio.impostaStanzaAdiacente("nord", biblioteca);
	        atrio.impostaStanzaAdiacente("est", aulaN11);
	        atrio.impostaStanzaAdiacente("sud", aulaN10);
	        atrio.impostaStanzaAdiacente("ovest", laboratorioCampus);

	        aulaN11.impostaStanzaAdiacente("est", laboratorioCampus);
	        aulaN11.impostaStanzaAdiacente("ovest", atrio);

	        aulaN10.impostaStanzaAdiacente("nord", atrio);
	        aulaN10.impostaStanzaAdiacente("est", aulaN11);
	        aulaN10.impostaStanzaAdiacente("ovest", laboratorioCampus);

	        laboratorioCampus.impostaStanzaAdiacente("est", atrio);
	        laboratorioCampus.impostaStanzaAdiacente("ovest", biblioteca);

	        biblioteca.impostaStanzaAdiacente("sud", atrio);
	        biblioteca.impostaStanzaAdiacente("est", laboratorioCampus);

	        aulaN10.addAttrezzo(lanterna);
	        atrio.addAttrezzo(osso);

	        this.stanzaIniziale = atrio;
	        this.stanzaFinale = biblioteca;
	    }

	    public Stanza getStanzaIniziale() {
	        return stanzaIniziale;
	    }

	    public Stanza getStanzaFinale() {
	        return stanzaFinale;
	    }
	}
