/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestione;

import java.util.Random;
import modello.SquadraAvversaria;

/**
 *
 * @author dange
 */
public class MotorePartita {   //Calcola la probabilità di vittoria (tra 5% e 95%) e decide il risultato della partita

    private final Random random = new Random();

    // calcola la percentuale di vittoria sempre tra 5 e 95
    public int calcolaProbabilitaVittoria(int forzaSquadra, SquadraAvversaria avversario) {
        int differenza = forzaSquadra - avversario.getPuntiDifficolta();
        int prob = 50 + (differenza / 2);

        if (prob < 5) {
            return 5;
        }
        if (prob > 95) {
            return 95;
        }
        return prob;
    }

    // simula la partita e restituisce il messaggio finale
    public String giocaPartita(GestoreRosa rosa, SquadraAvversaria avversario) {
        if (!rosa.squadraPronta()) {
            return "prima schierare 11 titolari";
        }

        int forza = rosa.calcolaForzaTotale();
        int prob = calcolaProbabilitaVittoria(forza, avversario);
        int tiro = random.nextInt(100) + 1;

        if (tiro <= prob) {
            // genera un punteggio a favore
            int golAvversario = random.nextInt(3); // da 0 a 2 gol
            int golNoi = golAvversario + random.nextInt(3) + 1; // almeno 1 gol in piu

            int premio = avversario.getPremioCrediti();
            rosa.aggiungiPremio(premio);
            return "VITTORIA " + golNoi + "-" + golAvversario + " contro " + avversario.getNome()
                    + " (Probabilità: " + prob + "%) +" + premio + " crediti";
        } else {
            // genera un punteggio a sfavore 
            int golNoi = random.nextInt(3); // da 0 a 2 gol
            int golAvversario = golNoi + random.nextInt(3) + 1; // almeno 1 gol in piu

            return "SCONFITTA " + golNoi + "-" + golAvversario + " contro " + avversario.getNome()
                    + " (Probabilità: " + prob + "%).";
        }
    }
}
