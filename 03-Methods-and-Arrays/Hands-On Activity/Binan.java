// riu binan
// 12 bobola
// nov 17 2026

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int[] number = new int[6];
        
        for (int i = 1; i < 6; i++) {
            number[i] = input.nextInt();
        }
        
        System.out.printf("Your favorite numbers are:%n");
        
        for (int i = 1; i < 6; i++) {
            System.out.printf("Number %d: %d%n", i, number[i]);
        }
    }
}