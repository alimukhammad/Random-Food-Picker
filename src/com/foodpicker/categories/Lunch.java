package com.foodpicker.categories;
import com.foodpicker.base.RandomFoodPicker;
import java.util.*;

public class Lunch extends RandomFoodPicker {
    public Lunch(){
        // recipe initialization
        addRecipe("Grilled Chicken Salad", Arrays.asList("Chicken Breast", "Lettuce", "Tomato", "Cucumber", "Olive Oil"));
        addRecipe("Turkey Sandwich", Arrays.asList("Turkey", "Whole Grain Bread", "Lettuce", "Tomato", "Mustard"));
        addRecipe("Veggie Wrap", Arrays.asList("Tortilla", "Hummus", "Bell Peppers", "Spinach", "Carrots"));
    }
}
