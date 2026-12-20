/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestione;

import java.util.ArrayList;
import java.util.List;
import modello.Giocatore;
import modello.Modulo;
import modello.Ruolo;

/**
 *
 * @author dange
 */
public class GestoreRosa {  //Gestisce i 500 crediti, il modulo scelto, gli 11 titolari e le 5 riserve in panchina.

    private int crediti = 500;
    private Modulo modulo = new Modulo("4-3-3");
    private List<Giocatore> titolari = new ArrayList<>();
    private List<Giocatore> panchina = new ArrayList<>();

    // compra un giocatore se ci sono crediti e posto libero
    public String compra(Giocatore g) {
        if (crediti < g.getPrezzo()) {
            return "crediti insufficienti";
        }
        if (titolari.contains(g) || panchina.contains(g)) {
            return "hai già questo giocatore";
        }

        // prima prova a metterlo tra i titolari in base al ruolo
        if (contaPerRuolo(g.getRuolo()) < modulo.getSlotPerRuolo(g.getRuolo())) {
            titolari.add(g);
            crediti -= g.getPrezzo();
            return "acquistato come titolare";
        }

        // se gli 11 titolari sono pieni lo mette in panchina fino a 5 riserve
        if (titolari.size() == 11 && panchina.size() < 5) {
            panchina.add(g);
            crediti -= g.getPrezzo();
            return "acquistato in panchina";
        }

        if (titolari.size() < 11) {
            return "posti esauriti per il ruolo " + g.getRuolo() + " nel modulo " + modulo.getNome();
        }
        return "rosa al completo (titolari + 5 riserve)";
    }

    // vende un giocatore e ridai indietro i suoi crediti
    public void vendi(Giocatore g) {
        if (titolari.remove(g) || panchina.remove(g)) {
            crediti += g.getPrezzo();
        }
    }

    // cambia modulo e sposta in panchina i titolari che non ci stanno piu
    public void cambiaModulo(String nuovoModulo) {
        this.modulo = new Modulo(nuovoModulo);
        List<Giocatore> validi = new ArrayList<>();

        for (Giocatore g : titolari) {
            int maxSlot = modulo.getSlotPerRuolo(g.getRuolo());
            int giaPresenti = contaInLista(validi, g.getRuolo());

            if (giaPresenti < maxSlot) {
                validi.add(g);
            } else {
                panchina.add(g);
            }
        }
        titolari = validi;
    }

    // somma la forza dei titolari piu il 15 percento della panchina
    public int calcolaForzaTotale() {
        int forzaTitolari = 0;
        for (Giocatore g : titolari) {
            forzaTitolari += g.getPuntiForza();
        }

        int forzaPanchina = 0;
        for (Giocatore g : panchina) {
            forzaPanchina += g.getPuntiForza();
        }

        int bonusPanchina = (int) Math.round(forzaPanchina * 0.15);
        return forzaTitolari + bonusPanchina;
    }

    private int contaPerRuolo(Ruolo r) {
        return contaInLista(titolari, r);
    }

    private int contaInLista(List<Giocatore> lista, Ruolo r) {
        int cont = 0;
        for (Giocatore g : lista) {
            if (g.getRuolo() == r) {
                cont++;
            }
        }
        return cont;
    }

    public int getCrediti() {
        return crediti;
    }

    public Modulo getModulo() {
        return modulo;
    }

    public List<Giocatore> getTitolari() {
        return titolari;
    }

    public List<Giocatore> getPanchina() {
        return panchina;
    }

    public boolean squadraPronta() {
        return titolari.size() == 11;
    }

    public void aggiungiPremio(int premio) {
        this.crediti += premio;
    }
}
