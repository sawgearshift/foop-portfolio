// riu binan 12bobola

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    String name = input.nextLine();
    int grade1 = input.nextInt();
    int grade2 = input.nextInt();
    int grade3 = input.nextInt();
    int grade4 = input.nextInt();

    double average = (double) (grade1 + grade2 + grade3 + grade4) / 4;
    
    System.out.println("Name: " + name);
    System.out.printf("Average: %.2f%n", average);
    
    if (average >= 90) {
        System.out.printf("Descriptor: Outstanding%n");
    }
    else if (average >= 85 && average < 90) {
        System.out.printf("Descriptor: Very Satisfactory%n");
    }
    else if (average >= 80 && average < 85) {
        System.out.printf("Descriptor: Satisfactory%n");
    }
    else if (average >= 75 && average < 80) {
        System.out.printf("Descriptor: Fairly Satisfactory%n");
    }
    else {
        System.out.printf("Descriptor: Did Not Meet Expectations%n");
    }
    
    if (average >= 75) {
        System.out.printf("Remarks: Passed%n");
    }
    else {
        System.out.printf("Remarks: Failed%n");
    }
    
    if (average >= 98) {
        System.out.printf("Honor: With Highest Honors");
    }
    else if (average >= 95 && average < 98) {
        System.out.printf("Honor: With High Honors");
    }
    else if (average >= 90 && average < 95) {
        System.out.printf("Honor: With Honors");
    }
    else {
        System.out.printf("Honor: None");
    }
}
}