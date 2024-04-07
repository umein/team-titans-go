package shared.references;

public class Attempt {
    private String attempID;
    private int userID;
    private String lessonID;
    private String dateTaken;
    private int score;

    public Attempt() {
        attempID = null;
        userID = 0;
        lessonID = null;
        dateTaken = null;
        score = 0;
    }

    public Attempt(String attempID, int userID, String lessonID, String dateTaken, int score) {
        this.attempID = attempID;
        this.userID = userID;
        this.lessonID = lessonID;
        this.dateTaken = dateTaken;
        this.score = score;
    }

    public String getAttempID() {
        return attempID;
    }

    public void setAttempID(String attempID) {
        this.attempID = attempID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getLessonID() {
        return lessonID;
    }

    public void setLessonID(String lessonID) {
        this.lessonID = lessonID;
    }

    public String getDateTaken() {
        return dateTaken;
    }

    public void setDateTaken(String dateTaken) {
        this.dateTaken = dateTaken;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
