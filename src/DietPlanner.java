import java.util.Scanner;

/**
 * The diet planner page. This first part asks for a daily calorie target and
 * a diet type, then splits the calories across the meals of the day.
 * Meal suggestions will be added in the next parts.
 */
public class DietPlanner {

    // These two arrays line up: MEAL_NAMES[i] gets MEAL_SPLITS[i] of the daily calories
    private static final String[] MEAL_NAMES = {"Breakfast", "Lunch", "Dinner", "Snacks"};
    private static final double[] MEAL_SPLITS = {0.25, 0.30, 0.35, 0.10};

    private static final String[] DIET_TYPES = {
        "Balanced (no restrictions)",
        "Vegetarian",
        "Vegan"
    };

    // same limits as the calorie calculator so the two pages agree with each other
    private static final int MIN_CALORIES = 1200;
    private static final int MAX_CALORIES = 5000;

    /** Runs the whole page, then goes back to the main menu. */
    public static void run(Scanner keyboard) {
        System.out.println();
        System.out.println("---- DIET PLANNER ----");

        int calories = readInt(keyboard, "Daily calorie target (" + MIN_CALORIES + "-"
                + MAX_CALORIES + "): ", MIN_CALORIES, MAX_CALORIES);

        // loop over the array so the list always matches the diet types
        System.out.println("Which diet do you follow?");
        for (int i = 0; i < DIET_TYPES.length; i++) {
            System.out.println((i + 1) + ". " + DIET_TYPES[i]);
        }
        int diet = readInt(keyboard, "Enter your choice (1-" + DIET_TYPES.length + "): ",
                1, DIET_TYPES.length);

        // minus 1 because the user sees 1-3 but the array starts at 0
        System.out.println();
        System.out.println("Diet: " + DIET_TYPES[diet - 1]);
        printCalorieSplit(calories);
    }

    /** Works out how many calories one meal should have. */
    public static int calculateMealCalories(int dailyCalories, int mealIndex) {
        return (int) Math.round(dailyCalories * MEAL_SPLITS[mealIndex]);
    }

    /** Prints each meal with the calories it should be. */
    private static void printCalorieSplit(int dailyCalories) {
        System.out.println("Your " + dailyCalories + " calories split across the day:");
        for (int i = 0; i < MEAL_NAMES.length; i++) {
            System.out.printf("%-10s : %d calories%n", MEAL_NAMES[i],
                    calculateMealCalories(dailyCalories, i));
        }
    }

    /** Asks for a whole number between min and max and repeats until it is valid. */
    private static int readInt(Scanner keyboard, String prompt, int min, int max) {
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
                // letters or an empty line end up here
                System.out.println("That isn't a whole number, try again.");
            }
        }
    }
}
