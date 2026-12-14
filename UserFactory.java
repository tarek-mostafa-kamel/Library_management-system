public class UserFactory {

    public static USER createUser(String type, String username, String password, int userId) {

        if (type.equalsIgnoreCase("member")) {
            return new Member(username, password, userId);

        } else if (type.equalsIgnoreCase("librarian")) {
            return new Librarian(username, password, userId);

        } else if (type.equalsIgnoreCase("admin")) {
            return new Admin(username, password, userId);

        } else {
            System.out.println("Unknown user type: " + type);
            return null;
        }
    }
}