package admin;

import shared.db.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminTopicView extends JFrame {

    final JTable topicTable;
    final JTable lessonTable;
    final JTable questionTable;
    final JButton deleteButton;
    private final DefaultTableModel questionTableModel;

    public AdminTopicView() throws IOException {
        setTitle("Topic, Lessons, and Questions");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 720);

        topicTable = new JTable();
        JScrollPane topicScrollPane = new JScrollPane(topicTable);

        lessonTable = new JTable();
        JScrollPane lessonScrollPane = new JScrollPane(lessonTable);

        questionTable = new JTable();
        JScrollPane questionScrollPane = new JScrollPane(questionTable);

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 10, 5, 5);
        add(topicScrollPane, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 5, 5, 10);
        add(lessonScrollPane, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(5, 10, 10, 10);
        add(questionScrollPane, gbc);

        deleteButton = new JButton("Delete");
        deleteButton.setActionCommand("DELETE");
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(5, 5, 10, 10);
        add(deleteButton, gbc);

        populateTopicTable();

        questionTableModel = new DefaultTableModel();
        questionTableModel.addColumn("Question ID");
        questionTableModel.addColumn("Question");
        questionTableModel.addColumn("Option 1");
        questionTableModel.addColumn("Option 2");
        questionTableModel.addColumn("Option 3");
        questionTableModel.addColumn("Option 4");
        questionTableModel.addColumn("Correct Answer");
        questionTable.setModel(questionTableModel);
    }

    public void populateTopicTable() {
        DefaultTableModel topicTableModel = new DefaultTableModel();
        topicTableModel.addColumn("Topic ID");
        topicTableModel.addColumn("Topic Title");

        try {
            Connection connection = DatabaseConnection.getConnection();
            assert connection != null;
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM TOPIC");
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                topicTableModel.addRow(new Object[]{resultSet.getString("topicID"), resultSet.getString("topicTitle")});
            }

            topicTable.setModel(topicTableModel);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    void populateLessonTable(String topicID) {
        DefaultTableModel lessonTableModel = new DefaultTableModel();
        lessonTableModel.addColumn("Lesson ID");

        try {
            Connection connection = DatabaseConnection.getConnection();
            assert connection != null;

            PreparedStatement lessonStatement = connection.prepareStatement("SELECT lessonID FROM videolesson WHERE topicID = ?");
            lessonStatement.setString(1, topicID);
            ResultSet lessonResultSet = lessonStatement.executeQuery();

            while (lessonResultSet.next()) {
                lessonTableModel.addRow(new Object[]{lessonResultSet.getString("lessonID")});
            }

            lessonTable.setModel(lessonTableModel);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    void populateQuestionTable(String lessonID) {
        questionTableModel.setRowCount(0);
        try {
            Connection connection = DatabaseConnection.getConnection();
            assert connection != null;

            PreparedStatement questionStatement = connection.prepareStatement("SELECT * FROM QUESTION WHERE lessonID = ?");
            questionStatement.setString(1, lessonID);
            ResultSet resultSet = questionStatement.executeQuery();

            while (resultSet.next()) {
                questionTableModel.addRow(new Object[]{
                        resultSet.getString("questionID"),
                        resultSet.getString("question"),
                        resultSet.getString("option1"),
                        resultSet.getString("option2"),
                        resultSet.getString("option3"),
                        resultSet.getString("option4"),
                        resultSet.getString("correctAnswer")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    AdminTopicView adminTopicView = new AdminTopicView();
                    AdminTopicController adminTopicController = new AdminTopicController(adminTopicView);
                    adminTopicView.setVisible(true);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}