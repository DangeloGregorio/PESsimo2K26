/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dati;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import modello.*;
/**
 *
 * @author dange
 */
// legge i file json dal computer e li passa al convertitore
public class CaricatoreLocaleJson implements SorgenteDati {

    @Override
    public List<Giocatore> caricaGiocatori() throws Exception {
        String json = Files.readString(Path.of("data/giocatori.json"));
        return ConvertitoreJson.leggiGiocatori(json);
    }

    @Override
    public List<SquadraAvversaria> caricaAvversari() throws Exception {
        String json = Files.readString(Path.of("data/avversari.json"));
        return ConvertitoreJson.leggiAvversari(json);
    }
}
