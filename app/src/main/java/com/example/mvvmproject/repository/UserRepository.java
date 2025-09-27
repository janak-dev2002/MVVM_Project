package com.example.mvvmproject.repository;

import com.example.mvvmproject.model.User;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class - handles data operations
 * This acts as a single source of truth for data in MVVM pattern
 */
public class UserRepository {
    private static UserRepository instance;
    private List<User> userList;

    private UserRepository() {
        userList = new ArrayList<>();
        // Initialize with some sample data
        loadSampleData();
    }

    public static UserRepository getInstance() {
        if (instance == null) {
            instance = new UserRepository();
        }
        return instance;
    }

    private void loadSampleData() {
        userList.add(new User("John Doe", "john.doe@email.com", 28, "123-456-7890"));
        userList.add(new User("Jane Smith", "jane.smith@email.com", 32, "098-765-4321"));
        userList.add(new User("Mike Johnson", "mike.johnson@email.com", 25, "555-123-4567"));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userList);
    }

    public void addUser(User user) {
        userList.add(user);
    }

    public void updateUser(int position, User user) {
        if (position >= 0 && position < userList.size()) {
            userList.set(position, user);
        }
    }

    public void deleteUser(int position) {
        if (position >= 0 && position < userList.size()) {
            userList.remove(position);
        }
    }

    public User getUserAt(int position) {
        if (position >= 0 && position < userList.size()) {
            return userList.get(position);
        }
        return null;
    }

    public int getUserCount() {
        return userList.size();
    }
}
