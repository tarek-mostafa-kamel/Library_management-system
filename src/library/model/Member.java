package library.model;

public class Member extends USER {
    public Member(String username, String password, int userId) {
        super(username, password, userId);
    }
    // public Member(){};

    @Override
    public String getRole() {
        return "Member";
    }
}
