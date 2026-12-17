package app;

import features.CalorieCalculator;
import features.DietPlanner;
import features.ExerciseRecommender;
import util.InputHelper;

import java.util.Scanner;

/**
 * Main menu for my Health and Fitness app.
 * The user picks a feature by typig a number and I keep showing
 * the menu until they choose to exit.
 */
public class HealthAndFitness {

    // I made the opton numbers constants so the switch is easier to read than just 1, 2, 3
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
            choice = InputHelper.readInt(keyboard, "Enter your choice (1-4): ",
                    CALORIE_CALCULATOR, EXIT);

            switch (choice) {
                case CALORIE_CALCULATOR:
                    CalorieCalculator.run(keyboard);
                    break;
                case DIET_PLANNER:
                    DietPlanner.run(keyboard);
                    break;
                case EXERCISE_RECOMMENDATION:
                    ExerciseRecommender.run(keyboard);
                    break;
                case EXIT:
                    System.out.println("Thanks for using the app. Goodbye!");
                    break;
                default:
                    // InputHelper only gives back 1-4 so this shouldn't ever run, but I left it in just in case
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

    /** Prints the options so the uswr knows what they can pick. */
    private static void printMenu() {
        System.out.println();
        System.out.println("What would you like to do?");
        System.out.println("1. Calorie calculator");
        System.out.println("2. Diet planner");
        System.out.println("3. Exercise recommendation");
        System.out.println("4. Exit");
    }
}
