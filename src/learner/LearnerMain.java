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
                    showTopicMenu();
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
        System.out.println("\nTopic");
        System.out.println("[1] Search Topic \n[2] Show Topics \n[3] Back ");
        System.out.println("Enter your choice: ");

        int choice = 0;

        try {
         choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException nfe) {
            System.out.println("Make sure to enter a valid number.");
            showTopicMenu();
        }

        switch (choice) {
            case 1:
                // METHOD CALL FOR SEARCH TOPIC
                break;
            case 2:
                displayTopicLists();
                break;
            case 3:
                showMainMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
        }
    }

    public void displayTopicLists() {
        // CODE FOR DISPLAY TOPICS FROM SQL
        showTopicSubMenu();
    }

    public void showTopicSubMenu() {
        System.out.println("\ntopic.getTitle()");
        System.out.println("[1] Show Lessons \n[2] Back \n [3] Go Back to Main Menu ");
        System.out.println("Enter your choice: ");

        int choice = 0;

        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException nfe) {
            System.out.println("Make sure to enter a valid number.");
            showTopicSubMenu();
        }

        switch (choice) {
            case 1:

                break;
            case 2:
                showTopicMenu();
                break;
            case 3:
                showMainMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
        }
    }

    public void displayLessonLists() {
        // CODE FOR DISPLAY LESSONS FROM SQL
        showLessonSubMenu();
    }

    public void showLessonSubMenu() {
        System.out.println("\n");
        System.out.println("[1] Video Lesson \n[2] Back");
        System.out.println("Enter your choice: ");

        int choice = 0;

        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException nfe) {
            System.out.println("Make sure to enter a valid number.");
            showLessonSubMenu();
        }

        switch (choice) {
            case 1:
                // METHOD CALL FOR VIDEO LESSON
                break;
            case 2:
                showTopicSubMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
        }
    }
}
