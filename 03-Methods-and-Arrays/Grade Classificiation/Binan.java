// riu binan
// 12bobola
// nov 17 2026

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int pass = 0;
        int fail = 0;
        
        System.out.println("How many grades will you input?");
        int size = input.nextInt();
        
        int[] grade = new int[size];
        
        for (int i = 0; i < size; i++) {
            System.out.println("Enter grade " + (i + 1) + ": ");
            grade[i] = input.nextInt();
            
        if (grade[i] >= 75) {
            pass++;
        } else {
            fail++;
        }
        }
        
        System.out.println("Results:");
        System.out.printf("Pass: %d%n", pass);
        System.out.printf("Fail: %d", fail);
    }
}