package com.springPackage.Model;

public class User {

    private int id;
    private String name;
    private String email;

    // empty constructor (IMPORTANT)
    public User() {}

    // getters & setters : it use to access data with control
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {              //  controlled read
        return name;
    }
    public void setName(String name) {     //  controlled write
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}

