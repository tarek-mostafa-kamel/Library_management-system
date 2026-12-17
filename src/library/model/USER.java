package library.model;

public abstract class USER {
    protected String username;
    protected String password;
    protected int userId;

    public USER(String username, String password, int userId) {
        this.username = username;
        this.password = password;
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getUserId() {
        return userId;
    }
    public abstract String getRole();
}