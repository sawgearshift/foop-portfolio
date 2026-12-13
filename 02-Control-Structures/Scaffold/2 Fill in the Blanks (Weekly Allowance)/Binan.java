//riu binan 12bobola

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
        final int SCHOOL_DAYS = 5;
        
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double weeklyAllowance = input.nextDouble();
        double dailyAllowance = weeklyAllowance / SCHOOL_DAYS;
        
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance: P%.2f%n", weeklyAllowance);
        System.out.printf("Daily Allowance: P%.2f%n", dailyAllowance);
        input.close();
    }
}