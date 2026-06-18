package com.example.ecostayappfinal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class UserAdapter extends ArrayAdapter<User> {

    private Context context;
    private List<User> users;

    public UserAdapter(Context context, List<User> users) {
        super(context, 0, users);
        this.context = context;
        this.users = users;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_user, parent, false);
        }

        User user = users.get(position);

        TextView userNameTextView = convertView.findViewById(R.id.userNameTextView);
        TextView userEmailTextView = convertView.findViewById(R.id.userEmailTextView);

        userNameTextView.setText(user.getName());
        userEmailTextView.setText(user.getEmail());

        return convertView;
    }
}
