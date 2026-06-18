package com.example.ecostayappfinal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private Context context;
    private List<Room> roomList;
    private DatabaseHelper dbHelper;

    public RoomAdapter(Context context, List<Room> roomList, DatabaseHelper dbHelper) {
        this.context = context;
        this.roomList = roomList;
        this.dbHelper = dbHelper;
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_room, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room room = roomList.get(position);
        holder.roomName.setText(room.getName());
        holder.roomPrice.setText(room.getPrice());
        holder.roomDesc.setText(room.getDescription());

        holder.bookButton.setOnClickListener(v -> {
            boolean success = dbHelper.saveBooking(room.getName(), room.getPrice());
            if (success) {
                Toast.makeText(context, "Booked: " + room.getName(), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Failed to book", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    public static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView roomName, roomPrice, roomDesc;
        Button bookButton;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            roomName = itemView.findViewById(R.id.textRoomName);
            roomPrice = itemView.findViewById(R.id.textRoomPrice);
            roomDesc = itemView.findViewById(R.id.textRoomDesc);
            bookButton = itemView.findViewById(R.id.buttonBook);
        }
    }
}
