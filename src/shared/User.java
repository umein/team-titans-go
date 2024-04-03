package shared;

public class User {
    private int userID;
    private String username;
    private String email;
    private String lastName;
    private String firstName;
    private String password;
    private String userType;
    private String contactNumber;

    public User(int userID, String username, String email, String lastName, String firstName, String password, String userType, String contactNumber) {
        this.userID = userID;
        this.username = username;
        this.email = email;
        this.lastName = lastName;
        this.firstName = firstName;
        this.password = password;
        this.userType = userType;
        this.contactNumber = contactNumber;
    }

    // Getters and setters
    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "User ID: " + userID + "\nUsername: " + username + "\nEmail: " + email + "\nLast Name: " + lastName +
                "\nFirst Name: " + firstName + "\nUser Type: " + userType + "\nContact Number: " + contactNumber;
    }
}
