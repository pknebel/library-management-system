package br.com.projeto.library.system.model;

public class Manager extends User{

    public String username;
    public String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Manager(String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
    }

    @Override
    public String getRole() {
        return "Manager";
    }

}
