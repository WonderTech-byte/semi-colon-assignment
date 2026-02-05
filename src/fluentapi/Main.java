package fluentapi;

import static fluentapi.UserBuilder.builder;

public class Main {

    static void main(String[] args) {

        User user = builder()
                .name("samuel")
                .age(25)
                .email("omosefunmi")
                .build();

        user.setAge(70);
        System.out.println(user.toString());
    }
}
