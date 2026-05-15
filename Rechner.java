import javax.swing.*;
import java.awt.event.*;

public class Rechner {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                // Fenster erstellen
                JFrame fenster = new JFrame("Mini Rechner");
                fenster.setSize(300, 250);
                fenster.setLayout(null);
                fenster.setLocationRelativeTo(null);

                // Labels
                JLabel label1 = new JLabel("Erste Zahl:");
                label1.setBounds(20, 20, 100, 30);

                JLabel label2 = new JLabel("Zweite Zahl:");
                label2.setBounds(20, 60, 100, 30);

                JLabel ergebnisLabel = new JLabel("Ergebnis:");
                ergebnisLabel.setBounds(20, 100, 100, 30);

                // Textfelder
                JTextField zahl1 = new JTextField();
                zahl1.setBounds(120, 20, 120, 30);

                JTextField zahl2 = new JTextField();
                zahl2.setBounds(120, 60, 120, 30);

                JTextField ergebnis = new JTextField();
                ergebnis.setBounds(120, 100, 120, 30);

                // Buttons
                JButton plus = new JButton("+");
                plus.setBounds(20, 150, 50, 30);

                JButton minus = new JButton("-");
                minus.setBounds(80, 150, 50, 30);

                JButton mal = new JButton("*");
                mal.setBounds(140, 150, 50, 30);

                JButton geteilt = new JButton("/");
                geteilt.setBounds(200, 150, 50, 30);

                // Addition
                plus.addActionListener(e -> {
                    try {
                        double a = Double.parseDouble(zahl1.getText());
                        double b = Double.parseDouble(zahl2.getText());

                        ergebnis.setText(String.valueOf(a + b));

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(fenster,
                                "Bitte gültige Zahlen eingeben!");
                    }
                });

                // Subtraktion
                minus.addActionListener(e -> {
                    try {
                        double a = Double.parseDouble(zahl1.getText());
                        double b = Double.parseDouble(zahl2.getText());

                        ergebnis.setText(String.valueOf(a - b));

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(fenster,
                                "Bitte gültige Zahlen eingeben!");
                    }
                });

                // Multiplikation
                mal.addActionListener(e -> {
                    try {
                        double a = Double.parseDouble(zahl1.getText());
                        double b = Double.parseDouble(zahl2.getText());

                        ergebnis.setText(String.valueOf(a * b));

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(fenster,
                                "Bitte gültige Zahlen eingeben!");
                    }
                });

                // Division
                geteilt.addActionListener(e -> {
                    try {
                        double a = Double.parseDouble(zahl1.getText());
                        double b = Double.parseDouble(zahl2.getText());

                        if (b == 0) {
                            JOptionPane.showMessageDialog(fenster,
                                    "Division durch Null nicht möglich!");
                        } else {
                            ergebnis.setText(String.valueOf(a / b));
                        }

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(fenster,
                                "Bitte gültige Zahlen eingeben!");
                    }
                });

                // Komponenten hinzufügen
                fenster.add(label1);
                fenster.add(label2);
                fenster.add(ergebnisLabel);

                fenster.add(zahl1);
                fenster.add(zahl2);
                fenster.add(ergebnis);

                fenster.add(plus);
                fenster.add(minus);
                fenster.add(mal);
                fenster.add(geteilt);

                // Fenster anzeigen
                fenster.setVisible(true);
                fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            }
        });
    }
}