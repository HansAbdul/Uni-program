import java.util.Random;
import java.util.Scanner;

/**
 * The diet planner page. It asks for a daily calorie target and a diet type,
 * splits the calories across the meals of the day, then suggests a meal for
 * each one with a portion size that matches the calories. The user can keep
 * asking for a new plan until they are happy with it.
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

    // MEAL_OPTIONS[diet][meal][option] holds meal names and MEAL_OPTION_CALORIES has
    // the calories of one normal portion, so both arrays have exactly the same shape
    private static final String[][][] MEAL_OPTIONS = {
        { // Balanced
            {"Scrambled eggs on toast", "Porridge with banana", "Greek yoghurt with granola"},
            {"Chicken and rice bowl", "Tuna pasta salad", "Beef wrap with salad"},
            {"Salmon with potatoes and veg", "Chicken stir fry with noodles", "Turkey chilli with rice"},
            {"Apple and peanut butter", "Handful of mixed nuts", "Cottage cheese with crackers"}
        },
        { // Vegetarian
            {"Cheese omelette with toast", "Porridge with berries", "Yoghurt with granola"},
            {"Halloumi and veg wrap", "Egg fried rice", "Veggie burger with salad"},
            {"Vegetable lasagne", "Paneer curry with rice", "Bean and cheese quesadilla"},
            {"Apple and peanut butter", "Handful of mixed nuts", "Cheese and crackers"}
        },
        { // Vegan
            {"Peanut butter on toast", "Oats with soya milk and banana", "Tofu scramble on toast"},
            {"Chickpea and spinach curry", "Hummus and falafel wrap", "Lentil soup with bread"},
            {"Tofu stir fry with noodles", "Bean chilli with rice", "Roast veg and quinoa"},
            {"Apple and peanut butter", "Handful of mixed nuts", "Hummus with carrot sticks"}
        }
    };
    private static final int[][][] MEAL_OPTION_CALORIES = {
        {
            {400, 350, 300},
            {550, 500, 450},
            {650, 600, 550},
            {200, 180, 150}
        },
        {
            {420, 340, 300},
            {500, 480, 450},
            {600, 650, 500},
            {200, 180, 170}
        },
        {
            {380, 350, 330},
            {520, 480, 400},
            {550, 600, 500},
            {200, 180, 120}
        }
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
        int dietIndex = diet - 1;
        System.out.println();
        System.out.println("Diet: " + DIET_TYPES[dietIndex]);
        printCalorieSplit(calories);

        // one Random for the whole page so the plans change each time
        Random random = new Random();
        boolean another = true;
        while (another) {
            printMealPlan(calories, dietIndex, random);
            another = readYesNo(keyboard, "Would you like a different plan? (y/n): ");
        }
    }

    /** Works out how many portions of a meal are needed to hit the calorie target. */
    public static double calculatePortion(int targetCalories, int portionCalories) {
        return (double) targetCalories / portionCalories;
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

    /**
     * Picks a random meal for each part of the day and prints it with the
     * portion size. I print the real total at the end because rounding the
     * portions means it can be a few calories away from the target.
     */
    private static void printMealPlan(int dailyCalories, int dietIndex, Random random) {
        System.out.println();
        System.out.println("Your meal plan:");
        int total = 0;

        for (int meal = 0; meal < MEAL_NAMES.length; meal++) {
            String[] options = MEAL_OPTIONS[dietIndex][meal];
            int choice = random.nextInt(options.length);

            int target = calculateMealCalories(dailyCalories, meal);
            // round to 1 decimal place, nobody can measure a portion more exactly than that
            double portion = Math.round(
                    calculatePortion(target, MEAL_OPTION_CALORIES[dietIndex][meal][choice]) * 10) / 10.0;
            int actual = (int) Math.round(portion * MEAL_OPTION_CALORIES[dietIndex][meal][choice]);
            total += actual;

            System.out.printf("%-10s : %s (x%.1f portion, about %d calories)%n",
                    MEAL_NAMES[meal], options[choice], portion, actual);
        }

        System.out.println("Total: about " + total + " calories (target " + dailyCalories + ")");
    }

    /** Asks a yes or no question and returns true for y. */
    private static boolean readYesNo(Scanner keyboard, String prompt) {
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
