package dtopractice;

import java.util.ArrayList;
import java.util.List;

public class UserRepo {

    List<User> users = new ArrayList<User>();

    public void saveUser(User user) {
        users.add(user);
    }

    public List<User> getUsers() {
        return users;
    }

    public void deleteUser(User user) {
        users.remove(user);
    }

    public User getUserByEmail(String email) {
        return users.stream().filter(user -> user.getEmail().equals(email)).
                findFirst().orElse(null);
    }
}
