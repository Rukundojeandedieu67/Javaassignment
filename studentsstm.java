package m.studentgradingsstm;
import java.util.Scanner;

public class studentsstm {
			
		   public static void main(String[] args) {
		        Scanner ur = new Scanner(System.in);

		        int totalStudents = 0;
		        int passes = 0;
		        int fails = 0;

		        System.out.println("Enter student marks (0–100). Enter -1 to stop.");

		        //  While loop to input
		        while (true) {
		            System.out.print("Enter marks: ");
		            int marks = ur.nextInt();

		            if (marks == -1) { 
		                break;
		            }

		            if (marks < 0 || marks > 100) {
		                System.out.println("❌ Invalid marks! Please enter between 0–100.");
		                continue; 
		            }

		            totalStudents++; // count student

		            //  Assign grades
		            if (marks >= 80) {
		                System.out.println("Grade: A");
		                passes++;
		            } else if (marks >= 70) {
		                System.out.println("Grade: B");
		                passes++;
		            } else if (marks >= 60) {
		                System.out.println("Grade: C");
		                passes++;
		            } else if (marks >= 50) {
		                System.out.println("Grade: D");
		                passes++;
		            } else {
		                System.out.println("Grade: F");
		                fails++;
		            }
		        }

		        // report
		        System.out.println("\n===== CLASS SUMMARY =====");
		        System.out.println("Total Students: " + totalStudents);
		        System.out.println("Passed: " + passes);
		        System.out.println("Failed: " + fails);

		        if (totalStudents > 0) {
		            double passRate = ((double) passes / totalStudents) * 100;
		            System.out.printf("Pass Rate: %.2f%%\n", passRate);
		        } else {
		            System.out.println("No student data entered.");
		        }
		        System.out.println("==========================");
		    }
		}






