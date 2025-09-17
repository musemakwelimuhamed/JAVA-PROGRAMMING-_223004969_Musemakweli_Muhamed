package studentgradingsystem;

public class studentgrading {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        // Counters
        int totalStudents = 0;
        int passCount = 0;
        int failCount = 0;

        while (true) {
            System.out.print("Enter student's mark (0-100) or -1 to stop: ");
            int mark;

            // Input validation
            if (sc.hasNextInt()) {
                mark = sc.nextInt();
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // clear invalid input
                continue;
            }

            // Check sentinel value
            if (mark == -1) {
                break;
            }

            // Validate mark range
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark! Enter a number between 0 and 100.");
                continue;
            }

            // Increment total students
            totalStudents++;

            // Determine grade
            char grade;
            if (mark >= 80) {
                grade = 'A';
            } else if (mark >= 70) {
                grade = 'B';
            } else if (mark >= 60) {
                grade = 'C';
            } else if (mark >= 50) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            // Print student's grade
            System.out.println("Student " + totalStudents + "'s grade: " + grade);

            // Update pass/fail counters
            if (mark >= 50) {
                passCount++;
            } else {
                failCount++;
            }
        }

        // Print summary report
        System.out.println("\n--- Summary Report ---");
        System.out.println("Total students: " + totalStudents);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + failCount);

        if (totalStudents > 0) {
            double passRate = (double) passCount / totalStudents * 100;
            System.out.printf("Class pass rate: %.2f%%\n", passRate);
        } else {
            System.out.println("No student data was entered.");
        }

        sc.close();
    }
}

	}

}
