package com.foodpicker;

import com.foodpicker.base.RandomFoodPicker;
import com.foodpicker.categories.Breakfast;
import com.foodpicker.categories.Lunch;
import com.foodpicker.categories.Dinner;
//importing all the classes

//importing utilities and scanner
import java.util.*;
//creating main class
public class MainApp {
    //creating main method
    public static void main(String[] args) {
        //screating scanner object and assigning it to variable sc
        Scanner sc = new Scanner(System.in);

        //creating objects for breakfast category and assigning it to the breakfast variable
        Breakfast breakfast = new Breakfast();
        //creating objects for lunch category and assigning it to the lunch variable
        Lunch lunch = new Lunch();
        //creating objects for dinner category and assigning it to the dinner variable
        Dinner dinner = new Dinner();

        //creating always true loop
        while(true){
            // printing in the console
            System.out.println("--------- Random Food Picker ---------");
            System.out.println("1. Breakfast");
            System.out.println("2. Lunch");
            System.out.println("3. Dinner");
            System.out.println("4. Exit");
            System.out.print("Select a category (1-4): ");
            //initializing choice variable and assigning user input to it
            int choice = sc.nextInt();
            //capturing the new line 
            sc.nextLine(); 
            //declaring RandomFoodPicker object picker variable 
            RandomFoodPicker picker;
            //creting if condition to check user input is equal to 1
            if(choice == 1) {
                //if true assigning breakfast object to picker variable
                picker = breakfast;
                //creting else if condition to check user input is equal to 2
            }else if (choice == 2){
                //if true assigning lunch object to picker variable
                picker = lunch;
                //creting else if condition to check user input is equal to
            }else if(choice == 3){
                //if true assigning dinner object to picker variable
                picker = dinner;
                //creting else condition if none of the above conditions work
            }else{
                //print exiting in the console
                System.out.println("Exiting...");
                //breaking the loop
                break;
            }
            
            //printing in the console
            System.out.println("\nRandom Food Picker : ");
            System.out.println("0. If you want to exit");
            System.out.println("1. Select from Recipes List");
            System.out.println("2. Random select");
            System.out.println("3. Recipe from ingredients");
            System.out.println("4. Add Recipe");
            System.out.println("Choose: -------");
            //initializing options variable and assigning user input to it
            int options = sc.nextInt();
            //capturing the new line
            sc.nextLine();
            //if user input is equal to 0
            if (options == 0){
                System.out.println("Exiting...");
                break;
            }
           //creating switch case for options variable
            switch(options){
                //if user input is equal to 1
                case 1:
                //calling listRecipes method from object picker variable
                    picker.listRecipes();
                    //breaking the case
                    break;
                //if user input is equal to 2
                case 2:
                //calling randomRecipes method from object picker variable
                    picker.randomRecipe();
                    //breaking the case
                    break;
                //if user input is equal to 3
                case 3:
                    //printing in the console
                    System.out.println("Enter ingredients (comma separated): ");
                    //initializing ingr variable and assigning user input and split it by comma
                    String[] ingr = sc.nextLine().split(",");
                    //creating new list of string and assigning it to ingrList variable
                    List<String> ingrList = new ArrayList<>();
                    //creating for loop to iterate through ingr variable
                    for (String i : ingr){ 
                        //adding each item from ingr variable to ingrList variable after trimming spaces
                        ingrList.add(i.trim());
                    }
                    //calling findByIngredients method from object picker variable and passing ingrList variable to it
                    picker.findByIngredients(ingrList);
                    //breaking the case
                    break; 
                //if user input is equal to 4
                case 4:
                    //printing in the console
                    System.out.println("Enter recipe name: ");
                    //initializing recipe variable and assigning user input to it
                    String recipe = sc.nextLine();
                    //printing in the console
                    System.out.println("Enter ingredients ex: Potato,Tomato,Pickle (no space needed between): ");
                    //initializing items variable and assigning user input and split it by comma
                    String[] items = sc.nextLine().split(",");
                    //creating new list of string and assigning it to itemList variable
                    List<String> itemList = new ArrayList<>();
                    //creating for loop to iterate through items variable
                    for (String item : items) {
                        //adding each item from items variable to itemList variable after trimming spaces
                        itemList.add(item.trim());
                    }
                    //calling addRecipe method from object picker variable and passing recipe and itemList variables to it
                    picker.addRecipe(recipe, itemList);
                    System.out.println("Recipe added successfully!");
                    break;
                default:
                    //if none of the above cases work
                    System.out.println("Invalid choice. Try again.");
                    //needs work

            }
        }
        //closing the scanner object
        sc.close();
    }
}
