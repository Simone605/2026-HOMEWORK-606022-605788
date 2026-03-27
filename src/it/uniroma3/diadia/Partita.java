package it.uniroma3.diadia;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

/**
 * Questa classe modella una partita del gioco
 *
 * @author  docente di POO
 * @see Stanza
 * @version base
 */

public class Partita {

    static final private int CFU_INIZIALI = 20;

    private Labirinto labirinto;
    private Stanza stanzaCorrente;
    private Stanza stanzaVincente;
    private boolean finita;
    private Giocatore giocatore;

    public Partita() {
        this.labirinto = new Labirinto();
        this.stanzaCorrente = this.labirinto.getStanzaIniziale();
        this.stanzaVincente = this.labirinto.getStanzaFinale();
        this.giocatore = new Giocatore();
        this.giocatore.setCfu(CFU_INIZIALI);
        this.finita = false;
    }

    public Stanza getStanzaCorrente() {
        return this.stanzaCorrente;
    }

    public void setStanzaCorrente(Stanza stanzaCorrente) {
        this.stanzaCorrente = stanzaCorrente;
    }

    public Stanza getStanzaVincente() {
        return this.stanzaVincente;
    }

    public int getCfu() {
        return this.giocatore.getCfu();
    }

    public void setCfu(int cfu) {
        this.giocatore.setCfu(cfu);
    }

    public Giocatore getGiocatore() {
        return this.giocatore;
    }

    public boolean vinta() {
        return this.stanzaCorrente == this.stanzaVincente;
    }

    public boolean isFinita() {
        return this.finita || this.vinta() || this.getCfu() == 0;
    }

    public void setFinita() {
        this.finita = true;
    }
}