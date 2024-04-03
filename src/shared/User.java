package shared;

public class User {
    private String userID;
    private String username;
    private String email;
    private String lastName;
    private String firstName;
    private String password;
    private String userType;
    private int contactNumber;

    public User(String userID, String username, String email, String lastName, String firstName, String password, int contactNumber, String userType) {
        this.userID = userID;
        this.username = username;
        this.email = email;
        this.lastName = lastName;
        this.firstName = firstName;
        this.password = password;
        this.contactNumber = contactNumber;
        this.userType = userType;
    }


    // Getters and setters
    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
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

    public int getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(int contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "User ID: " + userID + "\nUsername: " + username + "\nEmail: " + email + "\nLast Name: " + lastName +
                "\nFirst Name: " + firstName + "\nUser Type: " + userType + "\nContact Number: " + contactNumber;
    }
}
