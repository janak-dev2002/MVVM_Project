package com.example.mvvmproject;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.mvvmproject.model.User;
import com.example.mvvmproject.view.adapter.UserAdapter;
import com.example.mvvmproject.view.dialog.UserDialogHelper;
import com.example.mvvmproject.viewmodel.UserViewModel;

/**
 * MainActivity - Main View component in MVVM pattern
 * Observes ViewModel and updates UI accordingly
 */
public class MainActivity extends AppCompatActivity implements UserAdapter.OnUserClickListener {

    private UserViewModel userViewModel;
    private UserAdapter userAdapter;
    private TextView tvMessage;
    private int selectedUserPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        initializeViews();

        // Initialize ViewModel
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        // Setup RecyclerView
        setupRecyclerView();

        // Setup Observers
        setupObservers();

        // Setup click listeners
        setupClickListeners();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void initializeViews() {
        tvMessage = findViewById(R.id.tv_message);
    }

    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recycler_view_users);
        userAdapter = new UserAdapter();
        userAdapter.setOnUserClickListener(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(userAdapter);
    }

    private void setupObservers() {
        // Observe users list
        userViewModel.getUsersLiveData().observe(this, users -> {
            if (users != null) {
                userAdapter.setUserList(users);
            }
        });

        // Observe messages
        userViewModel.getMessageLiveData().observe(this, message -> {
            if (message != null && !message.isEmpty()) {
                showMessage(message);
                // Clear message after showing
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    hideMessage();
                    userViewModel.clearMessage();
                }, 3000);
            }
        });

        // Observe selected user
        userViewModel.getSelectedUserLiveData().observe(this, user -> {
            if (user != null) {
                showEditUserDialog(user);
            }
        });
    }

    private void setupClickListeners() {
        FloatingActionButton fabAddUser = findViewById(R.id.fab_add_user);
        fabAddUser.setOnClickListener(v -> showAddUserDialog());
    }

    private void showMessage(String message) {
        tvMessage.setText(message);
        tvMessage.setVisibility(View.VISIBLE);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void hideMessage() {
        tvMessage.setVisibility(View.GONE);
    }

    private void showAddUserDialog() {
        UserDialogHelper.showAddUserDialog(this, new UserDialogHelper.UserDialogListener() {
            @Override
            public void onSave(String name, String email, String age, String phone) {
                userViewModel.addUser(name, email, age, phone);
            }

            @Override
            public void onCancel() {
                // Do nothing
            }
        });
    }

    private void showEditUserDialog(User user) {
        UserDialogHelper.showEditUserDialog(this, user, new UserDialogHelper.UserDialogListener() {
            @Override
            public void onSave(String name, String email, String age, String phone) {
                if (selectedUserPosition != -1) {
                    userViewModel.updateUser(selectedUserPosition, name, email, age, phone);
                    selectedUserPosition = -1;
                }
            }

            @Override
            public void onCancel() {
                selectedUserPosition = -1;
            }
        });
    }

    @Override
    public void onUserClick(int position) {
        selectedUserPosition = position;
        userViewModel.selectUser(position);
    }

    @Override
    public void onUserLongClick(int position) {
        showDeleteConfirmationDialog(position);
    }

    private void showDeleteConfirmationDialog(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Delete User")
                .setMessage("Are you sure you want to delete this user?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    userViewModel.deleteUser(position);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}