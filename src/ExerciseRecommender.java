import java.util.Scanner;

/**
 * The exercise recommendation page. It asks for the users goal, experience,
 * how many days they can train and how long each session is, then builds a
 * weekly plan with exercises and an estimate of the calories burned.
 */
public class ExerciseRecommender {

    private static final String[] GOALS = {
        "Lose weight",
        "Build muscle",
        "Improve general fitness"
    };

    private static final String[] LEVELS = {"Beginner", "Intermediate", "Advanced"};

    // These arrays line up with LEVELS: a beginner does 2 sets of 10, and so on
    private static final int[] SETS = {2, 3, 4};
    private static final int[] REPS = {10, 12, 12};

    // These arrays line up with each other: FOCUS_NAMES[i] uses FOCUS_MET[i] and FOCUS_EXERCISES[i]
    private static final String[] FOCUS_NAMES = {"Upper body", "Lower body", "Cardio", "Core"};
    private static final int CARDIO = 2;

    // MET is how hard an activity is compared to resting, higher means more calories burned
    private static final double[] FOCUS_MET = {5.0, 5.0, 8.0, 3.5};

    private static final String[][] FOCUS_EXERCISES = {
        {"Press-ups", "Dumbbell shoulder press", "Bent over rows", "Tricep dips"},
        {"Bodyweight squats", "Lunges", "Glute bridges", "Calf raises"},
        {"Jogging", "Cycling", "Skipping", "Jumping jacks"},
        {"Plank", "Crunches", "Leg raises", "Russian twists"}
    };

    // GOAL_PLAN[goal] is the order of focuses for the week. If the user trains more
    // days than there are focuses in the list it just starts again from the top.
    private static final int[][] GOAL_PLAN = {
        {2, 1, 2, 0, 2, 3},
        {0, 1, 3, 0, 1, 2},
        {0, 2, 1, 3, 2, 0}
    };

    // how many exercises to show for each session
    private static final int EXERCISES_PER_SESSION = 3;
    private static final int MIN_DAYS = 2;
    private static final int MAX_DAYS = 6;

    /** Runs the whole page, then goes back to the main menu. */
    public static void run(Scanner keyboard) {
        System.out.println();
        System.out.println("---- EXERCISE RECOMMENDATION ----");

        // minus 1 each time because the user sees 1-3 but the arrays start at 0
        int goal = chooseFromList(keyboard, "What is your main goal?", GOALS) - 1;
        int level = chooseFromList(keyboard, "What is your experience level?", LEVELS) - 1;
        int days = readInt(keyboard, "Days per week you can train (" + MIN_DAYS + "-"
                + MAX_DAYS + "): ", MIN_DAYS, MAX_DAYS);
        int minutes = readInt(keyboard, "Minutes per session (20-120): ", 20, 120);
        double weight = readDouble(keyboard, "Weight in kg (30-300): ", 30, 300);

        System.out.println();
        System.out.println("Your plan: " + GOALS[goal] + " (" + LEVELS[level] + ")");

        double weeklyCalories = 0;
        for (int day = 0; day < days; day++) {
            // the % makes the plan wrap round if there are more days than focuses
            int focus = GOAL_PLAN[goal][day % GOAL_PLAN[goal].length];
            double burned = calculateCaloriesBurned(FOCUS_MET[focus], weight, minutes);
            weeklyCalories += burned;
            printSession(day + 1, focus, level, minutes, burned);
        }

        System.out.println();
        System.out.printf("Estimated calories burned this week: %.0f%n", weeklyCalories);
        System.out.println("Rest on the other " + (7 - days) + " days so your body can recover.");
        System.out.println("This is only an estimate, speak to a doctor before starting"
                + " a new exercise plan.");
    }

    /**
     * Estimates the calories burned in one session.
     * The formula is MET x weight in kg x time in hours, which is the standard
     * way to estimate it when you only know the weight and the activity.
     */
    public static double calculateCaloriesBurned(double met, double weightKg, int minutes) {
        return met * weightKg * (minutes / 60.0);
    }

    /** Prints one day of the plan with the exercises for that focus. */
    private static void printSession(int dayNumber, int focus, int level, int minutes,
            double burned) {
        System.out.println();
        System.out.printf("Day %d: %s (%d minutes, about %.0f calories)%n",
                dayNumber, FOCUS_NAMES[focus], minutes, burned);

        // cardio is done for time, everything else is sets and reps
        String[] exercises = FOCUS_EXERCISES[focus];
        for (int i = 0; i < EXERCISES_PER_SESSION; i++) {
            if (focus == CARDIO) {
                System.out.println("  - " + exercises[i] + ": " + (minutes / EXERCISES_PER_SESSION)
                        + " minutes");
            } else {
                System.out.println("  - " + exercises[i] + ": " + SETS[level] + " sets of "
                        + REPS[level]);
            }
        }
    }

    /** Prints a numbered list and returns the number the user picked (1 to the list size). */
    private static int chooseFromList(Scanner keyboard, String question, String[] options) {
        System.out.println(question);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        return readInt(keyboard, "Enter your choice (1-" + options.length + "): ",
                1, options.length);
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
}
