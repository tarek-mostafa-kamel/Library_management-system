package library.factory;

import library.model.Admin;
import library.model.Librarian;
import library.model.Member;
import library.model.USER;
import library.singleton.Logger;

public class UserFactory {

    public static USER createUser(String type, String username, String password, int userId) {

        if (type == null) {
            Logger.getInstance().warn("Attempted to create user with null type.");
            return null;
        }

        if (type.equalsIgnoreCase("member")) {
            Logger.getInstance().info("Created Member user: " + username);
            return new Member(username, password, userId);

        } else if (type.equalsIgnoreCase("librarian")) {
            Logger.getInstance().info("Created Librarian user: " + username);
            return new Librarian(username, password, userId);

        } else if (type.equalsIgnoreCase("admin")) {
            Logger.getInstance().info("Created Admin user: " + username);
            return new Admin(username, password, userId);

        } else {
            Logger.getInstance().warn("Unknown user type requested: " + type);
            return null;
        }
    }
}
