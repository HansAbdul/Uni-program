import java.util.Scanner;

/**
 * Main menu for my Health and Fitness app.
 * The user picks a feature by typing a number and I keep showing
 * the menu until they choose to exit.
 */
public class HealthAndFitness {

    // I made the option numbers constants so the switch is easier to read than just 1, 2, 3
    private static final int CALORIE_CALCULATOR = 1;
    private static final int DIET_PLANNER = 2;
    private static final int EXERCISE_RECOMMENDATION = 3;
    private static final int EXIT = 4;

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int choice = 0;

        printWelcome();

        // keep looping until they pick exit
        while (choice != EXIT) {
            printMenu();
            choice = readChoice(keyboard);

            switch (choice) {
                case CALORIE_CALCULATOR:
                    // TODO: I'll link this to my calorie calculator once I've written it
                    System.out.println("Calorie calculator coming soon.");
                    break;
                case DIET_PLANNER:
                    // TODO: link diet planner here later
                    System.out.println("Diet planner coming soon.");
                    break;
                case EXERCISE_RECOMMENDATION:
                    // TODO: link exercise recommendation here later
                    System.out.println("Exercise recommendation coming soon.");
                    break;
                case EXIT:
                    System.out.println("Thanks for using the app. Goodbye!");
                    break;
                default:
                    // readChoice only gives back 1-4 so this shouldn't ever run, but I left it in just in case
                    System.out.println("Something went wrong, please try again.");
            }
        }

        keyboard.close();
    }

    /** Prints the title, I only call this once at the start. */
    private static void printWelcome() {
        System.out.println("=============================");
        System.out.println("   HEALTH AND FITNESS APP");
        System.out.println("=============================");
    }

    /** Prints the options so the user knows what they can pick. */
    private static void printMenu() {
        System.out.println();
        System.out.println("What would you like to do?");
        System.out.println("1. Calorie calculator");
        System.out.println("2. Diet planner");
        System.out.println("3. Exercise recommendation");
        System.out.println("4. Exit");
    }

    /**
     * Asks for a menu number and keeps asking until they enter
     * a whole number between 1 and 4.
     * I read the whole line as a String first because nextInt()
     * crashes the program if someone types letters.
     */
    private static int readChoice(Scanner keyboard) {
        int choice = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter your choice (1-4): ");
            String input = keyboard.nextLine().trim();

            try {
                choice = Integer.parseInt(input);
                if (choice >= CALORIE_CALCULATOR && choice <= EXIT) {
                    valid = true;
                } else {
                    System.out.println("Please pick a number from 1 to 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("That isn't a number, try again.");
            }
        }

        return choice;
    }
}
