package org.example;

import java.io.*;
import java.util.*;
import java.util.regex.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;

public class DiavasmaArxeiou {
    public static List<Yliko> ylika = new ArrayList<>();
    public static List<Skevos> skevi = new ArrayList<>();
    private List<Xronos> xronoi = new ArrayList<>();
    StringBuilder vhmata = new StringBuilder();

    // Διαβάζει το αρχείο και δημιουργεί την συνταγή
    public Syntagh diabasmaArxeiou(String filePath, String[] args, Boolean listTrue ) {

        //αρχικοποίηση λιστών κάθε φορά που διαβάζεται μια συνταγή
        if (!listTrue) {
            //εάν έχει ζητηθεί λίστα με τα ψώνια η λίστα με τα υλικά ανανεώνεται κάθε φορά που διαβάζεται άλλη συνταγή

            ylika.clear();  // Καθαρίζει την static λίστα ylika

        }
        skevi.clear();  // Καθαρίζει την static λίστα skevi
        xronoi.clear(); // Καθαρίζει την non-static λίστα xronoi

        //αρχικοποίηση βημάτων κάθε συνταγής
        vhmata.setLength(0);

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filePath)) {

            //έλεγχος αν υπάρχει το file
            if (inputStream == null) {
                System.err.println("The file does not exist in the directory: " + filePath);
                return null;
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream))) {

                for (int i = (listTrue ? 1 : 0); i < args.length; i++) {

                    String line;
                    int stepNumber = 1; // Αρχικοποιούμε τον αριθμό του βήματος
                    while ((line = br.readLine()) != null) {
                        // Επεξεργασία κάθε γραμμής και αριθμοποίηση των βημάτων
                        if (!line.trim().isEmpty()) {

                            //προσθέτουμε τον αριθμό του βήματος πριν από την πρόταση μόνο μία φορά
                            vhmata.append(stepNumber).append(". ").append(line.trim()).append("\n");

                            //η μέθοδος με την οποία διαβάζονται τα υλικά, σκεύη κ' βήματα και προστίθονται στις λίστες
                            diavasmaGrammhs(line);

                            stepNumber++; // Αύξηση του αριθμού του βήματος

                        }
                    }
                }

            }

        } catch (IOException e) {

            //έλεγχος για το file
            System.err.println("Error reading file:" + e.getMessage());
            e.printStackTrace();

        }

        // Δημιουργία της συνταγής με τα δεδομένα που διαβάστηκαν
        return new Syntagh(ylika, skevi, xronoi, 1.0, vhmata.toString());
    }

    private void diavasmaGrammhs(String line) {

        // Λίστες για τα υλικά, τα σκεύη και τον χρόνο του βήματος
        List<Yliko> stepYlika = new ArrayList<>();
        List<Skevos> stepSkevi = new ArrayList<>();
        Xronos stepXronos = null;

        // Αν η γραμμή είναι κενή, παραλείπουμε το βήμα
        if (line.trim().isEmpty()) {
            return;
        }

        // Διαχωρισμός της πρότασης με βάση την τελεία και τα κενά
        String[] sentences = line.split("(?<=\\.)\\s+");

        for (String sentence : sentences) {
            if (!sentence.trim().isEmpty()) {

                // Αναγνώριση υλικών
                //Regular expression για τα σύμβολα -@ -{}
                Pattern ylikoPattern = Pattern.compile("@([a-zA-Z]+(?:\\s[a-zA-Z]+)*)?(?:\\{(\\d+\\.?\\d*)%?([a-zA-Z]*)\\})?");
                Matcher ylikoMatcher = ylikoPattern.matcher(sentence);

                while (ylikoMatcher.find()) {

                    String onoma = ylikoMatcher.group(1).trim();// όνομα υλικού
                    String posothtaStr = ylikoMatcher.group(2);  // Ποσότητα, αν υπάρχει
                    String monada = (ylikoMatcher.group(3) != null) ? ylikoMatcher.group(3).trim() : null; // Μονάδα, αν υπάρχει

                    // Αν δεν υπάρχει ποσότητα, την ορίζουμε ως 0
                    double posothta = (posothtaStr != null && !posothtaStr.isEmpty()) ? Double.parseDouble(posothtaStr.trim()) : 0.0;

                    // Προσθήκη του υλικού στη λίστα
                    Yliko neoYliko = new Yliko(onoma, posothta, monada);

                    // Έλεγχος αν το υλικό υπάρχει ήδη
                    boolean yparxei = false;

                    for (Yliko y : ylika) {

                        if (y.getOnoma().equalsIgnoreCase(onoma) && (y.getMonada() == null || y.getMonada().equalsIgnoreCase(monada))) {

                            if (posothta > 0) {

                                //σε περίπτωση που ένα υλικό αναφέρεται στην συνταγή πάνω απο μια φορά προστίθεται η ποσότητα του
                                y.setPosothta(y.getPosothta() + posothta);
                            }

                            yparxei = true;
                            break;

                        }

                    }

                    // Αν δεν υπάρχει ήδη, προστίθεται στη λίστα
                    if (!yparxei) {

                        ylika.add(neoYliko);

                    }
                }

                // Αναγνώριση σκευών
                Pattern singleWordSkevosPattern = Pattern.compile("#([a-zA-Z0-9-]+)(?=[\\s,\\.\\{]|$)");
                Pattern multiWordSkevosPattern = Pattern.compile("#([a-zA-Z0-9-]+(?: [a-zA-Z0-9-]+)*)\\{[^}]*\\}");

                // Αναγνώριση σκευών με πολλές λέξεις (πρώτα)
                Matcher multiWordSkevosMatcher = multiWordSkevosPattern.matcher(sentence);
                while (multiWordSkevosMatcher.find()) {

                    String onoma = multiWordSkevosMatcher.group(1).trim(); // Παίρνουμε το όνομα του σκεύους

                    if (onoma != null && !onoma.isEmpty()) {

                        boolean yparxei = skevi.stream().anyMatch(s -> s.getOnoma().equalsIgnoreCase(onoma));
                        if (!yparxei) {
                            skevi.add(new Skevos(onoma)); // Προσθήκη του σκεύους αφου ελέγχεται αν υπάρχει ήδη
                        }

                    }

                }

                // Αναγνώριση σκευών με μία λέξη
                Matcher singleWordSkevosMatcher = singleWordSkevosPattern.matcher(sentence);
                while (singleWordSkevosMatcher.find()) {
                    String onoma = singleWordSkevosMatcher.group(1).trim(); // Παίρνουμε το όνομα του σκεύους
                    boolean isRedundant = skevi.stream().anyMatch(s -> s.getOnoma().toLowerCase().startsWith(onoma.toLowerCase() + " "));

                    if (!isRedundant && onoma != null && !onoma.isEmpty()) {
                        boolean yparxei = skevi.stream().anyMatch(s -> s.getOnoma().equalsIgnoreCase(onoma));
                        if (!yparxei) {
                            skevi.add(new Skevos(onoma)); // Προσθήκη του σκεύους
                        }
                    }
                }

                // Εύρεση χρόνου
                Pattern xronosPattern = Pattern.compile("~\\{(\\d+)%([^\\}]+)\\}");
                Matcher xronosMatcher = xronosPattern.matcher(sentence);

                if (xronosMatcher.find()) {

                    double posothta = Double.parseDouble(xronosMatcher.group(1).trim());
                    String monada = xronosMatcher.group(2).trim();
                    stepXronos = new Xronos(posothta, monada);

                }

                // Προσθήκη στις κεντρικές λίστες
                ylika.addAll(stepYlika);
                skevi.addAll(stepSkevi);
                if (stepXronos != null) {
                    xronoi.add(stepXronos);
                }

            }
        }
    }

    // Επιστροφή υλικών της συνταγής
    public List<Yliko> getYlika() {
        return ylika;
    }

    // Επιστροφή σκευών της συνταγής
    public List<Skevos> getSkevi() {
        return skevi;
    }

    // Επιστροφή χρόνων της συνταγής
    public List<Xronos> getXronoi() {
        return xronoi;
    }
}

