package users;

import utils.PropertyReader;

public class UserFactory {
    public static User withAdminPermission() {
        return new User(PropertyReader.getProperty("sausedemo.user"),
                PropertyReader.getProperty("sausedemo.password"));
    }

    public static User withLockedUserPermission() {
        return new User(PropertyReader.getProperty("sausedemo.locked_user"),
                PropertyReader.getProperty("sausedemo.password"));
    }

    public static User withUsernameOnly(String username) {
        return new User(username, PropertyReader.getProperty("sausedemo.user"));
    }

    public static User withPasswordOnly(String password) {
        return new User(PropertyReader.getProperty("sausedemo.password"), password);
    }

    public static User emptyUser() {
        return new User("", "");
    }
}
