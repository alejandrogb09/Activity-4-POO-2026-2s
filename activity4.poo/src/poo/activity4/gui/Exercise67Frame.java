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
import poo.activity4.logic.Programmer;
import poo.activity4.logic.ProgrammingMarathonTeam;

public class Exercise67Frame extends JFrame {

    private final JTextField teamNameField;
    private final JTextField universityField;
    private final JTextField languageField;
    private final JTextField memberFirstNameField;
    private final JTextField memberLastNameField;
    private final JTextArea outputArea;

    private ProgrammingMarathonTeam currentTeam;

    public Exercise67Frame() {
        super("Exercise 6.7 - Programming Marathon Team Validation");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(580, 460);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel teamPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        teamPanel.setBorder(BorderFactory.createTitledBorder("Team Details"));

        teamNameField = new JTextField();
        universityField = new JTextField();
        languageField = new JTextField();

        teamPanel.add(new JLabel("Team name:"));
        teamPanel.add(teamNameField);
        teamPanel.add(new JLabel("University:"));
        teamPanel.add(universityField);
        teamPanel.add(new JLabel("Programming language:"));
        teamPanel.add(languageField);

        JButton createTeamButton = new JButton("Create / Reset Team");
        createTeamButton.addActionListener(e -> createTeam());

        JPanel teamTopPanel = new JPanel(new BorderLayout(5, 5));
        teamTopPanel.add(teamPanel, BorderLayout.CENTER);
        teamTopPanel.add(createTeamButton, BorderLayout.SOUTH);

        JPanel memberPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        memberPanel.setBorder(BorderFactory.createTitledBorder("Add Programmer (Max 3)"));

        memberFirstNameField = new JTextField();
        memberLastNameField = new JTextField();

        memberPanel.add(new JLabel("Member first name:"));
        memberPanel.add(memberFirstNameField);
        memberPanel.add(new JLabel("Member last name:"));
        memberPanel.add(memberLastNameField);

        JButton addMemberButton = new JButton("Add Programmer");
        JButton clearButton = new JButton("Clear Output");

        addMemberButton.addActionListener(e -> addMember());
        clearButton.addActionListener(e -> clearAll());

        JPanel memberActionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        memberActionsPanel.add(clearButton);
        memberActionsPanel.add(addMemberButton);

        JPanel memberContainer = new JPanel(new BorderLayout(5, 5));
        memberContainer.add(memberPanel, BorderLayout.CENTER);
        memberContainer.add(memberActionsPanel, BorderLayout.SOUTH);

        JPanel formsContainer = new JPanel(new GridLayout(2, 1, 8, 8));
        formsContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        formsContainer.add(teamTopPanel);
        formsContainer.add(memberContainer);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 10, 10, 10),
                BorderFactory.createTitledBorder("Team Status & Validation Log")
        ));

        add(formsContainer, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void createTeam() {
        String teamName = teamNameField.getText().trim();
        String university = universityField.getText().trim();
        String language = languageField.getText().trim();

        if (teamName.isEmpty() || university.isEmpty() || language.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter team name, university, and programming language.",
                    "Missing Team Data",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        currentTeam = new ProgrammingMarathonTeam(teamName, university, language);
        outputArea.setText("Team created.\n" + currentTeam.getTeamSummary());
    }

    private void addMember() {
        if (currentTeam == null) {
            createTeam();
            if (currentTeam == null) {
                return;
            }
        }

        String firstName = memberFirstNameField.getText().trim();
        String lastName = memberLastNameField.getText().trim();

        try {
            ProgrammingMarathonTeam.validateField(firstName);
            ProgrammingMarathonTeam.validateField(lastName);

            Programmer programmer = new Programmer(firstName, lastName);
            currentTeam.addProgrammer(programmer);

            memberFirstNameField.setText("");
            memberLastNameField.setText("");
            memberFirstNameField.requestFocusInWindow();

            String status = currentTeam.getTeamSummary();
            if (!currentTeam.hasMinimumMembers()) {
                status += System.lineSeparator() + "Note: Minimum required team size is 2 programmers.";
            }
            outputArea.setText(status);
        } catch (Exception ex) {
            outputArea.setText(currentTeam.getTeamSummary()
                    + System.lineSeparator()
                    + "Exception: " + ex.getMessage());
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Validation / Team Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearAll() {
        currentTeam = null;
        teamNameField.setText("");
        universityField.setText("");
        languageField.setText("");
        memberFirstNameField.setText("");
        memberLastNameField.setText("");
        outputArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercise67Frame().setVisible(true));
    }
}