package poo.activity4.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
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
import poo.activity4.logic.Seller;

public class Exercise65Frame extends JFrame {

    private final JTextField firstNameField;
    private final JTextField lastNameField;
    private final JTextField ageField;
    private final JTextArea outputArea;

    public Exercise65Frame() {
        super("Exercise 6.5 - Seller Age Validation");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Seller Information"));

        firstNameField = new JTextField();
        lastNameField = new JTextField();
        ageField = new JTextField();

        formPanel.add(new JLabel("First name:"));
        formPanel.add(firstNameField);
        formPanel.add(new JLabel("Last name:"));
        formPanel.add(lastNameField);
        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Result / Exception Output"));

        JButton validateButton = new JButton("Validate & Create Seller");
        JButton clearButton = new JButton("Clear");

        validateButton.addActionListener(e -> validateSeller());
        clearButton.addActionListener(e -> clearFields());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(clearButton);
        buttonPanel.add(validateButton);

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topContainer.add(formPanel, BorderLayout.CENTER);

        JScrollPane centerWrapper = new JScrollPane(outputArea);
        centerWrapper.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 10, 0, 10),
                BorderFactory.createTitledBorder("Result / Exception Output")
        ));

        add(topContainer, BorderLayout.NORTH);
        add(centerWrapper, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void validateSeller() {
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String ageText = ageField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty() || ageText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in first name, last name, and age.",
                    "Missing Input",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            int age = Integer.parseInt(ageText);
            Seller seller = new Seller(firstName, lastName);
            seller.verifyAge(age);
            outputArea.setText(seller.getFormattedDetails());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Age must be a valid integer.",
                    "Invalid Number Format",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (IllegalArgumentException ex) {
            outputArea.setText("IllegalArgumentException: " + ex.getMessage());
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        ageField.setText("");
        outputArea.setText("");
        firstNameField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercise65Frame().setVisible(true));
    }
}