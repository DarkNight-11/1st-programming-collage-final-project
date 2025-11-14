package Main;

import Data.Function;
import java.util.Scanner;

public class index {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Function obj = new Function();
        boolean Working = true;

        try {
            while (Working) {
                System.out.println("-----------------------------------");
                System.out.println("What would you like to do? \n YEncryption or Decryption");
                System.out.println("If you want to do Encryption type (E) or if you want to do Decryption type (D)");
                System.out.print("Your choice is:");
                String correct = input.nextLine();
                System.out.println();
                if (correct.isEmpty()) {
                    System.out.println("Invalid input. Please try again.");
                    continue;
                }

                char choice = Character.toUpperCase(correct.charAt(0));
                switch (choice) {
                    case 'E':
                        obj.inputEncrypt();
                        break;
                    case 'D':
                        obj.encryptUser();
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 'E' or 'D'.");
                        break;
                }

                // Ask the user want to Try Again or Not!!!!!!

                System.out.println("\nDo you want to perform another operation? (Y/N)");
                correct = input.nextLine();
                if (correct.isEmpty() || Character.toUpperCase(correct.charAt(0)) == 'N'
                        && Character.toUpperCase(correct.charAt(0)) != 'Y') {
                    Working = false;
                } else {
                    System.out.println("Invalid input. Please try again.Please only type (Y/N)");
                    correct = input.nextLine();
                }

            }
        } catch (Exception e) {
            System.out.println("The error was occoure in " + e.getCause());
        }
        input.close();
    }

}