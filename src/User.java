public class User {

    public String username;
    public String password;
    public String role;
    public boolean active;

    public User(String username, String password, String role, boolean active) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.active = active;
    }
}