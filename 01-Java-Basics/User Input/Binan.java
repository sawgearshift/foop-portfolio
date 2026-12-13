// riu binan 12bobola oct. 14 2026

import java.util.Scanner;

public class Binan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        
        System.out.print("Enter your Written Work Score: ");
        final double writWork = input.nextDouble();
        
        System.out.print("Enter your Performance Task Score: ");
        final double perfTask = input.nextDouble();
        
        final double gradeBefore = (writWork * 0.20) + (perfTask * 0.50);
        final double scoreNeeded = (75 - gradeBefore) / 0.30;
        final double highestGrade = (100 * 0.30) + gradeBefore;
        
        System.out.printf("%nName: %s", name);
        System.out.printf("%nWritten Work: %.2f", writWork);
        System.out.printf("%nPerformance Task: %.2f", perfTask);
        
        System.out.printf("%nGrade Before Exam: %.2f", gradeBefore);
        System.out.printf("%nExam Score Needed: %.2f", scoreNeeded);
        System.out.printf("%nHighest Possible Grade: %.2f", highestGrade);
    }
}