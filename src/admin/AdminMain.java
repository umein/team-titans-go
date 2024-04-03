package admin;

import shared.DatabaseConnection;
import shared.Topic;
import shared.VideoLesson;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AdminMain {
    static Scanner scanner = new Scanner(System.in);
    static Connection connection = DatabaseConnection.getConnection();

    public static void main(String[] args) {
        AdminMain program = new AdminMain();

        try {
            program.run();
        } catch (Exception ex){
            ex.printStackTrace();
        }
    }

    public void run(){
        System.out.println("\nWelcome to ADAL!");
        showMainMenu();
    }

    public void showMainMenu(){

        while(true) {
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
                    displayTopics();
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

    public void displayTopics(){
        System.out.println("\nTopics: ");
        try {
            String sql = "SELECT * FROM Topic";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
            int index = 1;
            List<Topic> topics = new ArrayList<>();
            while (resultSet.next()) {
                Topic topic = new Topic(
                        resultSet.getString("topicID"),
                        resultSet.getString("topicTitle"),
                        resultSet.getString("topicDescription"),
                        resultSet.getInt("topicNumber")
                );
                topics.add(topic);
                System.out.println(index++ + ". " + topic.getTopicTitle());
                printDescription(topic.getTopicDescription(), "   ");
            }
            resultSet.close();

            System.out.println("Press 0 to go back");

            int topicChoice;
            try {
                System.out.print("Enter your choice: ");
                topicChoice = Integer.parseInt(scanner.nextLine());
                System.out.println();
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice.");
                displayTopics();
                return;
            }

            if (topicChoice == 0) {
                showMainMenu();
            } else if (topicChoice > 0 && topicChoice <= topics.size()) {
                displayLessons(topics.get(topicChoice - 1));
            } else {
                System.out.println("Invalid choice.");
                displayTopics();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void printDescription(String description, String indent) {
        String[] words = description.split("\\s+");
        StringBuilder line = new StringBuilder(indent + "- ");
        int wordCount = 0;
        for (String word : words) {
            line.append(word).append(" ");
            wordCount++;
            if (wordCount >= 8) {
                System.out.println(line);
                line = new StringBuilder(indent);
                wordCount = 0;
            }
        }
        if (wordCount > 0) {
            System.out.println(line);
        }
    }

    public void displayLessons(Topic topic){
        System.out.println("Lessons for " + topic.getTopicTitle() + ": ");
        try {
            String sql = "SELECT * FROM VideoLesson WHERE topicID = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, topic.getTopicID());
            ResultSet resultSet = statement.executeQuery();
            List<VideoLesson> lessons = new ArrayList<>();
            int index = 1;
            while (resultSet.next()) {
                VideoLesson lesson = new VideoLesson(
                        resultSet.getString("lessonID"),
                        resultSet.getString("topicID"),
                        resultSet.getInt("lessonNumber"),
                        resultSet.getInt("maxScore"),
                        resultSet.getInt("passingScore"),
                        resultSet.getString("videoLink"),
                        resultSet.getString("lessonTitle"),
                        resultSet.getString("lessonDescription")
                );

                lessons.add(lesson);
                String lessonIndex = index + ". ";
                System.out.printf("%-3s%-30s\n", lessonIndex, lesson.getLessonTitle());
                printDescription(lesson.getLessonDescription(), "   ");
                index++;
            }
            resultSet.close();

            int maxIndex = index;
            System.out.println(maxIndex + ". Back");
            System.out.println((maxIndex + 1) + ". Go Back to Main Menu");
            System.out.print("Enter your choice: ");

            int lessonChoice;
            try {
                lessonChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice.");
                displayLessons(topic);
                return;
            }

            if (lessonChoice == maxIndex) {
                displayTopics();
            } else if (lessonChoice == maxIndex + 1) {
                showMainMenu();
            } else if (lessonChoice > 0 && lessonChoice < maxIndex) {
                lessonSubMenu();
            } else {
                System.out.println("Invalid choice.");
                displayLessons(topic);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * TO ADD VIDEOLESSON PARAMETER SINCE WALA PA NAMAN REF CLASS
     */
    public void lessonSubMenu(){
        System.out.println("\nlesson.getTitle()");
        System.out.println("[1] View Attempt \n[2] View Attempt Result \n[3] Manage Questions " +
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
                viewAssessmentResult();
                break;
            case 3:
                manageQuestionsMenu();
               break;
            case 4:
                //displayLessons
                break;
            case 5:
                showMainMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
        }
    }

    public void viewAssessmentResult() {
        // displays the user assessment results
        //

        // Allows the user to search for an assessment result
        //
        searchAssessmentResult();
    }

    /**
     * TO BE REVIEWED
     */
    public static void searchAssessmentResult() {

        while (true) {
            System.out.println("Press 1 to Search Assessment Result... \nPress 2 to Go Back...");
            System.out.print("Enter your choice: ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            }  catch (NumberFormatException e) {
                System.out.println("Make sure to enter a valid number.");
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter User ID to search assessment result: ");
                    int userID = scanner.nextInt();
                    try {
                        String sql = "SELECT ATTEMPT.*, SCORE FROM ATTEMPT INNER JOIN USER ON ATTEMPT.userID = USER.userID  WHERE ATTEMPT.userID = ?";
                        PreparedStatement statement = connection.prepareStatement(sql);
                        statement.setInt(1, userID);
                        ResultSet result = statement.executeQuery();

                        if (result.next()) {
                            do {
                                int userID1 = result.getInt("userID");
                                String assessmentID = result.getString("assessmentID");
                                int score = result.getInt("score");
                                String remarks = result.getString("remarks");
                                // Print the results
                                System.out.printf("User %-5d Score %-5d%nRemarks %-5s%n", userID1, score, remarks);
                            } while (result.next());
                        } else {
                            System.out.println("No assessment result found for the user.");
                        }
                        System.out.print("Do you want to search for another assessment result? (y/n): ");
                        String searchAgain = scanner.next();
                        if (!searchAgain.equalsIgnoreCase("y")) {
                            return;
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 2:
                    //lessonSubMenu
                    break;
                default:
                    System.out.println("Invalid");
            }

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
