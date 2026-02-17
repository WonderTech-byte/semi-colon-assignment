package dtopractice;

import java.util.List;

public class UserController {
    UserService userService = new UserService();

    public void createUser(UserDTO user){
        userService.saveUser(user);
    }

    public User getUserByEmail(String email){
        return userService.getUserByEmail(email);
    }

    public List<User> getAllUsers(){
        return userService.repository.getUsers();
    }
}
