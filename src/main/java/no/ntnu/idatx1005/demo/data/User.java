package no.ntnu.idatx1005.demo.data;


import java.util.Objects;

/**
 * Class for the User object as saved in database
 */
public class User {
    private int userId;
    private String username;
    private String password;
    private byte[] salt;

    public User(){}

    /**
     * Constructor for the User class
     * 
     * @param userId The id of the user
     * @param username The username of the user
     * @param password The password of the user
     */
    public User(int userId, String username, String password, byte[] salt){
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.salt = salt;
    }

    /**
     * Get the user id
     *
     * @return The user id
     */
    public int getUserId() {
        return userId;
    }

    /**
     * Set the user id
     *
     * @param userId The user id
     */
    public void setUserId(int userId) {
        this.userId = userId;
    }

    /**
     * Get the username
     *
     * @return The username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Set the username
     *
     * @param username The username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Get the password
     *
     * @return The password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Set the password
     *
     * @param password The password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Get the salt
     *
     * @return The salt
     */
    public byte[] getSalt() {
        return salt;
    }

    /**
     * Set the salt
     *
     * @param salt The salt
     */
    public void setSalt(byte[] salt) {
        this.salt = salt;
    }

    /**
     * Equals method for the User class
     * @param o The object to compare
     * @return True if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return userId == user.userId;
    }

    /**
     * Hashcode for the User class
     * @return The hashcode
     */
    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }
}
