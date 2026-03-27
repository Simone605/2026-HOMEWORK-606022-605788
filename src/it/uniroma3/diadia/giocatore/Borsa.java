package it.uniroma3.diadia.giocatore;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Borsa {

    private final static int DEFAULT_PESO_MAX_BORSA = 10;
    private int pesoMax;
    private Attrezzo[] attrezzi;
    private int numeroAttrezzi;

    public Borsa() {
        this(DEFAULT_PESO_MAX_BORSA);
    }

    public Borsa(int pesoMax) {
        this.pesoMax = pesoMax;
        this.attrezzi = new Attrezzo[10];
        this.numeroAttrezzi = 0;
    }

    public boolean addAttrezzo(Attrezzo attrezzo) {
        if (this.numeroAttrezzi == 10)
            return false;
        if (this.getPeso() + attrezzo.getPeso() > this.pesoMax)
            return false;

        this.attrezzi[this.numeroAttrezzi] = attrezzo;
        this.numeroAttrezzi++;
        return true;
    }

    public int getPeso() {
        int peso = 0;
        for (int i = 0; i < this.numeroAttrezzi; i++) {
            peso += this.attrezzi[i].getPeso();
        }
        return peso;
    }

    public Attrezzo getAttrezzo(String nomeAttrezzo) {
        for (int i = 0; i < this.numeroAttrezzi; i++) {
            if (this.attrezzi[i].getNome().equals(nomeAttrezzo))
                return this.attrezzi[i];
        }
        return null;
    }

    public boolean hasAttrezzo(String nomeAttrezzo) {
        return this.getAttrezzo(nomeAttrezzo) != null;
    }

    public Attrezzo removeAttrezzo(String nomeAttrezzo) {
        for (int i = 0; i < this.numeroAttrezzi; i++) {
            if (this.attrezzi[i].getNome().equals(nomeAttrezzo)) {
                Attrezzo rimosso = this.attrezzi[i];

                for (int j = i; j < this.numeroAttrezzi - 1; j++) {
                    this.attrezzi[j] = this.attrezzi[j + 1];
                }

                this.attrezzi[this.numeroAttrezzi - 1] = null;
                this.numeroAttrezzi--;

                return rimosso;
            }
        }
        return null;
    }
}