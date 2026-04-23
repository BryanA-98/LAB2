import java.util.ArrayList;

public class Data {

    public static ArrayList<User> users = new ArrayList<>();

    static {
        users.add(new User("admin", "Admin123!", "ADMIN", true));
        users.add(new User("user1", "User123!", "USER", true));
        users.add(new User("user2", "User123!", "USER", true));
        users.add(new User("user3", "User123!", "USER", true));
        users.add(new User("user4", "User123!", "USER", true));
    }

    public static User findUser(String username) {
        for (User u : users) {
            if (u.username.equals(username) && u.active) {
                return u;
            }
        }
        return null;
    }
}