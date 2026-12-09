
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Recipe> meals = MealDatabase.loadMeals();

        MealPlanManager manager = new MealPlanManager();

        // Load previously saved meal plans
        manager.setWeeklyPlan(MealPlanFileHandler.loadMealPlans());

        int choice;

        do {

            System.out.println("\n===== JAVA MEAL PLANNING SYSTEM =====");
            System.out.println("1. View All Meals");
            System.out.println("2. View Meals By Category");
            System.out.println("3. Create Meal Plan");
            System.out.println("4. Search Meal Plan By Day");
            System.out.println("5. View Weekly Meal Plan");
            System.out.println("6. Update Meal Plan");
            System.out.println("7. Delete Meal Plan");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
            }

            switch (choice) {

                case 1:
                    displayAllMeals(meals);
                    break;

                case 2:
                    viewCategoryMeals(meals, sc);
                    break;

                case 3:
                    manager.createMealPlan(meals, sc);
                    MealPlanFileHandler.saveMealPlans(
                        manager.getWeeklyPlan()
                    );
                    break;

                case 4:
                    manager.searchMealPlan(sc);
                    break;

                case 5:
                    manager.viewWeeklyPlan();
                    break;

                case 6:
                    manager.updateMealPlan(meals, sc);
                    MealPlanFileHandler.saveMealPlans(
                        manager.getWeeklyPlan()
                    );
                    break;

                case 7:
                    manager.deleteMealPlan(sc);
                    MealPlanFileHandler.saveMealPlans(
                        manager.getWeeklyPlan()
                    );
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }

    // Display all meals
    public static void displayAllMeals(ArrayList<Recipe> meals) {

        System.out.println("\n===== ALL AVAILABLE MEALS =====");

        for (Recipe recipe : meals) {
            recipe.displayRecipe();
        }
    }

    // Display meals category wise
    public static void viewCategoryMeals(ArrayList<Recipe> meals,
                                         Scanner sc) {

        System.out.println("\n1. Breakfast");
        System.out.println("2. Lunch");
        System.out.println("3. Dinner");
        System.out.println("4. Snacks");

        System.out.print("Select Category: ");

        int choice;

        try {
            choice = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Invalid Input!");
            return;
        }

        String category;

        switch (choice) {

            case 1:
                category = "Breakfast";
                break;

            case 2:
                category = "Lunch";
                break;

            case 3:
                category = "Dinner";
                break;

            case 4:
                category = "Snacks";
                break;

            default:
                System.out.println("Invalid Category!");
                return;
        }

        System.out.println("\n===== " + category.toUpperCase() + " =====");

        for (Recipe recipe : meals) {

            if (recipe.getCategory().equalsIgnoreCase(category)) {
                recipe.displayRecipe();
            }
        }
    }
}
