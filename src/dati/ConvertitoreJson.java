/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dati;

import com.google.gson.*;
import java.util.*;
import modello.*;

/**
 *
 * @author dange
 */
public class ConvertitoreJson {

    // trasforma il testo json in una lista di giocatori
    public static List<Giocatore> leggiGiocatori(String json) {
        List<Giocatore> lista = new ArrayList<>();

        JsonArray array = JsonParser.parseString(json).getAsJsonObject().getAsJsonArray("player"); // apre il json e prende la lista chiamata player
        if (array == null) {
            return lista;
        }

        for (JsonElement e : array) {
            JsonObject obj = e.getAsJsonObject();

            // legge i dati testuali dal json
            String id = testo(obj, "idPlayer", "0");
            String nome = testo(obj, "strPlayer", "Sconosciuto");
            String squadra = testo(obj, "strTeam", "Premier League");
            String pos = testo(obj, "strPosition", "Midfield");
            String nascita = testo(obj, "dateBorn", "");
            String foto = testo(obj, "strCutout", "");
            String signing = testo(obj, "strSigning", "");

            // traduce il ruolo e calcola forza e prezzo fissi
            Ruolo ruolo = traduciRuolo(pos);
            int forza = calcolaForza(nascita, foto, signing);
            int prezzo = calcolaPrezzo(forza, ruolo);

            lista.add(new Giocatore(id, nome, ruolo, squadra, prezzo, forza, foto));
        }
        return lista;
    }

    // trasforma il testo json in una lista di squadre avversarie
    public static List<SquadraAvversaria> leggiAvversari(String json) {
        List<SquadraAvversaria> lista = new ArrayList<>();
        
        
        JsonArray array = JsonParser.parseString(json).getAsJsonObject().getAsJsonArray("teams"); // apre il json e prende la lista chiamata teams
        if (array == null) {
            return lista;
        }

        int difficolta = 860;
        for (JsonElement e : array) {
            JsonObject obj = e.getAsJsonObject();

            String id = testo(obj, "idTeam", "0");
            String nome = testo(obj, "strTeam", "Squadra");
            String stadio = testo(obj, "strStadium", "Stadio");
            
            // calcola il premio in base alla difficolta della squadra
            int premio = (difficolta - 800) / 2;

            lista.add(new SquadraAvversaria(id, nome, stadio, difficolta, premio));
            difficolta += 20;
        }
        
        return lista;
    }

    // calcola la forza da 75 a 93 usando eta foto e trasferimento
    private static int calcolaForza(String nascita, String foto, String signing) {
        int forza = 75;
        if (nascita.length() >= 4) {
            int eta = 2026 - Integer.parseInt(nascita.substring(0, 4));
            if (eta >= 24 && eta <= 29) {
                forza += 7;
            } else if (eta >= 20 && eta <= 33) {
                forza += 4;
            }
        }
        if (!foto.isEmpty()) {
            forza += 6;
        }
        if (!signing.isEmpty()) {
            forza += 5;
        }
        return Math.min(93, forza);
    }

    // calcola il prezzo aggiungendo un extra per attaccanti e centrocampisti
    private static int calcolaPrezzo(int forza, Ruolo ruolo) {
        int base = (forza - 65) * 2;
        if (ruolo == Ruolo.ATT) {
            return base + 12;
        }
        if (ruolo == Ruolo.CEN) {
            return base + 6;
        }
        return base;
    }

    // traduce il ruolo inglese nel ruolo del gioco
    private static Ruolo traduciRuolo(String pos) {
        String p = pos.toLowerCase();
        if (p.contains("goalkeeper")) {
            return Ruolo.POR;
        }
        if (p.contains("back") || p.contains("defender")) {
            return Ruolo.DIF;
        }
        if (p.contains("midfield")) {
            return Ruolo.CEN;
        }
        return Ruolo.ATT;
    }

    // legge un campo dal json senza dare errore se manca o e vuoto
    private static String testo(JsonObject obj, String campo, String def) {
        if (obj.has(campo) && !obj.get(campo).isJsonNull()) {
            return obj.get(campo).getAsString();
        }
        return def;
    }
}
