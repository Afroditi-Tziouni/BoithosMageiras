package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;


public class Syntagh {

    private List<Yliko> ylika = new ArrayList<>();
    private List<Skevos> skevi  = new ArrayList<>();
    private List<Xronos> xronoi= new ArrayList<>();
    private double posothta = -1;
    private String vhmata;

    public Syntagh(List<Yliko> ylika, List<Skevos> skevi, List<Xronos> xronoi, double posothta, String vhmata) {
        this.ylika = synolikaYlika(ylika);
        this.skevi = skevi;
        this.xronoi = xronoi;
        this.vhmata = vhmata;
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

    // Μέθοδος για την εκτύπωση υλικών
    //Εμφανίζει συγκεντρωτικά όλα τα υλικά που θα χρειαστούν
    //στην συνταγή, και τις συνολικές ποσότητες που χρειάζονται
    //ανά υλικό. Αν, για παράδειγμα, δύο διαφορετικά βήματα
    //της συνταγής χρειάζονται από 2 αυγά η συγκεντρωτική
    //λίστα θα πρέπει να αναφέρει 4 αυγά

    public void ektupwshYlikwn(double num) {
        for (Yliko y : ylika) {
            if (y.getPosothta() == 0) {
                // Αν η ποσότητα είναι 0, εκτύπωσε μόνο το όνομα
                System.out.println(y.getOnoma());
            } else {
                // Αν υπάρχει ποσότητα, πολλαπλασίασέ την με το num και εκτύπωσε
                double posothtaGiaEktypwsh = y.getPosothta() * num;
                System.out.println(y.getOnoma() + ": " + posothtaGiaEktypwsh + " " + y.getMonada());
            }
        }
    }

    public void ektupwshSkevi(){

        for(Skevos skevos :skevi){
            System.out.println(skevos.getOnoma());
        }


    }

    public void ektupwshXronoi(){

        double sum = 0;

        for (Xronos xronos : xronoi) {
            sum += xronos.getPosothta(); // Παίρνουμε την ποσότητα χρόνου (σε λεπτά)
        }

        // Εκτυπώνουμε το συνολικό χρόνο
        System.out.println("Total time: " + sum + " minutes");

    }

    public void ektupwshVhmata(){

        System.out.println(vhmata);

    }

    public double getPosothta() {
        return posothta;
    }

    public void setPosothta(double posothta) {
        this.posothta = posothta;
    }
}