package org.example.entity;

public class Booking {
    private static int bookingIdCounter = 1000;
    private final int id;
    private final String user;
    private final String showName;
    private final String timeSlot;
    private final int persons;

    public Booking(String user, String showName, String timeSlot, int persons) {
        this.id = bookingIdCounter++;
        this.user = user;
        this.showName = showName;
        this.timeSlot = timeSlot;
        this.persons = persons;
    }

    public int getPersons() {
        return persons;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public String getShowName() {
        return showName;
    }

    public String getUser() {
        return user;
    }

    public int getId() {
        return id;
    }

    public static int getBookingIdCounter() {
        return bookingIdCounter;
    }
}


