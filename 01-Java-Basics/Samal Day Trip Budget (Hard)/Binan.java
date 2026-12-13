// riu binan 12bobola oct. 15 2026

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // System.out.print("Leader Name: ");
        String leaderName = input.nextLine();
        
        // System.out.print("Group Size: ");
        int groupSize = input.nextInt();
        
        // System.out.print("Total Travel Time: ");
        int totalTime = input.nextInt();
        
        // System.out.print("Budget Per Person: ");
        int budget = input.nextInt();
        
        double fare = groupSize * 60.00;
        double beachEntrance = groupSize * 150.00;
        double cottage = 1500.00;
        
        double total = fare + beachEntrance + cottage;
        double perPerson = total / groupSize;
        
        int travelHours = totalTime / 60;
        int travelMinutes = totalTime % 60;
        
        int budgetTotal = budget * groupSize;
        
        boolean withinBudget = budgetTotal >= total;
        
        //print
        
        System.out.printf("Day Trip To \"Island Garden City of Samal\"%n");
        System.out.printf("Leader: %s%n", leaderName);
        System.out.printf("Group Size: %d%n", groupSize);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", fare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", beachEntrance);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.printf("Travel Time: %d hr %d min%n", travelHours,travelMinutes);
        System.out.printf("Within Budget: %b%n", withinBudget);
    }
}