package org.example;

import java.util.AbstractMap;
import java.util.Map;

// κλάση υλικών
public class Yliko {

    private String onoma;
    private Double posothta;  // Αν η ποσότητα είναι null, θα σημαίνει ότι δεν έχουμε ποσότητα
    private monades monada;   // Αν η μονάδα είναι null, θα σημαίνει ότι δεν έχουμε μονάδα

    public enum monades {kilo, litro, temaxio, preza, koutaliaSoupas, koutaliaGlykou}

    // constructor
    public Yliko(String onoma, Double posothta, String monada) {
        this.onoma = onoma;
        Map.Entry<Double, monades> temp = metatropes(posothta, monada);
        this.posothta = temp.getKey() != null ? temp.getKey() : 0.0; // Αν η ποσότητα είναι null, ορίζουμε 0
        this.monada = temp.getValue(); // Μπορεί να είναι null αν δεν δίνεται μονάδα
    }

    // setters και getters
    public String getOnoma() {
        return onoma;
    }

    public void setOnoma(String onoma) {
        this.onoma = onoma;
    }

    public Double getPosothta() {
        return posothta;
    }

    public void setPosothta(Double posothta) {
        this.posothta = posothta;
    }

    public String getMonada() {
        return monada != null ? monada.toString() : "";  // Αν δεν υπάρχει μονάδα, επιστρέφουμε κενό
    }

    public void setMonada(String monada) {
        this.monada = (monada != null && !monada.isEmpty()) ? monades.valueOf(monada) : null;
    }

    // μετατροπή μονάδων μέτρησης
    private static Map.Entry<Double, monades> metatropes(Double posothta, String monada) {
        monades mn = null;

        if (monada == null || monada.isEmpty()) {
            mn = null; // Αν δεν υπάρχει μονάδα, αφήνουμε το mn ως null
            return new AbstractMap.SimpleEntry<>(posothta, mn);
        }

        switch (monada) {
            case "kg" -> mn = monades.kilo;
            case "gr" -> {
                mn = monades.kilo;
                posothta = posothta / 1000;
            }
            case "L" -> mn = monades.litro;
            case "ml" -> {
                mn = monades.litro;
                posothta = posothta / 1000;
            }
            case " " -> mn = monades.temaxio;
            case "pinch" -> mn = monades.preza;
            case "tablespoon" -> mn = monades.koutaliaSoupas;
            case "tablespoons" -> mn = monades.koutaliaSoupas;
            case "teaspoon" -> mn = monades.koutaliaGlykou;
            case "teaspoons" -> mn = monades.koutaliaGlykou;
        }

        return new AbstractMap.SimpleEntry<>(posothta, mn);
    }

    @Override
    public String toString() {
        if (posothta == -1.0) {
            return onoma + ": kataVoulhsh";
        }
        return onoma + ": " + posothta + (monada != null ? " " + monada : "");
    }
}
