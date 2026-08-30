package com.example.demo;

import java.util.HashMap;
import java.util.Map;

public class UserService {

    private final Map<String, String> usersByEmail = new HashMap<>();

    public void registerUser(String email, String displayName) {
        usersByEmail.put(email, displayName);
    }

    public String getDisplayName(String email) {
        return usersByEmail.get(email);
    }
}
