package com.springPackage.Model;

public class Contact {

    private String name;
    private String phone;

    // empty constructor (important for Spring)
    public Contact() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
