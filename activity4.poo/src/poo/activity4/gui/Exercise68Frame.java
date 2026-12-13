package poo.activity4.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.File;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import poo.activity4.logic.TextFileReader;

public class Exercise68Frame extends JFrame {

    private final JTextField filePathField;
    private final JTextArea contentArea;
    private final TextFileReader fileReader;

    public Exercise68Frame() {
        super("Exercise 6.8 - Text File Reader");
        this.fileReader = new TextFileReader();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel pathPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        pathPanel.setBorder(BorderFactory.createTitledBorder("Target Text File"));

        filePathField = new JTextField(TextFileReader.DEFAULT_FILE_PATH, 26);
        JButton browseButton = new JButton("Browse...");
        JButton readButton = new JButton("Read File");
        JButton clearButton = new JButton("Clear");

        pathPanel.add(new JLabel("File path:"));
        pathPanel.add(filePathField);
        pathPanel.add(browseButton);
        pathPanel.add(readButton);
        pathPanel.add(clearButton);

        contentArea = new JTextArea();
        contentArea.setEditable(false);
        contentArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        contentArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(contentArea);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 10, 10, 10),
                BorderFactory.createTitledBorder("File Content / IOException Output")
        ));

        browseButton.addActionListener(e -> chooseFile());
        readButton.addActionListener(e -> loadFile());
        clearButton.addActionListener(e -> clearOutput());

        JPanel topWrapper = new JPanel(new BorderLayout());
        topWrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topWrapper.add(pathPanel, BorderLayout.CENTER);

        add(topWrapper, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void chooseFile() {
        JFileChooser chooser = new JFileChooser();
        int selection = chooser.showOpenDialog(this);
        if (selection == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            filePathField.setText(selectedFile.getAbsolutePath());
        }
    }

    private void loadFile() {
        String path = filePathField.getText().trim();
        try {
            String content = fileReader.readFileContent(path);
            contentArea.setText(content.isEmpty() ? "(File is empty)" : content);
        } catch (IOException ex) {
            String message = "Could not read file: " + ex.getMessage();
            contentArea.setText("IOException: " + message);
            JOptionPane.showMessageDialog(
                    this,
                    message,
                    "File Read Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearOutput() {
        contentArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exercise68Frame().setVisible(true));
    }
}