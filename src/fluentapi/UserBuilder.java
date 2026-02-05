package fluentapi;

public class UserBuilder {

    private String name = "Unknown";
    private String email  = "Unknown";
    private int age = 0;


    public UserBuilder name(String name) {
        this.name = name;
        return this;
    }

    public static UserBuilder builder() {
        return new UserBuilder();
    }


    public UserBuilder email(String email) {
        this.email = email;
        return this;
    }

    public UserBuilder age(int age) {
        this.age = age;
        return this;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public User build() {
        return new User(this);
    }
}
