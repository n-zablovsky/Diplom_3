package user;

import java.util.UUID;

public class UserGenerator {
    public static User getRandomUser() {
        String email = "user_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
        String name = "User_" + UUID.randomUUID().toString().substring(0, 5);
        String password = "pass_" + UUID.randomUUID().toString().substring(0, 8);
        return new User(email, name, password);
    }

    public static User getUserWithIncorrectPassword() {
        User user = getRandomUser();
        return new User(user.getEmail(), user.getName(), "1234");
    }
}