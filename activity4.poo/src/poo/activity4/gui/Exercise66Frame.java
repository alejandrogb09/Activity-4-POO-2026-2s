package poo.activity4.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.InputMismatchException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import poo.activity4.logic.NumericalCalculations;

public class Exercise66Frame extends JFrame {

    private final JTextField valueField;
    private final JTextArea outputArea;

    public Exercise66Frame() {
        super("Exercise 6.6 - Multiple Catch Calculations");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(540, 340);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Numeric Input"));
        inputPanel.add(new JLabel("Numeric value:"));

        valueField = new JTextField(16);
        inputPanel.add(valueField);

        JButton calculateButton = new JButton("Calculate");
        JButton clearButton = new JButton("Clear");
        inputPanel.add(calculateButton);
        inputPanel.add(clearButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        outputArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Calculations & Exception Output"));

        calculateButton.addActionListener(e -> performCalculations());
        clearButton.addActionListener(e -> clearFields());

        JPanel topWrapper = new JPanel(new BorderLayout());
        topWrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topWrapper.add(inputPanel, BorderLayout.CENTER);

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        centerWrapper.add(scrollPane, BorderLayout.CENTER);

        add(topWrapper, BorderLayout.NORTH);
        add(centerWrapper, BorderLayout.CENTER);
    }

    private void performCalculations() {
        String rawText = valueField.getText().trim();
        StringBuilder report = new StringBuilder();

        if (rawText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a numeric value.",
                    "Missing Input",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        double value;
        try {
            value = Double.parseDouble(rawText);
        } catch (NumberFormatException ex) {
            String message = "Input must be a valid numeric value.";
            outputArea.setText("NumberFormatException: " + message);
            JOptionPane.showMessageDialog(this, message, "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            report.append(NumericalCalculations.computeNaturalLogarithmResult(value))
                    .append(System.lineSeparator());
        } catch (ArithmeticException ex) {
            report.append("ArithmeticException (ln): ").append(ex.getMessage())
                    .append(System.lineSeparator());
        } catch (InputMismatchException ex) {
            report.append("InputMismatchException (ln): ").append(ex.getMessage())
                    .append(System.lineSeparator());
        }

        try {
            report.append(NumericalCalculations.computeSquareRootResult(value));
        } catch (ArithmeticException ex) {
            report.append("ArithmeticException (sqrt): ").append(ex.getMessage());
        } catch (InputMismatchException ex) {
            report.append("InputMismatchException (sqrt): ").append(ex.getMessage());
        }

        outputArea.setText(report.toString());
    }

    private void clearFields() {
        valueField.setText("");
        outputArea.setText("");
        valueField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercise66Frame().setVisible(true));
    }
}