package application;

public class User {
    private int id;
    private String username;
    private String password;  

    public User() { }

    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return password;
    }
    public void setPasswordHash(String password) {
        this.password = password;
    }
}
