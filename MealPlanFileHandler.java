
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.HashMap;

public class MealPlanFileHandler {

    private static final String FILE_NAME = "mealplans.dat";

    // Save meal plans permanently
    public static void saveMealPlans(HashMap<String, MealPlan> weeklyPlan) {

        try {

            FileOutputStream file = new FileOutputStream(FILE_NAME);

            ObjectOutputStream output = new ObjectOutputStream(file);

            output.writeObject(weeklyPlan);

            output.close();
            file.close();

            System.out.println("Meal Plans Saved Successfully!");

        } catch (IOException e) {
    System.out.println("Error while saving meal plans!");
    e.printStackTrace();
}
    }

    // Load saved meal plans
    public static HashMap<String, MealPlan> loadMealPlans() {

        try {

            FileInputStream file = new FileInputStream(FILE_NAME);

            ObjectInputStream input = new ObjectInputStream(file);

            Object obj = input.readObject();

            input.close();
            file.close();

            if (obj instanceof HashMap<?, ?>) {

                HashMap<?, ?> data = (HashMap<?, ?>) obj;

                HashMap<String, MealPlan> weeklyPlan =
                    new HashMap<String, MealPlan>();

                for (Object key : data.keySet()) {

                    Object value = data.get(key);

                    if (key instanceof String &&
                        value instanceof MealPlan) {

                        weeklyPlan.put(
                            (String) key,
                            (MealPlan) value
                        );
                    }
                }

                System.out.println("Meal Plans Loaded Successfully!");

                return weeklyPlan;
            }

            System.out.println("Invalid Saved Data!");

            return new HashMap<String, MealPlan>();

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("No Previous Meal Plans Found!");

            return new HashMap<String, MealPlan>();
        }
    }
}
