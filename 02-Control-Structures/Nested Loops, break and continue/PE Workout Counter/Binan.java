//riu binan 12bobola

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String exercise = input.nextLine();
        int sets = input.nextInt();
        int reps = input.nextInt();
        
        System.out.println("Exercise: " + exercise);
        
        for (int i = 1; i <= sets; i++) {
            System.out.print("Set " + i + ":");
            for (int r = 1; r <= reps; r++) {
                System.out.print(" " + r);
            }
            System.out.println();
        }
        System.out.println("Total Reps: " + (sets * reps));
    }
}