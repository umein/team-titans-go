package admin;

import java.util.Scanner;

public class AdminMain {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        AdminMain program = new AdminMain();

        try {
            program.run();
        } catch (Exception ex){
            ex.printStackTrace();
        }
    }

    public void run(){
        lessonSubMenu();

    }

    public void showMainMenu(){

        while(true) {
            System.out.println("\nWelcome to ADAL!");
            System.out.println("Main Menu:");
            System.out.println("[1] Search Topic \n[2] Show Topics \n[3] Exit");
            System.out.print("Enter you choice: ");

            int choice = 0;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException nfe){
                System.out.println("Make sure to enter a valid number.");
                showMainMenu();
            }

            switch (choice) {
                case 1:
                    // METHOD CALL FOR SEARCH TOPIC
                    break;
                case 2:
                    // METHOD CALL TO DISPLAY TOPICS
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


    /**
     * METHOD PARAMETERS/RETURN TYPE ARE EDITABLE
     */
    public void displayTopics(){
        // CODE FOR DISPLAY TOPICS FROM SQL
        displayLessons();
    }

    /**
     * METHOD PARAMETERS/RETURN TYPE ARE EDITABLE
     */
    public void displayLessons(){
        // CODE FOR DISPLAY LESSONS FROM SQL
        lessonSubMenu();
    }

    /**
     * TO ADD VIDEOLESSON PARAMETER SINCE WALA PA NAMAN REF CLASS
     */
    public void lessonSubMenu(){
        System.out.println("\nlesson.getTitle()");
        System.out.println("[1] View Assessment \n[2] View Assessment Result \n[3] Manage Questions " +
                "\n[4] Back \n[5] Go Back To Main Menu");
        System.out.print("Enter your choice: ");

        int choice = 0;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException nfe){
            System.out.println("Make sure to enter a valid number.");
            lessonSubMenu();
        }

        switch (choice) {
            case 1:
                // METHOD CALL TO VIEW ASSESSMENT
                break;
            case 2:
                // METHOD CALL TO VIEW ASSESSMENT RESULTS
                break;
            case 3:
                manageQuestionsMenu();
               break;
            case 4:
                displayLessons();
                break;
            case 5:
                showMainMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
        }
    }

    public void manageQuestionsMenu(){
        System.out.println("\nManage Questions");
        System.out.println("[1] Add Question \n[2] Edit Question \n[3] Delete Question " +
                "\n[4] Back \n[5] Go Back to Topic Menu \n[6] Go Back to Main Menu");
        System.out.print("Enter your choice: ");

        int choice = 0;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException nfe){
            System.out.println("Make sure to enter a valid number.");
            manageQuestionsMenu();
        }

        switch (choice) {
            case 1:
                // METHOD CALL TO ADD QUESTION
                break;
            case 2:
                // METHOD CALL TO EDIT QUESTION
                break;
            case 3:
                // METHOD CALL TO DELETE QUESTION
                break;
            case 4:
                lessonSubMenu();
                break;
            case 5:
                displayTopics();
                break;
            case 6:
                showMainMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
        }


    }

}
