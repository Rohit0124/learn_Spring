package com.springPackage.Service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;
import com.springPackage.Model.User;

@Service
public class UserService {

    private ArrayList<User> users = new ArrayList<>();

    public User saveUser(User user) {
        users.add(user);
        return user;
    }

    public ArrayList<User> getAllUsers() {
        return users;
    }
}

