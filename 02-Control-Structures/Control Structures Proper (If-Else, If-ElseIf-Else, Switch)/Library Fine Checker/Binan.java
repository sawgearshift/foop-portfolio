//riu binan 12bobola

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        char type = input.next().charAt(0);
        int days = input.nextInt();
        double ratePerDay;
        
        System.out.println("Borrower: " + name);
        System.out.println("Days Overdue: " + days);
        
        if (type == 'R') {
            ratePerDay = 20.00;
        }
        else if (type == 'F') {
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        double fine = ratePerDay * days;
        
        System.out.printf("Fine: P%.2f%n", fine);
        
        if (fine >= 100.00) {
            System.out.printf("Borrowing: Suspended");
        }
        else {
            System.out.print("Borrowing: Allowed");
        }
    }
}