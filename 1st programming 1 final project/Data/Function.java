package Data;

import java.util.Scanner;

public class Function {
    Scanner input = new Scanner(System.in);
    char condition = ' ';
    encryptCaeser ceaser = new encryptCaeser();

    public void inputEncrypt() {
        boolean check = true;
        try {
            while (check) {
                System.out.println(
                        "Which function do you want to do??\nYou can choose sentence function or txt file function!!!!");
                System.out.println("For the text or file type (s/t)");
                condition = input.next().charAt(0);
                condition = Character.toUpperCase(condition);
                input.nextLine();

                switch (condition) {
                    case 'S':
                        System.out.println("----------------------------------");
                        System.out.println("Enter your sentence: ");

                        String message = input.nextLine();
                        System.out.println("Enter your shift key(Example 1,2 or 3)");
                        int shift = input.nextInt();
                        input.nextLine();

                        String encryptMessage = ceaser.encryptCaesarCipher(message, shift);
                        System.out.println("\nYour message become:");
                        System.out.println(encryptMessage);
                        check = false; // <-- Exits the loop
                        break;
                    case 'T':
                        // call a method from encryptCaeser class
                        ceaser.WriteFile(input);
                        check = false; // <-- Exits the loop
                        break;
                    default:
                        System.out.println("Invalid Input!!Please only choise (S/T)");
                        break;
                }
            }
        } catch (Exception e) {
            // Show message if error happen
            System.err.println("Someting happen" + e.getMessage());
        }
    }

    public void encryptUser() {
        boolean check = true;
        try {
            while (check) { // <-- CHANGED from !check
                System.out.println(
                        "Which function do you want to do??\nYou can choose sentence function or txt file function!!!!");
                System.out.println("For the text or file type (s/t)");
                condition = input.next().charAt(0);
                condition = Character.toUpperCase(condition);
                input.nextLine();

                switch (condition) {
                    case 'S':
                        System.out.println("----------------------------------");
                        System.out.println("Enter your sentence: ");
                        String message = input.nextLine();

                        System.out.println("Enter your shift key(Example 1,2 or 3)");
                        int shift = input.nextInt();
                        input.nextLine();

                        String decryptesMessage = ceaser.encryptCaesarCipher(message, shift = -shift);
                        System.out.println("\nVerifying... the decrypted message is:");
                        System.out.println(decryptesMessage);
                        check = false; // <-- Exits the loop
                        break;
                    case 'T':
                        // call a method from encryptCaeser class
                        ceaser.ReadFile(input);
                        check = false; // <-- Exits the loop
                        break;
                    default:
                        System.out.println("Invalid Input!!Please only choise (S/T)");
                        break;
                }
            }
        } catch (Exception e) {
            // Show message if error happen
            System.err.println("Someting happen" + e.getMessage());
        }
    }
}