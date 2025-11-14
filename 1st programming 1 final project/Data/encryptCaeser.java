package Data;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class encryptCaeser {

    // Caesar cipher: positive shift encrypts, negative shift decrypts
    public String encryptCaesarCipher(String text, int shift) {
        if (text == null)
            return "";
        // Normalize big/small shifts
        int k = ((shift % 26) + 26) % 26;

        StringBuilder sb = new StringBuilder(text.length());
        for (char c : text.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                int base = 'A';
                sb.append((char) (base + (c - base + k) % 26));
            } else if (c >= 'a' && c <= 'z') {
                int base = 'a';
                sb.append((char) (base + (c - base + k) % 26));
            } else {
                sb.append(c); // keep spaces, punctuation, digits
            }
        }
        return sb.toString();
    }

    // Encrypt user input and write to a file
    public void WriteFile(Scanner input) {
        try {
            System.out.println("Create the name of your file (e.g., output.txt):");
            String filename = input.nextLine().trim();

            System.out.println("Please enter the content for the file:");
            String content = input.nextLine();

            System.out.print("Enter the shift number (e.g., 3): ");
            int shift = readIntFromScanner(input);

            String encryptMessage = encryptCaesarCipher(content, shift);

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
                writer.write(encryptMessage);
                writer.newLine();
            }

            System.out.println("\nSuccessfully encrypted and wrote your message to: " + filename);
            System.out.println("Encrypted text: " + encryptMessage);

        } catch (Exception e) {
            System.out.println("An error occurred while writing the file. Full error:");
            e.printStackTrace();
        }
    }

    // Read a file and decrypt its contents (line-by-line)
    public void ReadFile(Scanner input) {
        try {
            System.out.println("Input the name of the file you want to read (e.g., output.txt):");
            String filename = input.nextLine().trim(); 

            System.out.print("Enter the shift number that was used to encrypt (e.g., 3): ");
            int shift = readIntFromScanner(input);

            try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
                String line;
                System.out.println("\n-- Decrypted content from " + filename + " --");
                while ((line = reader.readLine()) != null) {
                    String decryptMessage = encryptCaesarCipher(line, -shift);
                    System.out.println(decryptMessage);
                }
                System.out.println("-- End --\n");
            }

        } catch (Exception e) {
            System.err.println("Something went wrong: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Helper to safely read an int from the shared Scanner without leaving a
    // dangling newline
    private int readIntFromScanner(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }
}
