package learner;

import java.util.Scanner;

public class LearnerMain {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        LearnerMain program = new LearnerMain();

        try {
            program.run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void run() {
    }

    public void showMainMenu() {

        while (true) {
            System.out.println("\nWelcome to ADAL!");
            System.out.println("Enter User ID: ");
            System.out.println("Enter User Name: ");
            System.out.println("Main Menu: ");
            System.out.println("[1] Topic \n[2] View Profile \n[3] Exit");
            System.out.print("Enter you choice: ");

            int choice = 0;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException nfe) {
                System.out.println("Make sure to enter a valid number.");
                showMainMenu();
            }

            switch (choice) {
                case 1:
                    // METHOD CALL FOR TOPIC LISTS
                    break;
                case 2:
                    // METHOD CALL TO DISPLAY PROFILE
                    break;
                case 3:
                    System.out.println("Thanks for using ADAL!");
                    System.out.println("Exiting the program...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }
    }

    public void showTopicMenu() {

    }
}
