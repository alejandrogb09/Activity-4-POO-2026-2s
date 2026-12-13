package poo.activity4.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import poo.activity4.logic.ExceptionTest;

public class Exercise64Frame extends JFrame {

    private final JTextArea outputArea;
    private final ExceptionTest exceptionTest;

    public Exercise64Frame() {
        super("Exercise 6.4 - Exceptions");
        this.exceptionTest = new ExceptionTest();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 320);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        outputArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Execution Output"));
        add(scrollPane, BorderLayout.CENTER);

        JButton runButton = new JButton("Run Exception Test");
        JButton clearButton = new JButton("Clear");

        runButton.addActionListener(e -> {
            String result = exceptionTest.runExceptionBlocksAsText();
            outputArea.setText(result);
        });

        clearButton.addActionListener(e -> outputArea.setText(""));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(clearButton);
        buttonPanel.add(runButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercise64Frame().setVisible(true));
    }
}