// riu binan

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String item = input.nextLine();
        double price = input.nextDouble();
        double weekly = input.nextDouble();
        
        double total = 0;
        int week = 0;
        
        while (total < price) {
            week++;
            total += weekly;
            System.out.printf("Week %d: P%.2f%n", week, total);
        }
        
        double extraMoney = total - price;
        
        System.out.println("Item: " + item);
        System.out.println("Weeks needed: " + week);
        System.out.printf("Extra Money: P%.2f%n", extraMoney);
    }
}