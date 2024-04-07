package shared.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBTest {
    public static void main(String[] args) {
//        Connection connection;
//        PreparedStatement preparedStatement = null;
//        ResultSet resultSet = null;
//
//        try {
//            System.out.println("Connecting to database...");
//            connection = DatabaseConnection.getConnection();
//
//            String sqlQuery = "SELECT * FROM question";
//            assert connection != null;
//            preparedStatement = connection.prepareStatement(sqlQuery);
//            resultSet = preparedStatement.executeQuery();
//
//            while (resultSet.next()) {
//
//                String questionID = resultSet.getString("questionID");
//                String lessonID = resultSet.getString("lessonID");
//
//                System.out.println("Question ID: " + questionID + ", Lesson ID: " + lessonID);
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (resultSet != null) {
//                    resultSet.close();
//                }
//                if (preparedStatement != null) {
//                    preparedStatement.close();
//                }
//                DatabaseConnection.closeConnection();
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }
        DBTest dbtest = new DBTest();
        dbtest.searchTopic("becoming");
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
                System.out.println("Matching lesson title: " + topicTitle);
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
}
