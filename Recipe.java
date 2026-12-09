
import java.io.Serializable;  //object ko file me save krta h

public class Recipe implements Serializable {

    private int id;
    private String name;
    private String category;
    private String ingredients;
    private int preparationTime;

    public Recipe(int id, String name, String category, String ingredients, int preparationTime) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.ingredients = ingredients;
        this.preparationTime = preparationTime;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getIngredients() {
        return ingredients;
    }

    public int getPreparationTime() {
        return preparationTime;
    }

    public void displayRecipe() {
        System.out.println("Recipe ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Ingredients: " + ingredients);
        System.out.println("Preparation Time: " + preparationTime + " minutes");
    }
}
