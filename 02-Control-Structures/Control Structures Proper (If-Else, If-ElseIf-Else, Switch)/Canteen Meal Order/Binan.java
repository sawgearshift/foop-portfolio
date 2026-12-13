//riu binan 12bobola

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    int mealNumber = input.nextInt();
    input.nextLine();
    int quantity = input.nextInt();
    
    String meal;
    double price;
    
    if (mealNumber >= 1 && mealNumber <= 4) {
    switch (mealNumber) {
    case 1:
        meal = "Chicken Adobo with Rice";
        price = 65.00;
        System.out.printf("Meal: %s%n", meal);
    break;
    case 2:
        meal = "Pork Sinigang with Rice";
        price = 75.00;
        System.out.printf("Meal: %s%n", meal);
        break;
    case 3:
        meal = "Pancit Canton";
        price = 45.00;
        System.out.printf("Meal: %s%n", meal);
        break;
    case 4:
        meal = "Tortang Talong with Rice";
        price = 55.00;
        System.out.printf("Meal: %s%n", meal);
        break;
    default:
        price = 0;
        }
    
    double total = price * quantity;
    
    System.out.printf("Price: P%.2f%n", price);
    System.out.printf("Quantity: %d%n", quantity);
    System.out.printf("Total P%.2f%n", total);
    
        }
    else {
        System.out.print("Invalid meal number.");
    }
    }
}