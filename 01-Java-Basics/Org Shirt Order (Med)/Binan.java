//riu binan 12bobola oct. 14 2026

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int quantity = input.nextInt();
        input.nextLine();
        
        String name = input.nextLine();
        
        char size = input.next().charAt(0);
        
        double paid = input.nextDouble();

        int packs = quantity / 5;
        int loose = quantity % 5;
        double total = quantity * 285.00;
        boolean fullyPaid = paid >= total;
        double balance = (total - paid);
        int percent = (int)(paid / total * 100);
        
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", size);
        System.out.printf("Shirts: %d%n", quantity);
        System.out.printf("Packs of 5: %d%n", packs);
        System.out.printf("Loose Shirts: %d%n", loose);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percent);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
    }
}