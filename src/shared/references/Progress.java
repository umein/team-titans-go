package shared.references;

public class Progress {
    private String progressID;
    private int userID;
    private String topicID;
    private double progressPercentage;

    public Progress() {
        progressID = null;
        userID = 0;
        topicID = null;
        progressPercentage = 0;
    }

    public Progress(String progressID, int userID, String topicID, double progressPercentage){
        this.progressID = progressID;
        this.userID = userID;
        this.topicID = topicID;
        this.progressPercentage = progressPercentage;
    }

    public String getProgressID() {
        return progressID;
    }

    public int getUserID() {
        return userID;
    }

    public String getTopicID() {
        return topicID;
    }

    public double getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressID(String progressID) {
        this.progressID = progressID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public void setTopicID(String topicID) {
        this.topicID = topicID;
    }

    public void setProgressPercentage(double progressPercentage) {
        this.progressPercentage = progressPercentage;
    }
}
