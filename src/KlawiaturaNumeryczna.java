import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Zadanie 3 – GridLayout: Klawiatura numeryczna
 * Napisz program KlawiaturaNumeryczna z układem GridLayout(4, 4). Program ma przypominać
 * klawiaturę kalkulatora:
 * • Dodaj 16 przycisków w układzie 4 × 4: cyfry i podstawowe znaki działań.
 * • Nad siatką dodaj pole tekstowe tylko do odczytu.
 * Po kliknięciu przycisku jego znak ma pojawić się w polu tekstowym. Nie trzeba wykonywać
 * obliczeń.
 */

public class KlawiaturaNumeryczna extends JFrame {
    private JButton button;
    private JLabel wynik;

    public KlawiaturaNumeryczna() {
        setTitle("Klawiatura numeryczna");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 400);
        setLocationRelativeTo(null);
        JPanel wynikPanel = new JPanel();
        wynik = new JLabel("---");
        wynikPanel.add(wynik);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };

        for (String label : buttons) {
            JButton button = new JButton(label);
            panel.add(button);
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //String text = button.getText();
                    wynik.setText("Naciśnięto: " + button.getText());
                }
            });
        }

        add(wynikPanel, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

    }

    public static void main(String[] args) {
        new KlawiaturaNumeryczna().setVisible(true);
    }
}
