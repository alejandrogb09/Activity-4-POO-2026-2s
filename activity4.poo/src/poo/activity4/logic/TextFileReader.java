package poo.activity4.logic;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class TextFileReader {

    public static final String DEFAULT_FILE_PATH = "prueba.txt";

    public String readFileContent(String filePath) throws IOException {
        if (filePath == null || filePath.isBlank()) {
            throw new IOException("File path cannot be empty.");
        }

        StringBuilder content = new StringBuilder();

        try (FileInputStream fileStream = new FileInputStream(filePath);
             InputStreamReader streamReader = new InputStreamReader(fileStream, StandardCharsets.UTF_8);
             BufferedReader reader = new BufferedReader(streamReader)) {

            String line = reader.readLine();
            while (line != null) {
                content.append(line).append(System.lineSeparator());
                line = reader.readLine();
            }
        }

        return content.toString();
    }

    public static void main(String[] args) {
        TextFileReader fileReader = new TextFileReader();
        String targetPath = (args.length > 0) ? args[0] : DEFAULT_FILE_PATH;

        try {
            String content = fileReader.readFileContent(targetPath);
            System.out.println(content);
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
    }
}