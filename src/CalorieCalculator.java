import java.util.Scanner;

/**
 * The calorie calculator page. It asks for the users details and works out
 * how many calories they ned to maintain, lose or gain weight
 */
public class CalorieCalculator {

    // These two arrays lime up: ACTIVITY_NAMES[i] uses ACTIVITY_FACTORS[i]
    private static final String[] ACTIVITY_NAMES = {
        "Sedentary (little or no exercise)",
        "Lighly active (exercise 1-3 days a week)",
        "Moderately active (exercise 3-5 days a week)",
        "Very active (hard exercise 6-7 days a week)",
        "Extra active (physical job or training twice a day)"
    };
    private static final double[] ACTIVITY_FACTORS = {1.2, 1.375, 1.55, 1.725, 1.9};

    // 500 calories a day is roughly 0.5kg a week
    private static final int DAILY_CHANGE = 500;

    // I don't want to sugest eating less than this
    private static final int MINIMUM_CALORIES = 1200;

    /** Runs the whole page, then goes back to the main menu. */
    public static void run(Scanner keyboard) {
        System.out.println();
        System.out.println("---- CALORIE CALCULATOR ----");

        int age = readInt(keyboard, "Age in years (15-100): ", 15, 100);
        boolean male = readIsMale(keyboard);
        double weight = readDouble(keyboard, "Weight in kg (30-300): ", 30, 300);
        double height = readDouble(keyboard, "Height in cm (100-250): ", 100, 250);

        // loop over the array so the list always matches the activity levels
        System.out.println("How active are you?");
        for (int i = 0; i < ACTIVITY_NAMES.length; i++) {
            System.out.println((i + 1) + ". " + ACTIVITY_NAMES[i]);
        }
        int activity = readInt(keyboard, "Enter your choice (1-" + ACTIVITY_NAMES.length + "): ",
                1, ACTIVITY_NAMES.length);

        double bmr = calculateBmr(age, male, weight, height);
        // minus 1 because the user ses 1-5 but the array starts at 0
        double maintenance = calculateMaintenance(bmr, activity - 1);
        double loss = maintenance - DAILY_CHANGE;
        double surplus = maintenance + DAILY_CHANGE;

        System.out.println();
        System.out.println("Your results (calories per day):");
        System.out.printf("Basal metabolic rate : %.0f%n", bmr);
        System.out.printf("Maintain weight      : %.0f%n", maintenance);
        System.out.printf("Lose weight          : %.0f%n", loss);
        System.out.printf("Gain weight          : %.0f%n", surplus);

        if (loss < MINIMUM_CALORIES) {
            System.out.println();
            System.out.println("Warning: the weight loss number is below " + MINIMUM_CALORIES
                    + " calories. That is too low to be safe, so don't go under it.");
        }

        System.out.println();
        System.out.println("These are only estimates. 500 calories a day more or less"
                + " changes your weight by roughly 0.5kg a week.");
    }

    /**
     * Calories you burn just by being alive.
     * I used the Mifflin-St Jeor equation because it only needs the
     * things I already ask for.
     */
    public static double calculateBmr(int age, boolean male, double weightKg, double heightCm) {
        double bmr = 10 * weightKg + 6.25 * heightCm - 5 * age;
        if (male) {
            bmr += 5;
        } else {
            bmr -= 161;
        }
        return bmr;
    }

    /** BMR multiplied by the activity factor gives the calories to stay the same weight. */
    public static double calculateMaintenance(double bmr, int activityIndex) {
        return bmr * ACTIVITY_FACTORS[activityIndex];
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

    /** Same as readInt but for decimals like 70.5kg. */
    private static double readDouble(Scanner keyboard, String prompt, double min, double max) {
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

    /** Asks for m or f and returns true if the user is male. */
    private static boolean readIsMale(Scanner keyboard) {
        while (true) {
            System.out.print("Sex for the calculation (m/f): ");
            String input = keyboard.nextLine().trim().toLowerCase();
            if (input.equals("m")) {
                return true;
            } else if (input.equals("f")) {
                return false;
            }
            System.out.println("Please type m or f.");
        }
    }
}
