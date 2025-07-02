package org.example.services;

import org.example.models.User;

import java.util.*;

public class UserService {
    private final Map<String, User> users = new HashMap<>();

    public User registerUser(String id, String name) {
        User user = new User(id, name);
        users.put(id, user);
        return user;
    }

    public User getUserById(String userId) {
        return users.get(userId);
    }
}


// user can ask a question, answer a question, upvote, downvote
