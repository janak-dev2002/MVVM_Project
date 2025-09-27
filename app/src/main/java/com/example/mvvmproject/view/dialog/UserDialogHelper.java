package com.example.mvvmproject.view.dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import com.google.android.material.textfield.TextInputEditText;
import com.example.mvvmproject.R;
import com.example.mvvmproject.model.User;

/**
 * Dialog helper class for user input
 * Part of the View layer in MVVM pattern
 */
public class UserDialogHelper {

    public interface UserDialogListener {
        void onSave(String name, String email, String age, String phone);
        void onCancel();
    }

    public static void showAddUserDialog(Context context, UserDialogListener listener) {
        showUserDialog(context, "Add User", null, listener);
    }

    public static void showEditUserDialog(Context context, User user, UserDialogListener listener) {
        showUserDialog(context, "Edit User", user, listener);
    }

    private static void showUserDialog(Context context, String title, User user, UserDialogListener listener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_user, null);

        TextInputEditText etName = dialogView.findViewById(R.id.et_name);
        TextInputEditText etEmail = dialogView.findViewById(R.id.et_email);
        TextInputEditText etAge = dialogView.findViewById(R.id.et_age);
        TextInputEditText etPhone = dialogView.findViewById(R.id.et_phone);
        Button btnSave = dialogView.findViewById(R.id.btn_save);
        Button btnCancel = dialogView.findViewById(R.id.btn_cancel);

        // If editing, populate fields with existing user data
        if (user != null) {
            etName.setText(user.getName());
            etEmail.setText(user.getEmail());
            etAge.setText(String.valueOf(user.getAge()));
            etPhone.setText(user.getPhone());
        }

        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        btnSave.setOnClickListener(v -> {
            String name = etName.getText() != null ? etName.getText().toString().trim() : "";
            String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
            String age = etAge.getText() != null ? etAge.getText().toString().trim() : "";
            String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";

            if (listener != null) {
                listener.onSave(name, email, age, phone);
            }
            dialog.dismiss();
        });

        btnCancel.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCancel();
            }
            dialog.dismiss();
        });

        dialog.show();
    }
}
