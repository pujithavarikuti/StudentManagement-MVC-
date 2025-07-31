
package studentmanagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentController controller = new StudentController();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n--- Student Management Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
	            switch (choice) {
	                case 1:
	                    controller.createStudent();
	                    break;
	                case 2:
	                    controller.displayStudents();
	                    break;
	                case 3:
	                    running = false;
	                    System.out.println("Exiting application. Goodbye!");
	                    break;
	                default:
	                    System.out.println("Please enter a valid choice (1-3).");
	            }
	        }

	     scanner.close();
	}
}
