package com.foodpicker.categories;
import com.foodpicker.base.RandomFoodPicker;
import java.util.*;

public class Dinner extends RandomFoodPicker {
    //logic    
    public Dinner(){
        // recipe initialization
        addRecipe("Spaghetti Bolognese", Arrays.asList("Spaghetti", "Ground Beef", "Tomato Sauce", "Onion", "Garlic"));
        addRecipe("Grilled Salmon", Arrays.asList("Salmon Fillet", "Lemon", "Asparagus", "Olive Oil", "Garlic"));
        addRecipe("Vegetable Stir Fry", Arrays.asList("Broccoli", "Bell Peppers", "Carrots", "Soy Sauce", "Ginger"));
    }
}
