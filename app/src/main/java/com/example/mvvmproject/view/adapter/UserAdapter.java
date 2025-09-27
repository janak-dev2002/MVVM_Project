package com.example.mvvmproject.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvmproject.R;
import com.example.mvvmproject.model.User;
import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for RecyclerView to display users
 * Part of the View layer in MVVM pattern
 */
public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {
    private List<User> userList;
    private OnUserClickListener onUserClickListener;

    public interface OnUserClickListener {
        void onUserClick(int position);
        void onUserLongClick(int position);
    }

    public UserAdapter() {
        this.userList = new ArrayList<>();
    }

    public void setOnUserClickListener(OnUserClickListener listener) {
        this.onUserClickListener = listener;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = userList.get(position);
        holder.bind(user);
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    class UserViewHolder extends RecyclerView.ViewHolder {
        private TextView tvName, tvEmail, tvAge, tvPhone;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvEmail = itemView.findViewById(R.id.tv_email);
            tvAge = itemView.findViewById(R.id.tv_age);
            tvPhone = itemView.findViewById(R.id.tv_phone);

            itemView.setOnClickListener(v -> {
                if (onUserClickListener != null) {
                    onUserClickListener.onUserClick(getAdapterPosition());
                }
            });

            itemView.setOnLongClickListener(v -> {
                if (onUserClickListener != null) {
                    onUserClickListener.onUserLongClick(getAdapterPosition());
                }
                return true;
            });
        }

        public void bind(User user) {
            tvName.setText(user.getName());
            tvEmail.setText(user.getEmail());
            tvAge.setText("Age: " + user.getAge());
            tvPhone.setText(user.getPhone());
        }
    }
}
