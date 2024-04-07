package learner;

import shared.db.DatabaseConnection;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserTopicView extends JFrame {

    private final JTextField searchField;
    private final JList<String> topicList;
    private final DefaultListModel<String> listModel;
    private final JList<String> lessonList;
    private final DefaultListModel<String> lessonListModel;
    private JTable questionTable;
    private DefaultTableModel questionTableModel;

    public UserTopicView() throws IOException {
        setTitle("Topic View");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 720);
        setLayout(new BorderLayout());

        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new BorderLayout());

        searchField = new JTextField();
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                searchTopic(searchField.getText());
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                searchTopic(searchField.getText());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                searchTopic(searchField.getText());
            }
        });
        searchPanel.add(searchField, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        topicList = new JList<>(listModel);
        topicList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        topicList.addListSelectionListener(e -> {
            String selectedTopic = topicList.getSelectedValue();
            if (selectedTopic != null) {
                displayLessons(selectedTopic);
            }
        });
        searchPanel.add(new JScrollPane(topicList), BorderLayout.CENTER);

        add(searchPanel, BorderLayout.WEST);

        lessonListModel = new DefaultListModel<>();
        lessonList = new JList<>(lessonListModel);
        lessonList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lessonList.addListSelectionListener(e -> {
            String selectedLesson = lessonList.getSelectedValue();
            if (selectedLesson != null) {
                displayQuestions(selectedLesson);
            }
        });
        add(new JScrollPane(lessonList), BorderLayout.CENTER);

        questionTableModel = new DefaultTableModel();
        questionTableModel.addColumn("Question ID");
        questionTableModel.addColumn("Question");
        questionTableModel.addColumn("Option 1");
        questionTableModel.addColumn("Option 2");
        questionTableModel.addColumn("Option 3");
        questionTableModel.addColumn("Option 4");
        questionTableModel.addColumn("Correct Answer");
        questionTable = new JTable(questionTableModel);
        add(new JScrollPane(questionTable), BorderLayout.EAST);

        searchTopic("");
    }

    private void searchTopic(String searchTerm) {
        listModel.clear();
        try {
            Connection connection = DatabaseConnection.getConnection();
            assert connection != null;
            PreparedStatement preparedStatement;
            if (searchTerm.isEmpty()) {
                preparedStatement = connection.prepareStatement("SELECT * FROM TOPIC");
            } else {
                preparedStatement = connection.prepareStatement("SELECT * FROM TOPIC WHERE topicTitle LIKE ?");
                preparedStatement.setString(1, "%" + searchTerm + "%");
            }
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                listModel.addElement(resultSet.getString("topicTitle"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void displayLessons(String topicTitle) {
        lessonListModel.clear();
        try {
            Connection connection = DatabaseConnection.getConnection();
            assert connection != null;
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT topicID FROM TOPIC WHERE topicTitle = ?");
            preparedStatement.setString(1, topicTitle);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String topicID = resultSet.getString("topicID");

                PreparedStatement lessonStatement = connection.prepareStatement("SELECT lessonID FROM videolesson WHERE topicID = ?");
                lessonStatement.setString(1, topicID);
                ResultSet lessonResultSet = lessonStatement.executeQuery();

                while (lessonResultSet.next()) {
                    lessonListModel.addElement(lessonResultSet.getString("lessonID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void displayQuestions(String lessonID) {
        questionTableModel.setRowCount(0);
        try {
            Connection connection = DatabaseConnection.getConnection();
            assert connection != null;
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM QUESTION WHERE lessonID = ?");
            preparedStatement.setString(1, lessonID);
            ResultSet resultSet = preparedStatement.executeQuery();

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
        SwingUtilities.invokeLater(() -> {
            try {
                new UserTopicView().setVisible(true);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
}