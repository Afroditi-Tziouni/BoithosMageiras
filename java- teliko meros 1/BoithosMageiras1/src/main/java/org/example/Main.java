package org.example;

import java.io.*;
import java.util.*;

public class Main {

    // Δημόσια μεταβλητή listTrue
    static boolean listTrue = false;

    public static void main(String[] args) {

        DiavasmaArxeiou diavasma = new DiavasmaArxeiou();
        List<Syntagh> syntages = new ArrayList<>();

        // Έλεγχος ορισμάτων
        if (args.length == 0) {
            System.out.println("Please provide a .cook recipe file and the -list command in case you need the list of ingredients of the recipe(s).");
            return;
        }

        // Δημόσια μεταβλητή listTrue

        if (args[0].equals("-list")) {
            listTrue = true;
            if (args.length < 2) {
                System.out.println("Give one or more recipe files to display the shopping list.");
                return;
            }
        }

        // Ζητάμε τον αριθμό των ατόμων από τον χρήστη
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many servings do you want to cook? ");
        int num = scanner.nextInt();
        scanner.close();

        // Διαβάζουμε τα αρχεία συνταγών
        for (int i = (listTrue ? 1 : 0); i < args.length; i++) {
            String filePath = args[i];
            System.out.println("Reading the file: " + filePath);
            try {

                Syntagh syntagh = diavasma.diabasmaArxeiou(filePath, args, listTrue);

                if (!listTrue) {

                    System.out.println("Ingredients:\n");
                    syntagh.ektupwshYlikwn(num);
                    System.out.println("\n");

                    System.out.println("Utensils:\n");
                    syntagh.ektupwshSkevi();
                    System.out.println("\n");

                    syntagh.ektupwshXronoi();
                    System.out.println("\n");

                    System.out.println("Recipe steps:\n");
                    syntagh.ektupwshVhmata(); // Εκτύπωση των βημάτων
                    System.out.println("\n");

                }

                // Προσθήκη της συνταγής στη λίστα
                if (syntagh != null) {
                    syntages.add(syntagh);
                } else {
                    System.out.println("Failed to read the recipe file: " + filePath);
                    return;
                }


            } catch (Exception e) {
                System.err.println("Error reading the file " + filePath + ": " + e.getMessage());
                return;
            }
        }

        ektupwshListas(listTrue, num, syntages);

    }

     private static void ektupwshListas(boolean listTrue, int num, List<Syntagh> syntages){

        //εφόσον δώθηκε το -list ως όρισμα
        if (listTrue){

        if (syntages.isEmpty()) {
            System.out.println("Recipes could not be found.");
            return;
        }

        Map<String, Yliko> shoppingList = new HashMap<>();


        Syntagh syntagh = syntages.get(0);


        for (Yliko yliko : syntagh.getYlika()) {
            if (yliko.getPosothta() != 0.0) {

                // Ενημερώνουμε τη λίστα με την ποσότητα και την μονάδα μέτρησης
                shoppingList.merge(yliko.getOnoma(), yliko, (oldYliko, newYliko) -> {
                    oldYliko.setPosothta(oldYliko.getPosothta() + newYliko.getPosothta());
                    return oldYliko;
                });

            } else {

                // Εάν η ποσότητα είναι 0, κρατάμε το υλικό χωρίς ποσότητα και μονάδα μέτρησης
                shoppingList.putIfAbsent(yliko.getOnoma(), yliko);

            }
        }

                System.out.println("\n");
                System.out.println("Shopping list:");
                System.out.println("\n");

                for (Map.Entry<String, Yliko> entry : shoppingList.entrySet()) {
                    Yliko yliko = entry.getValue();
                    if (yliko.getPosothta() == 0) {
                        // Αν η ποσότητα είναι 0, εμφανίζεται μόνο το όνομα χωρίς ποσότητα και μονάδα
                        System.out.println(entry.getKey() + ":");
                    } else {

                        // Πολλαπλασιασμός της ποσότητας με τον αριθμό των μερίδων (num)
                        double updatedQuantity = yliko.getPosothta() * num;

                        // Αν η ποσότητα είναι έγκυρη, εμφανίζεται με ποσότητα και μονάδα
                        String quantity = String.format("%.3f", updatedQuantity);
                        String unit = (yliko.getMonada() != null && !yliko.getMonada().isEmpty()) ? yliko.getMonada() : "";
                        System.out.printf("%s: %s %s\n", entry.getKey(), quantity, unit);
                    }
                }

        }


     }

}
