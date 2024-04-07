package learner;

import shared.db.DatabaseConnection;
import shared.references.Topic;
import shared.references.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LearnerMain {
    static Scanner scanner = new Scanner(System.in);
    static Connection connection = DatabaseConnection.getConnection();
    User user = new User();

    public static void main(String[] args) {
        LearnerMain program = new LearnerMain();

        try {
            program.run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void run() {
        showMainMenu();
    }

    public void showMainMenu() {

        while (true) {
            String userIDString;
            System.out.println("\nWelcome to ADAL!");
            System.out.print("Enter User ID: ");
            try {
                userIDString = scanner.nextLine();
                int userID = Integer.parseInt(userIDString);
                user = getUser(userID);
                if (user.getUsername() == null) {
                    throw new NullPointerException();
                }
            } catch (NullPointerException nullPointerException) {
                System.out.println("User ID is not existing. \nTry again with a valid user ID.");
                showMainMenu();
            } catch (NumberFormatException nfe) {
                System.out.println("User ID is an integer. \nMake sure to enter the correct numbers.");
                showMainMenu();
            }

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
                case 1 -> showTopicMenu();
                case 2 -> viewUserProfile(user);
                case 3 -> {
                    updateProgress("Mermaid",user);
                    System.out.println("Thanks for using ADAL!");
                    System.out.println("Exiting the program...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice. Please try again");
            }
        }
    }

    public void viewUserProfile(User user) {
        if (user != null) {
            System.out.println("\nUSER PROFILE");
            System.out.println("Name: " + user.getFirstName() + " " + user.getLastName());
            System.out.println("User Name: " + user.getUsername());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Contact Number: " + user.getContactNumber());
            System.out.println("User Type: " + user.getUserType());

            displayProgressTracker(user.getUserID());

            System.out.println();
            System.out.println("Press 1 to Go Back...");
            String input = scanner.nextLine();
            if (input.equals("1")) {
                showMainMenu();
            }
        } else {
            System.out.println("User not found. Please enter a valid User ID.");
        }
    }

    private User getUser(int userID) {
        String sql = "SELECT * FROM User WHERE userID = ?";
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, String.valueOf(userID));
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new User(
                        resultSet.getInt("userID"),
                        resultSet.getString("username"),
                        resultSet.getString("email"),
                        resultSet.getString("lastName"),
                        resultSet.getString("firstName"),
                        resultSet.getString("password"),
                        resultSet.getString("userType"),
                        resultSet.getInt("contactNumber")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private void displayProgressTracker(int userID) {
        System.out.println("\nProgress Tracker: ");
        String sql = "SELECT p.progressID, t.topicTitle, p.progressPercentage " +
                "FROM PROGRESS p " +
                "JOIN TOPIC t ON p.topicID = t.topicID " +
                "WHERE p.userID = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, String.valueOf(userID));
            try (ResultSet resultSet = statement.executeQuery()) {
                char tracker = 'a';
                while (resultSet.next()) {
                    System.out.println(tracker++ + "." + resultSet.getString("topicTitle") +
                            " = " + resultSet.getDouble("progressPercentage") + "%");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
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
            case 1 -> {
                System.out.print("Enter topic to search: ");
                String searchTopic = scanner.nextLine();
                searchTopic(searchTopic);
                break;
            }
            case 2 -> {
                displayTopicLists();
                break;
            }

            case 3 -> {
                showMainMenu();
                break;
            }
            default -> System.out.println("Invalid choice. Please try again");
        }
    }

    public void searchTopic(String searchTopic) {
        Connection connection;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = DatabaseConnection.getConnection();

            String sqlQuery = "SELECT * FROM topic WHERE topicID IN (SELECT topicID FROM TOPIC WHERE topicTitle LIKE ?)";
            assert connection != null;
            preparedStatement = connection.prepareStatement(sqlQuery);
            preparedStatement.setString(1, "%" + searchTopic + "%");
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String topicTitle = resultSet.getString("topicTitle");
                System.out.println("Matching lesson titles: " + topicTitle);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayTopicLists() {
        try {
            String query = "SELECT * FROM Topic";
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet resultSet = ps.executeQuery();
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
            }
            resultSet.close();

            System.out.println("Enter the index of the topic you want to select:");
            Scanner scanner = new Scanner(System.in);
            int selectedTopicIndex = scanner.nextInt();
            if (selectedTopicIndex >= 1 && selectedTopicIndex <= topics.size()) {
                Topic selectedTopic = topics.get(selectedTopicIndex - 1);
                System.out.println("You selected: " + selectedTopic.getTopicTitle());
                System.out.println("[1] Show Lessons");
                System.out.println("[2] Back to Topic Menu");
                System.out.println("[3] Go Back to Main Menu");
                System.out.println("Enter your choice:");

                int choice = scanner.nextInt();
                switch (choice) {
                    case 1 -> showLessons(selectedTopic);
                    case 2 -> showTopicMenu();
                    case 3 -> showMainMenu();
                    default -> System.out.println("Invalid Option");
                }
            } else {
                System.out.println("Invalid index. Please select a valid index.");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void showLessons(Topic selectedTopic) throws SQLException {
        String videoQuery = "SELECT lessonID, lessonTitle FROM videolesson WHERE topicID = ?";
        PreparedStatement videoPS = connection.prepareStatement(videoQuery);
        videoPS.setString(1, selectedTopic.getTopicID());
        ResultSet videoResultSet = videoPS.executeQuery();

        System.out.println("Lessons for topic " + selectedTopic.getTopicTitle() + ":");
        while (videoResultSet.next()) {
            String lessonID = videoResultSet.getString("lessonID");
            String lessonTitle = videoResultSet.getString("lessonTitle");
            System.out.println("ID: " + lessonID + ", Title: " + lessonTitle);
        }
        videoResultSet.close();
    }

//    public void displayLessonLists(Topic topic, User user) {
//        // CODE FOR DISPLAY LESSONS FROM SQL
//
//        /**
//         * Incomplete, waiting for the read
//         */
//        // Validation for choosing an unfinished lesson
//        //
//        System.out.println("Lessons for " + topic.getTopicTitle() + ": ");
//            int lessonChoice;
//            try {
//                lessonChoice = Integer.parseInt(scanner.nextLine());
//            } catch (NumberFormatException e) {
//                System.out.println("Invalid choice.");
//                showLessons(topic);
//                return;
//            }
//
//            if (lessonChoice == maxIndex) {
//                displayTopicLists();
//            } else if (lessonChoice == maxIndex + 1) {
//                showMainMenu();
//            } else if (lessonChoice > 0 && lessonChoice < maxIndex) {
//
//                // Check if the current topic is completed
//                //
//                if (isTopicCompleted(topic, user)) {
//
//                    // If completed, proceed to the lesson submenu
//                    //
//                    showLessonSubMenu();
//                } else {
//                    System.out.println("Please complete the current topic before moving to another one.");
//                    showLessons(topic);
//                }
//            } else {
//                System.out.println("Invalid choice.");
//                showLessons(topic);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        showLessonSubMenu();
//    }
//
//    private boolean isTopicCompleted(Topic topic, User user) {
//        try {
//            String sql = "SELECT * FROM VIDEO_LESSON WHERE topicID = ?";
//            PreparedStatement statement = connection.prepareStatement(sql);
//            statement.setString(1, topic.getTopicID());
//            ResultSet resultSet = statement.executeQuery();
//
//            while (resultSet.next()) {
//                String lessonID = resultSet.getString("lessonID");
//                if (!isLessonCompleted(lessonID, user.getUserID())) {
//                    return false;
//                }
//            }
//            resultSet.close();
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false; // Return false if an error occurs
//        }
//
//        // If all lessons are completed, return true
//        //
//        return true;
//    }

    private boolean isLessonCompleted(String lessonID, int userID) {
        try {
            String sql = "SELECT * FROM ATTEMPT WHERE lessonID = ? AND userID = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, lessonID);
            statement.setInt(2, userID);
            ResultSet resultSet = statement.executeQuery();

            // If there is at least one attempt for the lesson, return true
            //
            if (resultSet.next()) {
                return true;
            }
            resultSet.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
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
                // showTopicSubMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
        }
    }

    private void updateProgress(String topic, User user) {
        String retrieveMax = "SELECT topicID, MAX(lessonNumber) AS 'Max Lesson' FROM videolesson WHERE topicID IN (SELECT topicID FROM TOPIC WHERE topicTitle LIKE ?) GROUP BY topicID;";
        String retrieveProgress = "SELECT progressID, progressPercentage FROM progress WHERE userID = ? AND topicID = ?";
        String updateProgress = "UPDATE progress SET progressPercentage = ? WHERE progressID = ?";

        String progressID = null;
        String topicID = null;
        int numLesson = 0;
        int progress = 0;

        try {
            // Retrieve the maximum lesson number for the given topic
            PreparedStatement statement = connection.prepareStatement(retrieveMax);
            statement.setString(1, "%" + topic + "%");
            ResultSet set = statement.executeQuery();

            while (set.next()) {
                topicID = set.getString("topicID");
                numLesson = set.getInt("Max Lesson");
            }

            // Retrieve the current progress for the user and topic
            statement = connection.prepareStatement(retrieveProgress);
            statement.setString(1, String.valueOf(user.getUserID()));
            statement.setString(2, topicID);
            set = statement.executeQuery();

            while (set.next()) {
                progress = set.getInt(2);
                // SHERYN!!!!!!
                // If assessment passed, increment progress
                // if (true){
                double percentage = (double) 1 /numLesson;
                double increment = percentage * Math.pow(10,2);
                progress += (int) increment;
                progressID = set.getString("progressID");
                // }
            }

            // Update the progress in the progress table
            statement = connection.prepareStatement(updateProgress);
            statement.setInt(1, progress);
            statement.setString(2, progressID);

            statement.executeUpdate(); // Use executeUpdate() for UPDATE statements
        } catch (SQLException e) {
            throw new RuntimeException("SQL Error occurred: " + e.getMessage());
        }
    }


    private boolean validateProgress(User user,String topic) {
        /*
        Retrieve from video lesson, group by topic id check the highest video lesson,
        Retrieve user progress multiply to number of lessons in the topic, check if the result
        is higher or lower than the next topic of the current progress.
         */
        String retrieveMax = "SELECT topicID, MAX(lessonNumber) AS 'Max Lesson' FROM videolesson WHERE topicID IN (SELECT topicID FROM TOPIC WHERE topicTitle LIKE ?) GROUP BY topicID;";
        String retrieveProgress = "SELECT progressID, progressPercentage FROM progress WHERE userID = ? AND topicID = ?";

        String progressID = null;
        String topicID = null;
        int numLesson = 0;
        int progress = 0;

        try {
            // Retrieve the maximum lesson number for the given topic
            PreparedStatement statement = connection.prepareStatement(retrieveMax);
            statement.setString(1, "%" + topic + "%");
            ResultSet set = statement.executeQuery();

            while (set.next()) {
                topicID = set.getString("topicID");
                numLesson = set.getInt("Max Lesson");
            }

            // Retrieve the current progress for the user and topic
            statement = connection.prepareStatement(retrieveProgress);
            statement.setString(1, String.valueOf(user.getUserID()));
            statement.setString(2, topicID);
            set = statement.executeQuery();

            while (set.next()) {
                progressID = set.getString("progressID");
                progress = set.getInt(2);
                // SHERYN!!!!!!
                // If assessment passed, increment progress
                // if (true){
                double percentage = (double) 1 /numLesson;
                double increment = percentage * Math.pow(10,2);
                progress += (int) increment;
                progressID = set.getString("progressID");
                // }
            }

        } catch (SQLException e) {
            throw new RuntimeException("SQL Error occurred: " + e.getMessage());
        }
        return false;
    }

    private ResultSet executeQuery(String query) {
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            return statement.executeQuery();
        } catch (SQLException e) {
            throw new RuntimeException("SQL Error occurred: " + e.getMessage());
        }
    }
}
