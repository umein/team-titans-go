package shared.references;

public class VideoLesson {
    private int lessonNumber, maxScore, passingScore;
    private String lessonID, topicID, videoLink, lessonTitle, lessonDescription;

    public VideoLesson(String lessonID, String topicID, int lessonNumber, int maxScore, int passingScore, String videoLink, String lessonTitle, String lessonDescription){
        this.lessonID = lessonID;
        this.topicID = topicID;
        this.lessonNumber = lessonNumber;
        this. maxScore = maxScore;
        this.passingScore = passingScore;
        this.videoLink = videoLink;
        this.lessonTitle = lessonTitle;
        this.lessonDescription = lessonDescription;
    }


    public String getLessonID() {
        return lessonID;
    }

    public String getTopicID() {
        return topicID;
    }

    public int getLessonNumber() {
        return lessonNumber;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public int getPassingScore() {
        return passingScore;
    }

    public String getVideoLink() {
        return videoLink;
    }

    public String getLessonTitle() {
        return lessonTitle;
    }

    public String getLessonDescription() {
        return lessonDescription;
    }

    public void setLessonID(String lessonID) {
        this.lessonID = lessonID;
    }

    public void setTopicID(String topicID) {
        this.topicID = topicID;
    }

    public void setLessonNumber(int lessonNumber) {
        this.lessonNumber = lessonNumber;
    }

    public void setMaxScore(int maxScore) {
        this.maxScore = maxScore;
    }

    public void setPassingScore(int passingScore) {
        this.passingScore = passingScore;
    }

    public void setVideoLink(String videoLink) {
        this.videoLink = videoLink;
    }

    public void setLessonTitle(String lessonTitle) {
        this.lessonTitle = lessonTitle;
    }
    public void setLessonDescription(String lessonDescription) {
        this.lessonDescription = lessonDescription;
    }

    @Override
    public String toString() {
        return "VideoLesson{" +
                "lessonID=" + lessonID +
                ", topicID=" + topicID +
                ", lessonNumber=" + lessonNumber +
                ", maxScore=" + maxScore +
                ", passingScore=" + passingScore +
                ", videoLink='" + videoLink + '\'' +
                ", lessonTitle='" + lessonTitle + '\'' +
                ", lessonDescription='" + lessonDescription + '\'' +
                '}';
    }
}
