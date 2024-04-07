package admin;

import shared.db.DatabaseConnection;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AdminTopicController implements ActionListener {
    private static AdminTopicView adminTopicView;
    public AdminTopicController(AdminTopicView adminTopicView){
        AdminTopicController.adminTopicView = adminTopicView;
        adminTopicView.deleteButton.addActionListener(this);
        addListSelectionListeners();
    }
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        switch (command){
            case "DELETE" -> deleteSelectedQuestion();
        }
    }
    private void deleteSelectedQuestion() {
        int selectedRow = adminTopicView.questionTable.getSelectedRow();
        if (selectedRow != -1) {
            String questionID = (String) adminTopicView.questionTable.getValueAt(selectedRow, 0);
            try {
                Connection connection = DatabaseConnection.getConnection();
                assert connection != null;
                PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM QUESTION WHERE questionID = ?");
                preparedStatement.setString(1, questionID);
                preparedStatement.executeUpdate();
                adminTopicView.populateQuestionTable(getSelectedLessonID());
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    private String getSelectedLessonID() {
        int selectedRow = adminTopicView.lessonTable.getSelectedRow();
        if (selectedRow != -1) {
            return (String) adminTopicView.lessonTable.getValueAt(selectedRow, 0);
        }
        return null;
    }
    private void addListSelectionListeners() {
        adminTopicView.topicTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int selectedRow = adminTopicView.topicTable.getSelectedRow();
                    if (selectedRow != -1) {
                        String topicID = (String) adminTopicView.topicTable.getValueAt(selectedRow, 0);
                        adminTopicView.populateLessonTable(topicID);
                    }
                }
            }
        });

        adminTopicView.lessonTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int selectedRow = adminTopicView.lessonTable.getSelectedRow();
                    if (selectedRow != -1) {
                        String lessonID = (String) adminTopicView.lessonTable.getValueAt(selectedRow, 0);
                        adminTopicView.populateQuestionTable(lessonID);
                    }
                }
            }
        });
    }
}
