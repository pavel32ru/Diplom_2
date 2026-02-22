package praktikum.models;

import java.util.List;

public class IngredientsIds {
    private List<String> ingredients;

    public IngredientsIds(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public IngredientsIds() {}

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }
}