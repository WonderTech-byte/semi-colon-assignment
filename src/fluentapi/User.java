package fluentapi;

public class User {
    private String name;
    private String email;
    private int age;



   User(UserBuilder builder) {
       this.name = builder.getName();
       this.email = builder.getEmail();
       this.age = builder.getAge();

   }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
       return "{\n"  + "\tname: " + name +
                       "\n\temail: " + email +
                       "\n\tage: " + age +
               "\n}";
    }


}
