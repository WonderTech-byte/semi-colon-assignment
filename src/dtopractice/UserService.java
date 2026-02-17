package dtopractice;

import java.util.UUID;

public class UserService {

    UserRepo repository = new UserRepo();

    public void saveUser(UserDTO dto){
        repository.saveUser(
                new User(
                        UUID.randomUUID().toString(),
                        dto.getFirstname(),
                        dto.getSurname(),
                        dto.getEmail(),
                        dto.getPassword()
                )
        );
    }


    public User getUserByEmail(String email){
        return repository.getUserByEmail(email);
    }
}
