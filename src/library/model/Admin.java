package library.model;

public class Admin extends USER {
    public Admin(String username, String password, int userId) {
        super(username, password, userId);
    }

    @Override
    public String getRole() {
        return "Admin";
    }
    
}
