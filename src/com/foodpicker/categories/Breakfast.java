package com.foodpicker.categories;
import com.foodpicker.base.RandomFoodPicker;
import java.util.*;

public class Breakfast extends RandomFoodPicker {
    public Breakfast() {
        // Recipe initialization -- need to make this dynamic later / bidirectional
        addRecipe("Pancakes", Arrays.asList("Flour", "Eggs", "Milk", "Sugar", "Baking Powder"));
        addRecipe("Omelette", Arrays.asList("Eggs", "Cheese", "Spinach", "Tomato"));
        addRecipe("Fruit Smoothie", Arrays.asList("Banana", "Strawberries", "Yogurt", "Honey"));
    }
}
