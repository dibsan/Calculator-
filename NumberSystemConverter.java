package com.mycompany.swinglearn;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class NumberSystemConverter extends JFrame implements ActionListener {

    private JTextField inputField, outputField;
    private JComboBox<String> fromCombo, toCombo;
    private JButton convertButton;

    private final String[] bases = { "Binary", "Decimal", "Octal", "Hexadecimal" };

    public NumberSystemConverter() {
        setTitle("Number System Converter");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panels
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5)); // Changed to 6 rows

        // Input
        panel.add(new JLabel("Input Number:"));
        inputField = new JTextField();
        panel.add(inputField);

        // From base
        panel.add(new JLabel("From Base:"));
        fromCombo = new JComboBox<>(bases);
        panel.add(fromCombo);

        // To base
        panel.add(new JLabel("To Base:"));
        toCombo = new JComboBox<>(bases);
        panel.add(toCombo);

        // Blank cell for button alignment
        panel.add(new JLabel(""));
        // Convert button
        convertButton = new JButton("Convert");
        convertButton.addActionListener(this);
        panel.add(convertButton);

        // Output
        panel.add(new JLabel("Result:"));
        outputField = new JTextField();
        outputField.setEditable(false);
        panel.add(outputField);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String input = inputField.getText().trim();
        String fromBase = (String) fromCombo.getSelectedItem();
        String toBase = (String) toCombo.getSelectedItem();

        try {
            long decimalValue = toDecimal(input, fromBase);
            String result = fromDecimal(decimalValue, toBase);
            outputField.setText(result);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input Number for selected base!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private long toDecimal(String input, String base) throws NumberFormatException {
        switch (base) {
            case "Binary": return Long.parseLong(input, 2);
            case "Decimal": return Long.parseLong(input, 10);
            case "Octal": return Long.parseLong(input, 8);
            case "Hexadecimal": return Long.parseLong(input, 16);
            default: throw new NumberFormatException("Unknown base");
        }
    }

    private String fromDecimal(long decimal, String base) {
        switch (base) {
            case "Binary": return Long.toBinaryString(decimal);
            case "Decimal": return Long.toString(decimal);
            case "Octal": return Long.toOctalString(decimal);
            case "Hexadecimal": return Long.toHexString(decimal).toUpperCase();
            default: return "";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NumberSystemConverter::new);
    }
}
