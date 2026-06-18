package com.example.ecostayappfinal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class MessageAdapter extends BaseAdapter {

    private Context context;
    private List<ContactMessage> messages;

    public MessageAdapter(Context context, List<ContactMessage> messages) {
        this.context = context;
        this.messages = messages;
    }

    @Override
    public int getCount() {
        return messages.size();
    }

    @Override
    public Object getItem(int position) {
        return messages.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {

            convertView = LayoutInflater.from(context).inflate(R.layout.item_message, parent, false);
        }


        ContactMessage message = messages.get(position);


        TextView userNameTextView = convertView.findViewById(R.id.messageUserName);
        TextView userEmailTextView = convertView.findViewById(R.id.messageUserEmail);
        TextView messageContentTextView = convertView.findViewById(R.id.messageContent);

        userNameTextView.setText(message.getName());
        userEmailTextView.setText(message.getEmail());
        messageContentTextView.setText(message.getMessage());

        return convertView;
    }
}
