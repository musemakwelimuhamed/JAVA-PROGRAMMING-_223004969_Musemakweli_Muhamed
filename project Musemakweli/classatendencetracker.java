import java.util.Scanner;

public class AttendanceTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask for total number of students
        System.out.print("Enter total number of students in the class: ");
        int totalStudents = sc.nextInt();

        int[] attendance = new int[30]; // max 30 days
        int dayCount = 0;
        String more;

        // Record attendance using do-while loop
        do {
            if (dayCount >= 30) {
                System.out.println("Maximum of 30 days reached.");
                break;
            }

            System.out.print("Enter number of students present on day " + (dayCount + 1) + ": ");
            int present = sc.nextInt();

            if (present < 0 || present > totalStudents) {
                System.out.println("Invalid number! Must be between 0 and " + totalStudents);
                continue;
            }

            attendance[dayCount] = present;
            dayCount++;

            System.out.print("Do you want to enter attendance for another day? (yes/no): ");
            more = sc.next();
        } while (more.equalsIgnoreCase("yes"));

        // Calculate total attendance and average
        int totalPresent = 0;
        int lowAttendanceDays = 0;
        for (int i = 0; i < dayCount; i++) {
            totalPresent += attendance[i];
            if (attendance[i] < totalStudents / 2.0) {
                lowAttendanceDays++;
            }
        }

        double averageAttendance = (double) totalPresent / dayCount;

        // Print attendance table
        System.out.println("\n--- Attendance Record ---");
        for (int i = 0; i < dayCount; i++) {
            System.out.println("Day " + (i + 1) + " → " + attendance[i] + " present");
        }

        // Print summary
        System.out.printf("\nAverage attendance: %.2f students\n", averageAttendance);
        double lowAttendancePercentage = (double) lowAttendanceDays / dayCount * 100;
        System.out.printf("Percentage of days with low attendance (<50%%): %.2f%%\n", lowAttendancePercentage);

        sc.close();
    }
}
