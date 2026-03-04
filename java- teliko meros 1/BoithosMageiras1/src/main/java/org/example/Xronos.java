package org.example;

import java.util.AbstractMap;
import java.util.Map;

public class Xronos {

    private double posothta;
    private monades monada;
    public enum monades {lepta,wres,deyterolepta};

    public Xronos(double posothta, String monada) {

        Map.Entry<Double, monades> temp = metatropes(posothta, monada);
        this.posothta = temp.getKey();
        this.monada = temp.getValue();

    }

    public double getPosothta() {
        return posothta;
    }

    public monades getMonada() {
        return monada;
    }

    public void setPosothta(double posothta) {
        this.posothta = posothta;
    }

    public void setMonada(monades monada) {
        this.monada = monada;
    }

    private static Map.Entry<Double, monades> metatropes( double posothta, String monada) {

        monades mn = null;

        if (monada.equals("minutes")) {

            mn = monades.lepta;

        } else if (monada.equals("seconds")) {

            mn = monades.deyterolepta;
            posothta = posothta / 60;

        } else {

            mn = monades.wres;
            posothta = posothta * 60;

        }

        return new AbstractMap.SimpleEntry<> (posothta, mn){};

    }

}
