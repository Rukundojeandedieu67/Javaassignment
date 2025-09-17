package my.attendance;
import java.util.Scanner;

public class attendance {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			        Scanner sc = new Scanner(System.in);

			        // Step 1: Ask for class size
			        System.out.print("Enter total number of students in the class: ");
			        int classSize = sc.nextInt();

			        // Step 2: Array to store attendance (max 30 days)
			        int[] attendance = new int[30];
			        int days = 0;

			        String choice;

			        // Step 2: Do-while loop for daily attendance
			        do {
			            System.out.print("Enter number of students present on Day " + (days + 1) + ": ");
			            attendance[days] = sc.nextInt();
			            days++;

			            if (days >= 30) {
			                System.out.println("Maximum of 30 days reached!");
			                break;
			            }

			            System.out.print("Do you want to enter attendance for another day? (yes/no): ");
			            sc.nextLine(); // consume leftover newline
			            choice = sc.nextLine().toLowerCase();
			        } while (choice.equals("yes"));

			        // Step 3: Process data
			        int totalAttendance = 0;
			        int lowAttendanceDays = 0;

			        for (int i = 0; i < days; i++) {
			            totalAttendance += attendance[i];
			            if (attendance[i] < (classSize / 2.0)) {
			                lowAttendanceDays++;
			            }
			        }

			        double averageAttendance = (days > 0) ? (double) totalAttendance / days : 0;
			        double lowAttendancePercentage = (days > 0) ? (lowAttendanceDays * 100.0) / days : 0;

			        // Step 4: Print report
			        System.out.println("\n===== ATTENDANCE REPORT =====");
			        System.out.printf("%-10s %-20s\n", "Day", "Students Present");
			        for (int i = 0; i < days; i++) {
			            System.out.printf("%-10d %-20d\n", (i + 1), attendance[i]);
			        }

			        System.out.println("-----------------------------");
			        System.out.printf("Average Attendance: %.2f\n", averageAttendance);
			        System.out.printf("Days with Low Attendance (<50%%): %d (%.2f%%)\n", lowAttendanceDays, lowAttendancePercentage);
			        System.out.println("=============================");
			    }
			


		}




