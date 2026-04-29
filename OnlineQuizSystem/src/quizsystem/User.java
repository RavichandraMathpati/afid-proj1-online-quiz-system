package quizsystem;

/**
 * Model class representing a User of the Quiz System.
 * Holds the basic information stored in the `users` table.
 */
public class User {

    private int id;
    private String username;
    private String password;

    // Default (no-arg) constructor
    public User() {
    }

    // Constructor used when reading rows from the DB (id is known)
    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // Constructor used when registering a new user (id auto-generated)
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // ---------- Getters and Setters ----------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username + "'}";
    }
}
