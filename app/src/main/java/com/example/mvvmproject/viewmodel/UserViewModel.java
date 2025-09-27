package com.example.mvvmproject.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.mvvmproject.model.User;
import com.example.mvvmproject.repository.UserRepository;
import java.util.List;

/**
 * ViewModel class - acts as a bridge between View and Model
 * Manages UI-related data and handles business logic
 */
public class UserViewModel extends ViewModel {
    private UserRepository userRepository;
    private MutableLiveData<List<User>> usersLiveData;
    private MutableLiveData<String> messageLiveData;
    private MutableLiveData<User> selectedUserLiveData;

    public UserViewModel() {
        userRepository = UserRepository.getInstance();
        usersLiveData = new MutableLiveData<>();
        messageLiveData = new MutableLiveData<>();
        selectedUserLiveData = new MutableLiveData<>();
        loadUsers();
    }

    public LiveData<List<User>> getUsersLiveData() {
        return usersLiveData;
    }

    public LiveData<String> getMessageLiveData() {
        return messageLiveData;
    }

    public LiveData<User> getSelectedUserLiveData() {
        return selectedUserLiveData;
    }

    public void loadUsers() {
        List<User> users = userRepository.getAllUsers();
        usersLiveData.setValue(users);
    }

    public void addUser(String name, String email, String ageStr, String phone) {
        if (validateInput(name, email, ageStr, phone)) {
            try {
                int age = Integer.parseInt(ageStr);
                User user = new User(name, email, age, phone);
                userRepository.addUser(user);
                loadUsers(); // Refresh the list
                messageLiveData.setValue("User added successfully!");
            } catch (NumberFormatException e) {
                messageLiveData.setValue("Please enter a valid age");
            }
        }
    }

    public void updateUser(int position, String name, String email, String ageStr, String phone) {
        if (validateInput(name, email, ageStr, phone)) {
            try {
                int age = Integer.parseInt(ageStr);
                User user = new User(name, email, age, phone);
                userRepository.updateUser(position, user);
                loadUsers(); // Refresh the list
                messageLiveData.setValue("User updated successfully!");
            } catch (NumberFormatException e) {
                messageLiveData.setValue("Please enter a valid age");
            }
        }
    }

    public void deleteUser(int position) {
        userRepository.deleteUser(position);
        loadUsers(); // Refresh the list
        messageLiveData.setValue("User deleted successfully!");
    }

    public void selectUser(int position) {
        User user = userRepository.getUserAt(position);
        selectedUserLiveData.setValue(user);
    }

    private boolean validateInput(String name, String email, String age, String phone) {
        if (name == null || name.trim().isEmpty()) {
            messageLiveData.setValue("Name cannot be empty");
            return false;
        }
        if (email == null || email.trim().isEmpty()) {
            messageLiveData.setValue("Email cannot be empty");
            return false;
        }
        if (age == null || age.trim().isEmpty()) {
            messageLiveData.setValue("Age cannot be empty");
            return false;
        }
        if (phone == null || phone.trim().isEmpty()) {
            messageLiveData.setValue("Phone cannot be empty");
            return false;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            messageLiveData.setValue("Please enter a valid email address");
            return false;
        }
        return true;
    }

    public void clearMessage() {
        messageLiveData.setValue("");
    }
}
