package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;

public class DiaDia {

    static final private String[] elencoComandi = {"vai", "aiuto", "fine", "prendi", "posa"};
    private Partita partita;
    private IOConsole io;

    public DiaDia(IOConsole io) {
        this.partita = new Partita();
        this.io = io;
    }

    public void gioca() {
        String istruzione;
        io.mostraMessaggio("Ti trovi nell'Universita', ma oggi e' diversa dal solito...");
        io.mostraMessaggio("Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?");
        io.mostraMessaggio("I locali sono popolati da strani personaggi, alcuni amici, altri... chissa!");
        io.mostraMessaggio("Ci sono attrezzi che potrebbero servirti nell'impresa:");
        io.mostraMessaggio("puoi raccoglierli, usarli, posarli quando ti sembrano inutili");
        io.mostraMessaggio("");
        io.mostraMessaggio(this.partita.getStanzaCorrente().toString());
        io.mostraMessaggio("CFU: " + this.partita.getCfu());

        do {
            io.mostraMessaggio("> ");
            istruzione = io.leggiRiga();
        } while (!processaIstruzione(istruzione));
    }

    private boolean processaIstruzione(String istruzione) {
        Comando comandoDaEseguire = new Comando(istruzione);

        if (comandoDaEseguire.getNome().equals("fine")) {
            this.fine();
            return true;
        } else if (comandoDaEseguire.getNome().equals("vai")) {
            this.vai(comandoDaEseguire.getParametro());
        } else if (comandoDaEseguire.getNome().equals("aiuto")) {
            this.aiuto();
        } else if (comandoDaEseguire.getNome().equals("prendi")) {
            this.prendi(comandoDaEseguire.getParametro());
        } else if (comandoDaEseguire.getNome().equals("posa")) {
            this.posa(comandoDaEseguire.getParametro());
        } else {
            io.mostraMessaggio("Comando sconosciuto");
        }

        if (this.partita.vinta()) {
            io.mostraMessaggio("Hai vinto!");
            return true;
        } else if (this.partita.isFinita()) {
            io.mostraMessaggio("Hai esaurito i CFU...");
            return true;
        } else {
            return false;
        }
    }

    private void aiuto() {
        String messaggio = "";
        for (int i = 0; i < elencoComandi.length; i++) {
            messaggio += elencoComandi[i] + "  ";
        }
        io.mostraMessaggio(messaggio);
    }

    private void vai(String direzione) {
        if (direzione == null) {
            io.mostraMessaggio("Dove vuoi andare?");
            return;
        }

        Stanza prossimaStanza = this.partita.getStanzaCorrente().getStanzaAdiacente(direzione);

        if (prossimaStanza == null) {
            io.mostraMessaggio("Direzione inesistente");
            return;
        }

        this.partita.setStanzaCorrente(prossimaStanza);

        int cfu = this.partita.getCfu();
        this.partita.setCfu(cfu - 1);

        io.mostraMessaggio(this.partita.getStanzaCorrente().toString());
        io.mostraMessaggio("CFU: " + this.partita.getCfu());
    }

    private void prendi(String nomeAttrezzo) {
        if (nomeAttrezzo == null) {
            io.mostraMessaggio("Cosa vuoi prendere?");
            return;
        }

        Stanza stanzaCorrente = this.partita.getStanzaCorrente();
        Attrezzo attrezzo = stanzaCorrente.getAttrezzo(nomeAttrezzo);

        if (attrezzo == null) {
            io.mostraMessaggio("Attrezzo non presente nella stanza.");
            return;
        }

        boolean aggiunto = this.partita.getGiocatore().getBorsa().addAttrezzo(attrezzo);

        if (aggiunto) {
            stanzaCorrente.removeAttrezzo(nomeAttrezzo);
            io.mostraMessaggio("Hai preso: " + nomeAttrezzo);
        } else {
            io.mostraMessaggio("Non puoi prendere l'attrezzo: borsa piena o peso eccessivo.");
        }
    }

    private void posa(String nomeAttrezzo) {
        if (nomeAttrezzo == null) {
            io.mostraMessaggio("Cosa vuoi posare?");
            return;
        }

        Borsa borsa = this.partita.getGiocatore().getBorsa();
        Attrezzo attrezzo = borsa.getAttrezzo(nomeAttrezzo);

        if (attrezzo == null) {
            io.mostraMessaggio("Non hai questo attrezzo nella borsa.");
            return;
        }

        Stanza stanzaCorrente = this.partita.getStanzaCorrente();
        boolean aggiunto = stanzaCorrente.addAttrezzo(attrezzo);

        if (aggiunto) {
            borsa.removeAttrezzo(nomeAttrezzo);
            io.mostraMessaggio("Hai posato: " + nomeAttrezzo);
        } else {
            io.mostraMessaggio("Non puoi posare l'attrezzo nella stanza.");
        }
    }

    private void fine() {
        io.mostraMessaggio("Grazie di aver giocato!");
        this.partita.setFinita();
    }

    public static void main(String[] args) {
        IOConsole io = new IOConsole();
        DiaDia gioco = new DiaDia(io);
        gioco.gioca();
    }
}