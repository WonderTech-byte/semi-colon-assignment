package dtopractice;

public class UserDTO {
    private String firstname;
    private String surname;
    private String email;
    private String password;

    public UserDTO(String firstname, String surname, String email, String password) {
        this.firstname = firstname;
        this.surname = surname;
        this.email = email;
        this.password = password;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getSurname() {
        return surname;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String toString(){
        return firstname + " " + surname + " " + email;
    }
}
