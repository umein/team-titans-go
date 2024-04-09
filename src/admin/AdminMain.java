package admin;

import shared.db.DatabaseConnection;
import shared.references.Question;
import shared.references.Topic;
import shared.references.VideoLesson;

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
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void run() {
        System.out.println("\nWelcome to ADAL!");
        showMainMenu();
    }

    public void showMainMenu() {

        while (true) {
            System.out.println("Main Menu:");
            System.out.println("[1] Search Topic \n[2] Show Topics \n[3] Exit");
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
                    // METHOD CALL FOR SEARCH TOPIC
                    search(input("Enter topic title: "));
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

    public void displayTopics() {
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

    public void displayLessons(Topic topic) {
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
                lessonSubMenu(topic, lessons.get(--lessonChoice));
            } else {
                System.out.println("Invalid choice.");
                displayLessons(topic);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void lessonSubMenu(Topic topic, VideoLesson lesson) {
        System.out.println("\n" + lesson.getLessonTitle());
        System.out.println("[1] View Assessment \n[2] View Assessment Results \n[3] Manage Questions " +
                "\n[4] Back \n[5] Go Back To Main Menu");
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
                try {
                    viewAssessment(topic, lesson);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                break;
            case 2:
                viewAssessmentResult(topic, lesson);
                break;
            case 3:
                manageQuestionsMenu(topic, lesson);
                break;
            case 4:
                displayLessons(topic);
                break;
            case 5:
                showMainMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again");
        }
    }

    public void viewAssessment(Topic topic, VideoLesson videoLesson) throws SQLException{
        System.out.println("\nAssessment of " + videoLesson.getLessonTitle());
        try {
            String sql = "SELECT * FROM Question WHERE lessonID = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, videoLesson.getLessonID());
            ResultSet resultSet = statement.executeQuery();
            List<Question> questions = new ArrayList<>();
            int index = 1;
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
                String questionIndex = index + ". ";
                System.out.printf("%-3s%-30s\n", questionIndex, question.getQuestion());
                System.out.println("Choices:");
                System.out.println("A. "+ question.getOption1());
                System.out.println("B. "+ question.getOption2());
                System.out.println("C. "+ question.getOption3());
                System.out.println("D. "+ question.getOption4());
                System.out.println("Correct Answer: "+ question.getCorrectAnswer()+ "\n");
                index++;
            }
            resultSet.close();

            int maxIndex = index;
            System.out.println(maxIndex + ". Back");
            System.out.println((maxIndex + 1) + ". Back to Main Menu");
            System.out.print("Enter your choice: ");

            int assessmentChoice;
            try {
                assessmentChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice.");
                viewAssessment(topic, videoLesson);
                return;
            }

            if (assessmentChoice == maxIndex) {
                displayLessons(topic);
            } else if (assessmentChoice == maxIndex + 1) {
                showMainMenu();
            } else {
                System.out.println("Invalid choice.");
                viewAssessment(topic, videoLesson);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewAssessmentResult(Topic topic, VideoLesson lesson) {

        System.out.println("\nAssessment Results of " + lesson.getLessonTitle());

        try {
            PreparedStatement avgStatement = connection.prepareStatement("SELECT AVG(score) as average FROM ATTEMPT " +
                    "WHERE lessonID = ?");
            avgStatement.setString(1, lesson.getLessonID());
            ResultSet average = avgStatement.executeQuery();

            if (average.next()) {
                System.out.println("Average Assessment Score: " + average.getDouble("average"));
            } else {
                System.out.println("No assessment scores found for this lesson.");
            }


            System.out.println("\nHighest to Lowest Attempt Scores ");
            PreparedStatement allStatement = connection.prepareStatement(
                    "SELECT u.userName, a.* FROM ATTEMPT a " +
                            "JOIN USER u ON a.userID = u.userID " +
                            "WHERE a.lessonID = ? ORDER BY a.score DESC");

            allStatement.setString(1, lesson.getLessonID());
            ResultSet allSet = allStatement.executeQuery();

            System.out.printf("%-10s%-25s%-40s%-5s%n", "User ID", "Username", "Date Taken", "Score");

            while (allSet.next()) {
                System.out.printf("%-10d%-25s%-40s%-5d%n", allSet.getInt("userID"), allSet.getString("username"),
                        allSet.getString("dateTaken"), allSet.getInt("score"));
            }


        } catch (SQLException sqlException) {
            System.err.println("Error caught: " + sqlException.getMessage());
            sqlException.printStackTrace();
            System.out.println("Exiting the program...");
            System.exit(0);
        }

        searchAssessmentResult(topic, lesson);
    }

    public void searchAssessmentResult(Topic topic, VideoLesson lesson) {

        while (true) {
            System.out.println("Press 1 to Search Assessment Result... \nPress 2 to Go Back...");
            System.out.print("Enter your choice: ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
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
                                String assessmentID = result.getString("lessonID");
                                int score = result.getInt("score");
                                // Print the results
                                System.out.printf("User %-5d Lesson %-5s Score %-5d%n", userID, assessmentID, score);
                            } while (result.next());
                        } else {
                            System.out.println("No assessment result found for the user.");
                        }
                        System.out.print("Do you want to search for another assessment result? (y/n): ");
                        String searchAgain = scanner.next();
                        scanner.nextLine();
                        if (!searchAgain.equalsIgnoreCase("y")) {
                            lessonSubMenu(topic,lesson);
                            return;
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 2:
                    lessonSubMenu(topic, lesson);
                    break;
                default:
                    System.out.println("Invalid");
            }

        }

    }

    public void manageQuestionsMenu(Topic topic, VideoLesson lesson) {
        System.out.println("\nManage Questions");
        System.out.println("[1] Add Question \n[2] Edit Question \n[3] Delete Question " +
                "\n[4] Back \n[5] Go Back to Topic Menu \n[6] Go Back to Main Menu");
        System.out.print("Enter your choice: ");

        int choice = 0;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException nfe) {
            System.out.println("Make sure to enter a valid number.");
            manageQuestionsMenu(topic, lesson);
        }

        switch (choice) {
            case 1:
                addQuestion(topic, lesson);
                break;
            case 2:
                editQuestion(topic, lesson);
                break;
            case 3:
                List<Integer> indexesToDelete = getIndexesToDelete();
                deleteTable(lesson.getLessonID(), indexesToDelete);
                break;
            case 4:
                lessonSubMenu(topic, lesson);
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

    public void addQuestion(Topic topic, VideoLesson lesson) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter the question:");
            String question = scanner.nextLine().trim();

            // Validate question not empty
            if (question.isEmpty()) {
                System.out.println("Question cannot be empty. Please enter a valid question.");
                continue; // Ask user to enter question again
            }

            // Validate if question already exists
            if (isQuestionExists(lesson.getLessonID(), question)) {
                System.out.println("Question already exists. Please enter a different question.");
                continue; // Ask user to enter question again
            }

            System.out.println("Enter option 1:");
            String option1 = scanner.nextLine();
            System.out.println("Enter option 2:");
            String option2 = scanner.nextLine();
            System.out.println("Enter option 3:");
            String option3 = scanner.nextLine();
            System.out.println("Enter option 4:");
            String option4 = scanner.nextLine();

            // Validate options not empty
            if (option1.isEmpty() || option2.isEmpty() || option3.isEmpty() || option4.isEmpty()) {
                System.out.println("Options cannot be empty. Please enter valid options.");
                continue; // Ask user to enter options again
            }

            //  Validate options not repeated
            if (option1.equals(option2) || option1.equals(option3) || option1.equals(option4) ||
                    option2.equals(option3) || option2.equals(option4) ||
                    option3.equals(option4)) {
                System.out.println("Options cannot be repeated. Please enter unique options.");
                continue;
            }

            System.out.println("Enter the correct answer:");
            String correctAnswer = scanner.nextLine().trim();

            // Validate correct answer
            if (!correctAnswer.equals(option1) && !correctAnswer.equals(option2) && !correctAnswer.equals(option3) && !correctAnswer.equals(option4)) {
                System.out.println("Invalid correct answer. Please enter one of the provided options.");
                continue;
            }


            String questionId = generateQuestionId(lesson);

            // Proceed with adding the question
            String insertQuestionSql = "INSERT INTO QUESTION (questionID, lessonID, question, option1, option2, option3, option4, correctAnswer) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement insertQuestionStatement = connection.prepareStatement(insertQuestionSql)) {
                insertQuestionStatement.setString(1, questionId);
                insertQuestionStatement.setString(2, lesson.getLessonID());
                insertQuestionStatement.setString(3, question);
                insertQuestionStatement.setString(4, option1);
                insertQuestionStatement.setString(5, option2);
                insertQuestionStatement.setString(6, option3);
                insertQuestionStatement.setString(7, option4);
                insertQuestionStatement.setString(8, correctAnswer);
                insertQuestionStatement.executeUpdate();

                System.out.println("Question added successfully.");

                // Ask user whether to continue adding questions or return to main menu
                System.out.println("\nDo you want to add another question? (yes/no)");
                String choice = scanner.nextLine().trim();
                if (!choice.equalsIgnoreCase("yes")) {
                    showMainMenu();
                    break;
                }
            } catch (SQLException e) {
                System.err.println("Error adding question: " + e.getMessage());
                // Ask user whether to continue adding questions or return to main menu
                System.out.println("Do you want to add another question? (yes/no)");
                String choice = scanner.nextLine().trim();
                if (!choice.equalsIgnoreCase("yes")) {
                    showMainMenu();
                    break;
                }
            }
        }
        manageQuestionsMenu(topic, lesson);
    }

    public void editQuestion(Topic topic, VideoLesson lesson) throws NumberFormatException{
        Scanner scanner = new Scanner(System.in);

        try {
            String sql = "SELECT * FROM Question WHERE lessonID =?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, lesson.getLessonID());
            ResultSet resultSet = statement.executeQuery();
            List<Question> questions = new ArrayList<>();
            int index = 1;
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
                System.out.printf("%d. %s%n", index, question.getQuestion());
                index++;
            }
            resultSet.close();

            int questionNumber;
            try {
                System.out.println("Enter the number of the question to edit:");
                questionNumber = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Invalid input.");
                editQuestion(topic, lesson);
                return;
            }

            if (questionNumber < 1 || questionNumber > questions.size()) {
                System.out.println("Invalid question number.");
                manageQuestionsMenu(topic,lesson);
            }

            Question questionToEdit = questions.get(questionNumber - 1);

            while (true) {
                System.out.println("Enter the question:");
                String updatedQuestion = scanner.nextLine().trim();

                if (updatedQuestion.isEmpty()) {
                    System.out.println("Question cannot be empty. Please enter a valid question.");
                    continue;
                }

                if (isQuestionExists(lesson.getLessonID(), updatedQuestion)) {
                    System.out.println("Question already exists. Please enter a different question.");
                    continue;
                }

                System.out.println("Enter option 1:");
                String updatedOption1 = scanner.nextLine();
                System.out.println("Enter option 2:");
                String updatedOption2 = scanner.nextLine();
                System.out.println("Enter option 3:");
                String updatedOption3 = scanner.nextLine();
                System.out.println("Enter option 4:");
                String updatedOption4 = scanner.nextLine();

                if (updatedOption1.isEmpty() || updatedOption2.isEmpty() || updatedOption3.isEmpty() || updatedOption4.isEmpty()) {
                    System.out.println("Options cannot be empty. Please enter valid options.");
                    continue;
                }

                if (updatedOption1.equals(updatedOption2) || updatedOption1.equals(updatedOption3) || updatedOption1.equals(updatedOption4) ||
                        updatedOption2.equals(updatedOption3) || updatedOption2.equals(updatedOption4) ||
                        updatedOption3.equals(updatedOption4)) {
                    System.out.println("Options cannot be repeated. Please enter unique options.");
                    continue;
                }

                System.out.println("Enter the correct answer:");
                String updatedCorrectAnswer = scanner.nextLine().trim();

                if (!updatedCorrectAnswer.equals(updatedOption1) && !updatedCorrectAnswer.equals(updatedOption2) &&
                        !updatedCorrectAnswer.equals(updatedOption3) && !updatedCorrectAnswer.equals(updatedOption4)) {
                    System.out.println("Invalid correct answer. Please enter one of the provided options.");
                    continue;
                }


                String updateQuestionSql = "UPDATE Question SET question =?, option1 =?, option2 =?, option3 =?, option4 =?, correctAnswer =? WHERE questionID =?";
                try (PreparedStatement updateQuestionStatement = connection.prepareStatement(updateQuestionSql);) {
                    updateQuestionStatement.setString(1, updatedQuestion);
                    updateQuestionStatement.setString(2, updatedOption1);
                    updateQuestionStatement.setString(3, updatedOption2);
                    updateQuestionStatement.setString(4, updatedOption3);
                    updateQuestionStatement.setString(5, updatedOption4);
                    updateQuestionStatement.setString(6, updatedCorrectAnswer);
                    updateQuestionStatement.setString(7, questionToEdit.getQuestionID());
                    updateQuestionStatement.executeUpdate();

                    System.out.println("Question updated successfully.");
                    break;
                } catch (SQLException e) {
                    System.err.println("Error adding question: " + e.getMessage());
                    break;
                }
            }
            manageQuestionsMenu(topic, lesson);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private boolean isQuestionExists(String lessonID, String question) {
        try {
            String query = "SELECT COUNT(*) AS count FROM QUESTION WHERE lessonID = ? AND question = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, lessonID);
            preparedStatement.setString(2, question);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                int count = resultSet.getInt("count");
                return count > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking if question exists: " + e.getMessage());
        }
        return false;
    }

    private boolean isQuestionIdUnique(String questionId) {
        try {
            String query = "SELECT COUNT(*) AS count FROM QUESTION WHERE questionID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, questionId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                int count = resultSet.getInt("count");
                return count == 0; // If count is 0, question ID is unique
            }
        } catch (SQLException e) {
            System.err.println("Error checking if question ID is unique: " + e.getMessage());
        }
        return false;
    }

    private String generateQuestionId(VideoLesson lesson) {
        String lessonId = lesson.getLessonID();
        int nextSequenceNumber = getNextQuestionSequenceNumber(lessonId);
        String questionId;
        do {
            questionId = "Q" + lessonId.substring(0, Math.min(2, lessonId.length())) + nextSequenceNumber;
            nextSequenceNumber++;
        } while (!isQuestionIdUnique(questionId));
        return questionId;
    }


    private int getNextQuestionSequenceNumber(String lessonId) {
        String selectMaxSequenceSql = "SELECT MAX(CAST(SUBSTRING(questionID, LENGTH(lessonID) + 1) AS UNSIGNED)) AS maxSequence FROM QUESTION WHERE lessonID = ?";
        int maxSequence = 0;
        try (PreparedStatement selectMaxSequenceStatement = connection.prepareStatement(selectMaxSequenceSql)) {
            selectMaxSequenceStatement.setString(1, lessonId);
            ResultSet resultSet = selectMaxSequenceStatement.executeQuery();
            if (resultSet.next()) {
                maxSequence = resultSet.getInt("maxSequence") + 1;
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving max sequence number: " + e.getMessage());
        }
        return maxSequence;
    }

    public void deleteTable(String lessonID, List<Integer> indexesToDelete) {
        try {
            String selectQuery = "SELECT * FROM question WHERE lessonID = ?";
            String deleteQuery = "DELETE FROM question WHERE questionID = ?";

            PreparedStatement selectStatement = connection.prepareStatement(selectQuery);
            selectStatement.setString(1, lessonID);
            ResultSet resultSet = selectStatement.executeQuery();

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

            if (questions.size() - indexesToDelete.size() < 8) {
                System.out.println("Minimum 8 questions must remain after deletion.");
                return;
            }
            System.out.println("Existing questions:");
            for (int i = 0; i < questions.size(); i++) {
                System.out.println((i + 1) + ". " + questions.get(i).getQuestion());
            }

            System.out.println("Confirm Deletion [Y/N]");
            System.out.println("Indexes to delete: " + indexesToDelete);
            String confirmation = scanner.nextLine().trim().toLowerCase();

            switch (confirmation) {
                case "y" -> {
                    PreparedStatement deletePs = connection.prepareStatement(deleteQuery);
                    for (int index : indexesToDelete) {
                        if (index >= 1 && index <= questions.size()) {
                            String questionID = questions.get(index - 1).getQuestionID();
                            deletePs.setString(1, questionID);
                            deletePs.executeUpdate();
                            questions.remove(index - 1);
                        } else {
                            System.out.println("Index " + index + " is out of range.");
                        }
                    }
                    System.out.println("Remaining questions after deletion:");
                    for (int i = 0; i < questions.size(); i++) {
                        System.out.println((i + 1) + ". " + questions.get(i).getQuestion());
                    }
                }
                case "n" -> System.out.println("Deletion cancelled.");
                default -> System.out.println("Invalid input");
            }
            resultSet.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static List<Integer> getIndexesToDelete() {
        List<Integer> indexesToDelete = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter indexes to delete (comma-separated, e.g., 1,3,5):");
        String input = scanner.nextLine();

        String[] indexesArray = input.split(",");
        for (String indexString : indexesArray) {
            try {
                int index = Integer.parseInt(indexString.trim());
                indexesToDelete.add(index);
            } catch (NumberFormatException e) {
                System.out.println("Invalid index: " + indexString);
            }
        }

        return indexesToDelete;
    }
    private void search(String keyword){
        Connection connection;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = DatabaseConnection.getConnection();

            String sqlQuery = "SELECT * FROM topic WHERE topicID IN (SELECT topicID FROM TOPIC WHERE topicTitle LIKE ?)";
            assert connection != null;
            preparedStatement = connection.prepareStatement(sqlQuery);
            preparedStatement.setString(1, "%" + keyword + "%");
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String topicTitle = resultSet.getString("topicTitle");
                System.out.println("Matching topic title: " + topicTitle);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                DatabaseConnection.closeConnection();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    private String input(String prompt){
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
