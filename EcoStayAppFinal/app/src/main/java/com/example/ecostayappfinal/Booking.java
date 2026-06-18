package com.example.ecostayappfinal;

public class Booking {
    private int bookingId;
    private int userId;
    private String roomType;
    private String checkinDate;
    private String checkoutDate;


    public Booking(int bookingId, int userId, String roomType, String checkinDate, String checkoutDate) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.roomType = roomType;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;
    }


    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getRoomType() {
        return roomType;
    }
}

