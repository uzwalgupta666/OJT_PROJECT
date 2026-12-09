
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MealPlanManager {

    private HashMap<String, MealPlan> weeklyPlan;

    public MealPlanManager() {
        weeklyPlan = new HashMap<>();
    }

    // Create a new meal plan
    public void createMealPlan(ArrayList<Recipe> meals, Scanner sc) {

        System.out.print("Enter Day: ");
        String day = sc.nextLine();

        if (weeklyPlan.containsKey(day)) {
            System.out.println("Meal Plan Already Exists!");
            return;
        }

        MealPlan plan = new MealPlan(day);

        String[] categories = {
            "Breakfast", "Lunch", "Dinner", "Snacks"
        };

        for (String category : categories) {

            System.out.println("\nSelect " + category);

            for (Recipe recipe : meals) {
                if (recipe.getCategory().equalsIgnoreCase(category)) {
                    System.out.println(recipe.getId() + " - " + recipe.getName());
                }
            }

            System.out.print("Enter Recipe ID: ");
            int id = Integer.parseInt(sc.nextLine());

            Recipe selected = findRecipe(meals, id, category);

            if (selected == null) {
                System.out.println("Invalid Recipe ID!");
                return;
            }

            plan.addMeal(category, selected);
        }

        weeklyPlan.put(day, plan);

        System.out.println("Meal Plan Created Successfully!");
        plan.displayPlan();
    }

    // Search meal plan
    public void searchMealPlan(Scanner sc) {

        System.out.print("Enter Day to Search: ");
        String day = sc.nextLine();

        MealPlan plan = weeklyPlan.get(day);

        if (plan == null) {
            System.out.println("Meal Plan Not Found!");
        } else {
            plan.displayPlan();
        }
    }

    // Update meal plan
    public void updateMealPlan(ArrayList<Recipe> meals, Scanner sc) {

        System.out.print("Enter Day to Update: ");
        String day = sc.nextLine();

        if (!weeklyPlan.containsKey(day)) {
            System.out.println("Meal Plan Not Found!");
            return;
        }

        MealPlan plan = weeklyPlan.get(day);

        System.out.println("1. Breakfast");
        System.out.println("2. Lunch");
        System.out.println("3. Dinner");
        System.out.println("4. Snacks");

        System.out.print("Select Category: ");
        int choice = Integer.parseInt(sc.nextLine());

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

        for (Recipe recipe : meals) {
            if (recipe.getCategory().equalsIgnoreCase(category)) {
                System.out.println(recipe.getId() + " - " + recipe.getName());
            }
        }

        System.out.print("Enter New Recipe ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Recipe selected = findRecipe(meals, id, category);

        if (selected == null) {
            System.out.println("Invalid Recipe ID!");
            return;
        }

        plan.addMeal(category, selected);

        System.out.println("Meal Plan Updated Successfully!");
        plan.displayPlan();
    }

    // Delete meal plan
    public void deleteMealPlan(Scanner sc) {

        System.out.print("Enter Day to Delete: ");
        String day = sc.nextLine();

        if (weeklyPlan.containsKey(day)) {
            weeklyPlan.remove(day);
            System.out.println("Meal Plan Deleted Successfully!");
        } else {
            System.out.println("Meal Plan Not Found!");
        }
    }

    // View weekly plan
    public void viewWeeklyPlan() {

        String[] days = {
            "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"
        };

        for (String day : days) {

            MealPlan plan = weeklyPlan.get(day);

            if (plan != null) {
                plan.displayPlan();
            } else {
                System.out.println(day + " : Meal Plan Not Created");
            }
        }
    }

    // Find recipe by ID and category
    private Recipe findRecipe(ArrayList<Recipe> meals,
                              int id,
                              String category) {

        for (Recipe recipe : meals) {

            if (recipe.getId() == id &&
                recipe.getCategory().equalsIgnoreCase(category)) {

                return recipe;
            }
        }

        return null;
    }

    // Return weekly plan
    public HashMap<String, MealPlan> getWeeklyPlan() {
        return weeklyPlan;
    }

    // Load weekly plan
    public void setWeeklyPlan(HashMap<String, MealPlan> weeklyPlan) {
        this.weeklyPlan = weeklyPlan;
    }
}
