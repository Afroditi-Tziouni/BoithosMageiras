package org.example;

import java.util.*;


public class Syntagh {

    private List<Yliko> ylika = new ArrayList<>();
    private List<Skevos> skevi  = new ArrayList<>();
    private List<Xronos> xronoi= new ArrayList<>();
    private double posothta = -1;
    private String vhmata;
    private String onoma;

    public Syntagh(List<Yliko> ylika, List<Skevos> skevi, List<Xronos> xronoi, double posothta, String vhmata, String onoma) {
        this.ylika = synolikaYlika(ylika);
        this.skevi = skevi;
        this.xronoi = xronoi;
        this.vhmata = vhmata;
        this.onoma = onoma;
    }

    public List<Yliko> getYlika() {
        return ylika;
    }

    public List<Skevos> getSkevi() {
        return skevi;
    }

    public List<Xronos> getXronoi() {
        return xronoi;
    }

    public String getVhmata() {
        return vhmata;
    }

    public void setVhmata(String vhmata) {
        this.vhmata = vhmata;
    }

    public void setYlika(List<Yliko> ylika) {
        this.ylika = ylika;
    }

    public void setSkevi(List<Skevos> skevi) {
        this.skevi = skevi;
    }

    public void setXronoi(List<Xronos> xronoi) {
        this.xronoi = xronoi;
    }

    private static List<Yliko> synolikaYlika (List<Yliko> ylika) {

        return ylika;

    }

    // Getter για το όνομα
    public String getOnoma() {
        return onoma;
    }

    // Υλοποίηση του toString()
    @Override
    public String toString() {
        return onoma; // Επιστρέφει το όνομα της συνταγής
    }

    // Μέθοδος για την εκτύπωση υλικών
    //Εμφανίζει συγκεντρωτικά όλα τα υλικά που θα χρειαστούν
    //στην συνταγή, και τις συνολικές ποσότητες που χρειάζονται
    //ανά υλικό. Αν, για παράδειγμα, δύο διαφορετικά βήματα
    //της συνταγής χρειάζονται από 2 αυγά η συγκεντρωτική
    //λίστα θα πρέπει να αναφέρει 4 αυγά

    public String ektupwshYlikwn(double num) {
        StringBuilder ingredients = new StringBuilder();

        for (Yliko y : ylika) {
            if (y.getPosothta() == 0) {
                // Αν η ποσότητα είναι 0, εκτύπωσε μόνο το όνομα
                ingredients.append(y.getOnoma()).append("\n");
            } else {
                // Αν υπάρχει ποσότητα, πολλαπλασίασέ την με το num και εκτύπωσε
                double posothtaGiaEktypwsh = y.getPosothta() * num;
                ingredients.append(y.getOnoma()).append(": ").append(posothtaGiaEktypwsh)
                        .append(" ").append(y.getMonada()).append("\n");
            }
        }
        return ingredients.toString();
    }


    public String ektupwshSkevi() {
        StringBuilder skeviList = new StringBuilder();

        for (Skevos skevos : skevi) {
            skeviList.append(skevos.getOnoma()).append("\n");
        }

        return skeviList.toString();
    }


    public String ektupwshXronoi() {
        double sum = 0;

        for (Xronos xronos : xronoi) {
            sum += xronos.getPosothta(); // Παίρνουμε την ποσότητα χρόνου (σε λεπτά)
        }

        return "Total time: " + sum + " minutes\n";
    }


    public String ektupwshVhmata() {
        return vhmata;  // Εμφανίζουμε το κείμενο ως έχει
    }

    public double getPosothta() {
        return posothta;
    }

    public void setPosothta(double posothta) {
        this.posothta = posothta;
    }
}