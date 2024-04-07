package learner;

import shared.db.DatabaseConnection;
import shared.references.Question;
import shared.references.Topic;
import shared.references.User;
import shared.references.VideoLesson;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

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

        do {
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
                    System.out.println("Thanks for using ADAL!");
                    System.out.println("Exiting the program...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice. Please try again");
            }
        } while (choice < 0 || choice > 3);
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
        System.out.println("\nLessons for " + selectedTopic.getTopicTitle() + ": ");
        try {
            String sql = "SELECT * FROM VideoLesson WHERE topicID = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, selectedTopic.getTopicID());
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
                showLessons(selectedTopic);
                return;
            }

            if (lessonChoice == maxIndex) {
                displayTopicLists();
            } else if (lessonChoice == maxIndex + 1) {
                showMainMenu();
            } else if (lessonChoice > 0 && lessonChoice < maxIndex) {
                lessonSubMenu(selectedTopic, lessons.get(--lessonChoice));
            } else {
                System.out.println("Invalid choice.");
                showLessons(selectedTopic);
            }
        } catch (Exception exception) {
            exception.printStackTrace();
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

    public void lessonSubMenu(Topic topic, VideoLesson lesson) {
        System.out.println("\nYou have selected the Lesson " + lesson.getLessonNumber() + ": " + lesson.getLessonTitle());
        System.out.println("[1] Video Lesson \n[2] Back");
        System.out.print("Enter your choice: ");

        int choice = 0;

        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException nfe) {
            System.out.println("Make sure to enter a valid number.");
            lessonSubMenu(topic, lesson);
        }


        switch (choice) {
            case 1:
                showVideoLesson(topic, lesson);
                break;
            case 2:
                displayTopicLists();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
        }
    }

    public void showVideoLesson(Topic topic, VideoLesson lesson) {
        System.out.println("Watch the video before taking the assessment. \nGood Luck!");
        System.out.println("URL: " + lesson.getVideoLink());

        System.out.println("\nPress Enter to Take Assessment: ");
        scanner.nextLine();
        takeAssessment(topic, lesson);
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
                double percentage = (double) 1 / numLesson;
                double increment = percentage * Math.pow(10, 2);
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


    private boolean validateProgress(User user, String topic) {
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
                double percentage = (double) 1 / numLesson;
                double increment = percentage * Math.pow(10, 2);
                progress += (int) increment;
                progressID = set.getString("progressID");
                // }
            }

        } catch (SQLException e) {
            throw new RuntimeException("SQL Error occurred: " + e.getMessage());
        }
        return false;
    }


    public void takeAssessment(Topic topic, VideoLesson lesson) {
        System.out.println("Assessment for Lesson " + lesson.getLessonNumber() + ": " + lesson.getLessonTitle());
        System.out.println("This is a multiple choice assessment. \nChoose the corresponding letter to your answer.");
        List<Question> randomQuestions = getRandomQuestions(lesson);
        int score = 0;

        for (int i = 0; i < randomQuestions.size(); i++) {
            Question question = randomQuestions.get(i);
            System.out.println("\n" + (i + 1) + ". " + question.getQuestion());
            String a = "a. " + question.getOption1();
            String b = "b. " + question.getOption2();
            String c = "c. " + question.getOption3();
            String d = "d. " + question.getOption4();
            System.out.println(a + "\n" + b + "\n" + c + "\n" + d);
            boolean validChoice = false;
            while (!validChoice) {
                System.out.print("Enter Answer: ");
                String answer = scanner.nextLine().toLowerCase();
                if (answer.length() == 1 && (answer.charAt(0) == 'a' || answer.charAt(0) == 'b' || answer.charAt(0) == 'c' || answer.charAt(0) == 'd')) {
                    validChoice = true;
                    char answerChar = answer.charAt(0);
                    switch (answerChar) {
                        case 'a':
                            if (question.getOption1().equals(question.getCorrectAnswer())) {
                                score++;
                            }
                            break;
                        case 'b':
                            if (question.getOption2().equals(question.getCorrectAnswer())) {
                                score++;
                            }
                            break;
                        case 'c':
                            if (question.getOption3().equals(question.getCorrectAnswer())) {
                                score++;
                            }
                            break;
                        case 'd':
                            if (question.getOption4().equals(question.getCorrectAnswer())) {
                                score++;
                            }
                            break;
                    }
                } else {
                    System.out.println("Chosen answer is not one of the choices. Please try again.");
                }
            }
        }

        saveAttempt(topic, lesson, score);
        System.out.println("Press Enter to View Score");
        scanner.nextLine();
        showScore(topic, lesson, score);
    }

    public List<Question> getRandomQuestions(VideoLesson lesson) {
        List<Question> randomQuestions = new ArrayList<>();
        try {
            PreparedStatement getQuestions = connection.prepareStatement("SELECT * from question where lessonID = ?");
            getQuestions.setString(1, lesson.getLessonID());
            ResultSet resultSet = getQuestions.executeQuery();

            List<Question> questions = new ArrayList<>();

            while (resultSet.next()) {
                Question question = new Question(
                        resultSet.getString("questionID"),
                        resultSet.getString("lessonID"),
                        resultSet.getString("question"),
                        resultSet.getString("option1"),
                        resultSet.getString("option2"),
                        resultSet.getString("option3"),
                        resultSet.getString("option4"),
                        resultSet.getString("correctAnswer")
                );

                questions.add(question);
            }
            Collections.shuffle(questions, new Random());
            randomQuestions = questions.subList(0, 8);
        } catch (Exception exception) {
            System.out.println("Problem with fetching the questions for this assessment");
            System.out.println("Please try again.");
        }

        return randomQuestions;

    }

    public void saveAttempt(Topic topic, VideoLesson lesson, int score) {
        try {
            PreparedStatement attemptStatement = connection.prepareStatement(
                    "INSERT into attempt (attemptID, userID, lessonID, dateTaken, score) VALUES (?,?,?,?,?)"
            );
            attemptStatement.setString(1, generateAttemptID(topic));
            attemptStatement.setString(2, String.valueOf(user.getUserID()));
            attemptStatement.setString(3, lesson.getLessonID());
            attemptStatement.setString(4, getCurrentDate());
            attemptStatement.setInt(5, score);

            int rowsAffected = attemptStatement.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public String generateAttemptID(Topic topic) {

        Random random = new Random();
        int result = 0;
        for (int i = 0; i < 3; i++) {
            result = result * 10 + random.nextInt(10);
        }

        String attemptID = topic.getTopicID() + result;
        return attemptID;
    }

    public static String getCurrentDate() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String format = currentDate.format(formatter);
        return format;
    }

    public void showScore(Topic topic, VideoLesson lesson, int score) {
        try {
            PreparedStatement passingStatement = connection.prepareStatement("select passingScore from videolesson where lessonid = ?");
            passingStatement.setString(1, lesson.getLessonID());
            ResultSet passing = passingStatement.executeQuery();

            if (passing.next()) {
                int passingScore = passing.getInt("passingScore");
                if (score >= passingScore) {
                    System.out.println();
                    System.out.println("Congrats " + user.getUsername() + " !" + "\nYou have passed Lesson " +
                            lesson.getLessonNumber() + ": " + lesson.getLessonTitle());
                    System.out.println("Score: " + score + "/8");
                    passedMenu(topic, lesson);
                } else {
                    System.out.println("\nFailed!");
                    System.out.println("Score: " + score + "/8");
                    failedMenu(topic, lesson);
                }
            }

        } catch (Exception ex) {
            System.err.println("Error occurred: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public void passedMenu(Topic topic, VideoLesson videoLesson) {

        System.out.println("[1] Proceed to Next Lesson \n[2] Go Back to Topic Menu \n[3] Go Back to Main Menu");
        System.out.print("Enter Choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    PreparedStatement nextStatement = connection.prepareStatement("Select * from videolesson " +
                            "where (topicID = ? AND lessonNumber > ?) ORDER BY lessonNumber ASC LIMIT 1");
                    nextStatement.setString(1, topic.getTopicID());
                    nextStatement.setInt(2, videoLesson.getLessonNumber());
                    ResultSet nextLessonSet = nextStatement.executeQuery();


                    if (nextLessonSet.next()) {
                        VideoLesson nextLesson = new VideoLesson(
                                nextLessonSet.getString("lessonID"),
                                nextLessonSet.getString("topicID"),
                                nextLessonSet.getInt("lessonNumber"),
                                nextLessonSet.getInt("maxScore"),
                                nextLessonSet.getInt("passingScore"),
                                nextLessonSet.getString("videoLink"),
                                nextLessonSet.getString("lessonTitle"),
                                nextLessonSet.getString("lessonDescription")
                        );
                        lessonSubMenu(topic, nextLesson);
                    } else {
                        System.out.println("You have completed all the lessons for this topic!");
                        System.out.println("Press enter to go back to the main menu...");
                        scanner.nextLine();
                        showMainMenu();
                    }

                    break;
                case 2:
                    showTopicMenu();
                    break;
                case 3:
                    showMainMenu();
                    break;
                default:
                    System.out.println("Invalid Option");
            }
        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
            passedMenu(topic, videoLesson);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }


    public void failedMenu(Topic topic, VideoLesson lesson) {
        System.out.println("[1] Rewatch Video \n[2] Retake Assessment \n[3] Go Back to Lesson Menu " +
                "\n[4] Go Back to Topic Menu \n[5] Go Back to Main Menu");
        System.out.print("Enter Choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> showVideoLesson(topic, lesson);
                case 2 -> takeAssessment(topic, lesson);
                case 3 -> showLessons(topic);
                case 4 -> showTopicMenu();
                case 5 -> showMainMenu();
                default -> System.out.println("Invalid Option");
            }
        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    private ResultSet executeQuery(String query) {
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            return statement.executeQuery();
        } catch (SQLException e) {
            throw new RuntimeException("SQL Error occurred: " + e.getMessage());
        }
    }
}
