package com.example.blog.Entity;

public class loginRequest {
    private String username;
    private String password;

    public loginRequest() {}

    public loginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // ✅ Getter & Setter for username
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // ✅ Getter & Setter for password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
