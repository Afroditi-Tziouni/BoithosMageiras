package org.example;

import gr.hua.dit.oop2.countdown.CountdownFactory;
import gr.hua.dit.oop2.countdown.Countdown;
import gr.hua.dit.oop2.countdown.Notifier;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.io.File;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Δημιουργία παραθύρου
            JFrame frame = new JFrame("Boithos Mageiras");

            // Κλείσιμο παραθύρου όταν πατηθεί το "X"
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setSize(800, 600);
            frame.setLayout(new BorderLayout());

            // Κεντρικό panel
            JPanel mainPanel = new JPanel(new BorderLayout());

            // Λίστα συνταγών
            DefaultListModel<Syntagh> recipeListModel = new DefaultListModel<>();
            JList<Syntagh> recipeList = new JList<>(recipeListModel);
            JScrollPane scrollPane = new JScrollPane(recipeList);
            mainPanel.add(scrollPane, BorderLayout.CENTER); // Προσθήκη της λίστας στο κεντρικό panel

            // Κουμπιά
            JPanel buttonPanel = new JPanel();
            JButton loadRecipesButton = new JButton("Load Recipes");
            JButton viewRecipeButton = new JButton("View Recipe");
            JButton executeRecipeButton = new JButton("Execute Recipe");
            JButton makeShoppingListButton = new JButton("Make Shopping List");

            buttonPanel.add(loadRecipesButton);
            buttonPanel.add(viewRecipeButton);
            buttonPanel.add(executeRecipeButton);
            buttonPanel.add(makeShoppingListButton);

            // Προσθήκη του panel με τα κουμπιά στο κάτω μέρος
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);

            frame.add(mainPanel);

            // αρχικοποιήσεις
            List<Syntagh> syntages = new ArrayList<>();
            DiavasmaArxeiou diavasma = new DiavasmaArxeiou();

            // Λειτουργίες κουμπιών
            loadRecipesButton.addActionListener(e -> {
                JFileChooser fileChooser = new JFileChooser(); // Δημιουργία του file chooser για την επιλογή αρχείων
                fileChooser.setMultiSelectionEnabled(true);
                int result = fileChooser.showOpenDialog(frame);// Άνοιγμα του παραθύρου επιλογής αρχείων

                if (result == JFileChooser.APPROVE_OPTION) {
                    File[] files = fileChooser.getSelectedFiles();
                    for (File file : files) {
                        try {

                            // Ανάγνωση της συνταγής από το αρχείο και προσθήκη στη λίστα
                            Syntagh syntagh = diavasma.diabasmaArxeiou(file.getAbsolutePath(), null, false);

                            if (syntagh != null) {

                                syntages.add(syntagh);
                                recipeListModel.addElement(syntagh);// Εμφάνιση της συνταγής στην GUI

                            } else {
                                JOptionPane.showMessageDialog(frame, "Failed to load recipe: " + file.getName());
                            }
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(frame, "Error reading file: " + file.getName());
                        }
                    }
                }
            });

            // Λειτουργία του κουμπιού "View Recipe" για εμφάνιση λεπτομερειών συνταγής
            viewRecipeButton.addActionListener(e -> {
                Syntagh selectedRecipe = recipeList.getSelectedValue();
                if (selectedRecipe == null) {

                    // Μήνυμα αν δεν έχει επιλεγεί συνταγή

                    JOptionPane.showMessageDialog(frame, "Please select a recipe first.");
                    return;
                }

                StringBuilder recipeDetails = new StringBuilder();
                recipeDetails.append("Recipe Name: ").append(selectedRecipe.getOnoma()).append("\n\n");
                recipeDetails.append("Ingredients:\n").append(selectedRecipe.ektupwshYlikwn(1)).append("\n");
                recipeDetails.append("Cookware:\n").append(selectedRecipe.ektupwshSkevi()).append("\n");
                recipeDetails.append(selectedRecipe.ektupwshXronoi()).append("\n\n");
                recipeDetails.append("Steps:\n").append(selectedRecipe.ektupwshVhmata());

                JTextArea textArea = new JTextArea(recipeDetails.toString());
                textArea.setEditable(false);
                JScrollPane scrollPane1 = new JScrollPane(textArea);

                JOptionPane.showMessageDialog(frame, scrollPane1, "Recipe Details", JOptionPane.INFORMATION_MESSAGE);
            });

            // Λειτουργία του κουμπιού "Execute Recipe" για εκτέλεση της συνταγής
            executeRecipeButton.addActionListener(e -> {
                Syntagh selectedRecipe = recipeList.getSelectedValue();
                if (selectedRecipe == null) {

                    // Μήνυμα αν δεν έχει επιλεγεί συνταγή

                    JOptionPane.showMessageDialog(frame, "Please select a recipe first.");
                    return;
                }

                // Διαχωρισμός των βημάτων της συνταγής
                String[] steps = selectedRecipe.getVhmata().split("\n");

                // Εκτέλεση των βημάτων
                for (int i = 0; i < steps.length; i++) {
                    final int currentStepIndex = i;
                    final String stepDescription = steps[i].trim(); // Περιγραφή του τρέχοντος βήματος


                    if (stepDescription.isEmpty()) {
                        continue; // Παράκαμψη κενών βημάτων
                    }

                    // Εμφάνιση βηματος Step 1:....
                    JPanel stepPanel = new JPanel(new BorderLayout());
                    JLabel stepLabel = new JLabel("Step " + (currentStepIndex + 1) + ": " + stepDescription);
                    stepLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    stepPanel.add(stepLabel, BorderLayout.CENTER);

                    // Δημιουργία των κουμπιών Next Step κ' Skip Countdown
                    JButton nextStepButton = new JButton("Next Step");
                    JButton skipCountdownButton = new JButton("Skip Countdown");
                    JPanel stepButtonPanel = new JPanel(new FlowLayout());
                    stepButtonPanel.add(nextStepButton);
                    stepButtonPanel.add(skipCountdownButton);
                    stepPanel.add(stepButtonPanel, BorderLayout.SOUTH);

                    JDialog stepDialog = new JDialog(frame, "Step " + (currentStepIndex + 1), true);
                    stepDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                    stepDialog.setSize(900, 300); // mεγεθος παραθύρου
                    stepDialog.setLocationRelativeTo(frame);
                    stepDialog.add(stepPanel);

                    // Αν το βήμα έχει χρονόμετρο
                    if (stepDescription.contains("~{")) {
                        try {
                            // Ανάκτηση του χρόνου σε λεπτά από το βήμα (π.χ. "~{5%}")
                            String timeString = stepDescription.split("~\\{")[1].split("%")[0].trim();
                            int timeInMinutes = Integer.parseInt(timeString);
                            long seconds = timeInMinutes * 60; // Μετατροπή σε δευτερόλεπτα

                            //Αντίστροφη μέτρηση
                            Countdown countdown = CountdownFactory.countdown("Step " + (currentStepIndex + 1), seconds);

                            // Δημιουργία ετικέτας για το χρονόμετρο
                            JLabel countdownLabel = new JLabel("Time Remaining: " + seconds + " seconds");
                            countdownLabel.setHorizontalAlignment(SwingConstants.CENTER);
                            stepPanel.add(countdownLabel, BorderLayout.NORTH);

                            countdown.start();

                            // Χρήση SwingWorker για να ενημερώνεται η αντίστροφη μέτρηση
                            SwingWorker<Void, Void> countdownWorker = new SwingWorker<Void, Void>() {

                                @Override
                                protected Void doInBackground() throws Exception {

                                    while (countdown.secondsRemaining() > 0) {
                                        countdownLabel.setText("Time Remaining: " + countdown.secondsRemaining() + " seconds");
                                        Thread.sleep(1000); // Ενημέρωση κάθε δευτερόλεπτο

                                    }
                                    return null;
                                }

                                @Override
                                protected void done() {
                                    countdownLabel.setText("Time's up! You can proceed.");
                                    nextStepButton.setEnabled(true); // Ενεργοποίηση του κουμπιού όταν τελειώσει η αντίστροφη μέτρηση
                                }
                            };

                            // Εκτέλεση του SwingWorker
                            countdownWorker.execute();

                            nextStepButton.setEnabled(false); // Απενεργοποίηση μέχρι να ολοκληρωθεί η αντίστροφη μέτρηση

                            // Προσθήκη δυνατότητας "Skip Countdown"
                            skipCountdownButton.addActionListener(skipEvent -> {
                                countdown.stop(); // Σταματάμε την αντίστροφη μέτρηση αν υπάρχει
                                nextStepButton.setEnabled(true); // Ενεργοποίηση του κουμπιού "Next Step"
                                countdownLabel.setText("Countdown skipped! You can proceed.");

                                // Εμφάνιση για 3 δευτερόλεπτα
                                Timer timer = new Timer(3000, evt -> countdownLabel.setText("You can proceed to the next step."));
                                timer.setRepeats(false); // Εκτέλεση μόνο μία φορά
                                timer.start();
                            });

                            nextStepButton.addActionListener(ev -> stepDialog.dispose());
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(frame, "Invalid time format in step: " + stepDescription, "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        // Αν δεν υπάρχει χρονόμετρο, ενεργοποιούμε κανονικά το κουμπί "Next Step"
                        skipCountdownButton.setEnabled(false); // Απενεργοποίηση του "Skip Countdown"
                        nextStepButton.addActionListener(ev -> stepDialog.dispose());
                    }

                    stepDialog.setVisible(true);
                }

                // Ενημέρωση όταν ολοκληρωθεί η συνταγή
                JOptionPane.showMessageDialog(frame, "Recipe execution complete!");
            });


            // Λειτουργία του κουμπιού "Make Shopping List" για δημιουργία λίστας αγορών
            makeShoppingListButton.addActionListener(e -> {
                Syntagh selectedRecipe = recipeList.getSelectedValue();
                if (selectedRecipe == null) {
                    JOptionPane.showMessageDialog(frame, "Please select a recipe first."); // Μήνυμα αν δεν έχει επιλεγεί συνταγή
                    return;
                }


                String ingredients = selectedRecipe.ektupwshYlikwn(1);
                JTextArea textArea = new JTextArea(ingredients);
                textArea.setEditable(false);
                JScrollPane scrollPane1 = new JScrollPane(textArea);

                // Εμφάνιση του παραθύρου με τη λίστα αγορών
                JOptionPane.showMessageDialog(frame, scrollPane1, "Shopping List", JOptionPane.INFORMATION_MESSAGE);
            });


            // Εμφάνιση του παραθύρου εφαρμογής
            frame.setVisible(true);


        });
    }
}
