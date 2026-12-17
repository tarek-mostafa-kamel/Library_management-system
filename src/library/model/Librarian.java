package library.model;

public class Librarian extends USER {
    public Librarian(String username, String password, int userId) {
        super(username, password, userId);
    }

    @Override
    public String getRole() {
        return "Librarian";
    }
    
}
