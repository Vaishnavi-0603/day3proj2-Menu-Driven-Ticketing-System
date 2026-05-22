package com.day3proj2.services;

import com.day3proj2.exceptions.InvalidAgeException;
import com.day3proj2.models.User;

public class UserService {
    public User registerUser(String username, int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be 18 or above. Got: " + age);
        return new User(username, age);
    }
}
