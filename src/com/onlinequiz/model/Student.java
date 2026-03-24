package com.onlinequiz.model;

import java.io.Serializable;
import java.util.UUID;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String username;
    private String password;
    private String displayName;

    public Student(String username, String password, String displayName) {
        this.id = UUID.randomUUID().toString();
        this.username = username;
        this.password = password;
        this.displayName = displayName;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getDisplayName() { return displayName; }
}
