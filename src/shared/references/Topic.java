package shared.references;

import java.util.Objects;

/**
 * The Topic class represents a topic with a unique ID, description, and number.
 *
 * @author rouxvick
 * @version 1.0
 */
public class Topic {
    /**
     * The unique identifier for the topic.
     */
    private final String topicID;

    /**
     * The title of the topic
     */
    private String topicTitle;


    /**
     * The description of the topic.
     */
    private String topicDescription;

    /**
     * The number associated with the topic.
     */
    private int topicNumber;

    /**
     * Constructs a new Topic with the specified ID, description, and number.
     *
     * @param topicID          the unique identifier for the topic
     * @param topicTitle       the title of the topic
     * @param topicDescription the description of the topic
     * @param topicNumber      the number associated with the topic
     */
    public Topic(String topicID, String topicTitle, String topicDescription, int topicNumber) {
        this.topicID = topicID;
        this.topicTitle = topicTitle;
        this.topicDescription = topicDescription;
        this.topicNumber = topicNumber;
    }

    /**
     * Returns the unique identifier of the topic.
     *
     * @return the unique identifier of the topic
     */
    public String getTopicID() {
        return topicID;
    }

    /**
     * Returns the title of the topic.
     *
     * @return the title of the topic
     */
    public String getTopicTitle() {
        return topicTitle;
    }

    /**
     * Returns the description of the topic.
     *
     * @return the description of the topic
     */
    public String getTopicDescription() {
        return topicDescription;
    }

    /**
     * Sets the description of the topic.
     *
     * @param topicDescription the new description of the topic
     */
    public void setTopicDescription(String topicDescription) {
        this.topicDescription = topicDescription;
    }

    /**
     * Returns the number associated with the topic.
     *
     * @return the number associated with the topic
     */
    public int getTopicNumber() {
        return topicNumber;
    }

    /**
     * Sets the number associated with the topic.
     *
     * @param topicNumber the new number associated with the topic
     */
    public void setTopicNumber(int topicNumber) {
        this.topicNumber = topicNumber;
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     *
     * @param object the reference object with which to compare
     * @return {@code true} if this object is the same as the object argument;
     * {@code false} otherwise
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Topic topic = (Topic) object;
        return topicNumber == topic.topicNumber && Objects.equals(topicID, topic.topicID) && Objects.equals(topicTitle, topic.topicTitle) && Objects.equals(topicDescription, topic.topicDescription);
    }

    /**
     * Returns a hash code value for the topic.
     *
     * @return a hash code value for the topic
     */
    @Override
    public int hashCode() {
        return Objects.hash(topicID, topicDescription, topicNumber);
    }

    /**
     * Returns a string representation of the topic.
     *
     * @return a string representation of the topic
     */
    @Override
    public String toString() {
        return "Topic{" +
                "topicID='" + topicID + '\'' +
                ", topicDescription='" + topicDescription + '\'' +
                ", topicNumber=" + topicNumber +
                '}';
    }
}
