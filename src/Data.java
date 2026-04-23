import java.util.ArrayList;

public class Data {

    public static ArrayList<User> users = new ArrayList<>();

    static {
        users.add(new User("admin", "AdminSecure123!", "ADMIN", true));
        users.add(new User("user1", "UserSecure123!", "USER", true));
        users.add(new User("user2", "UserSecure234!", "USER", true));
        users.add(new User("user3", "UserSecure345!", "USER", true));
        users.add(new User("user4", "UserSecure456!", "USER", true));
    }

    public static User findUser(String username) {
        for (User u : users) {
            if (u.username.equals(username)) {
                return u;
            }
        }
        return null;
    }
}