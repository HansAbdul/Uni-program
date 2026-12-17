package util;

import java.util.Scanner;

/**
 * Methods for reading and checking what the user types. Every page needs the
 * same checks, so they live here once instead of being copied into each class.
 * I read whole lines as Strings because nextInt() and nextDouble() crash the
 * program if someone types letters.
 */
public class InputHelper {

    /** Asks for a whole number between min and max and repeats until it is valid. */
    public static int readInt(Scanner keyboard, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = keyboard.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                // letters, decimals or an empty line end up here
                System.out.println("That isn't a whole number, try again.");
            }
        }
    }

    /** Same as readInt but for decimals like 70.5kg. */
    public static double readDouble(Scanner keyboard, String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String input = keyboard.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                // this range check also stops NaN, which parseDouble allows
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That isn't a number, try again.");
            }
        }
    }

    /** Asks a yes or no question and returns true for y. */
    public static boolean readYesNo(Scanner keyboard, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = keyboard.nextLine().trim().toLowerCase();
            if (input.equals("y")) {
                return true;
            } else if (input.equals("n")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }
}
