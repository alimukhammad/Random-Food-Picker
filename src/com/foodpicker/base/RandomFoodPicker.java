package com.foodpicker.base;
import java.util.*;
//import all the necessary tools


public class RandomFoodPicker {
    //create a map to store recipes and their ingredients
    protected Map<String, List<String>> recipes = new HashMap<>(); //attribute

    //method to add recipe to the map
    public void addRecipe(String recipe, List<String> ingredients){ 
        //putting recipe and ingredients to the map
        recipes.put(recipe, ingredients);
    }
    //method to list all recipes
    public void listRecipes() {
        //checking if the map is empty
        if (recipes.isEmpty()) {
            //print to console
            System.out.println("No recipes available. Please add some recipe!");
        //if the map is not empty
        } else {
            //print to console
            System.out.println("Recipes:");
            //loop through the map and print each recipe with ingredients
            for (Map.Entry<String, List<String> > entry : recipes.entrySet()) {
                //printing in the console
                System.out.println("- " + entry.getKey() + " (Ingredients: " + entry.getValue() + ")");
            }
        }
    }

    public void randomRecipe(){
        //checking if the recipes is empty
        if (recipes.isEmpty()){
            //printing in the console
            System.out.println("No recipes available. Please add some recipe!");
            return;
        }

        //assigning all the keys from the recipes map to the recipeList variable
        List<String> recipeList =new ArrayList<>(recipes.keySet());
        //from the recipeList variable getting random index and assigning it to randomPick variable
        String randomPick = recipeList.get(new Random().nextInt(recipeList.size()));
        //printing in the console
        System.out.println("Random Pick: " + randomPick + "(Ingredients: " + recipes.get(randomPick) + ")");
    }

    public void findByIngredients(List<String> userIngredients){
        boolean found = false;
        //loop through the recipes map
        for (Map.Entry<String, List<String>> entry : recipes.entrySet()){
            //if userIngredients contains all the ingredients from the entry value 
            if(userIngredients.containsAll(entry.getValue())){
                //printing in the console
                System.out.println("Recipe found: " + entry.getKey() + " (Ingredients: " + entry.getValue() + ")" );
                //if recipe is found change found variable to true
                found = true;
            }
        }
        //if found variable is false
        if(!found){
            //printing in the console
            System.out.println("No recipe matches the given ingredients.");
        }
    }
}
