
import java.io.Serializable;
import java.util.HashMap;

public class MealPlan implements Serializable {

    private String day;
    private HashMap<String, Recipe> dailyMeals;

    public MealPlan(String day) {
        this.day = day;
        dailyMeals = new HashMap<String, Recipe>();
    }

    public void addMeal(String category, Recipe recipe) {
        dailyMeals.put(category, recipe);
    }

    public Recipe getMeal(String category) {
        return dailyMeals.get(category);
    }

    public String getDay() {
        return day;
    }

    public void displayPlan() {
        System.out.println("\nMeal Plan for " + day);

        String[] categories = {"Breakfast", "Lunch", "Dinner", "Snacks"};

        for (String category : categories) {

            Recipe recipe = dailyMeals.get(category);

            System.out.println("\n" + category + ":");

            if (recipe != null) {
                System.out.println(recipe.getName());
            } else {
                System.out.println("Not Planned");
            }
        }
    }
}
