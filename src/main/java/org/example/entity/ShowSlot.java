package org.example.entity;

import java.util.LinkedList;
import java.util.Queue;

public class ShowSlot {
    private final String timeSlot;
    private int capacity;
    private int booked;
    private final Queue<Booking> waitlist = new LinkedList<>();

    public ShowSlot(String timeSlot, int capacity) {
        this.timeSlot = timeSlot;
        this.capacity = capacity;
        this.booked = 0;
    }

    public boolean isAvailable(int persons) {
        return (capacity - booked) >= persons;
    }

    public void book(int persons) {
        booked += persons;
    }

    public void cancel(int persons) {
        booked -= persons;
    }

    public void addToWaitlist(Booking booking) {
        waitlist.add(booking);
    }

    public Booking getNextFromWaitlist() {
        return waitlist.poll();
    }

    public Queue<Booking> getWaitlist() {
        return waitlist;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBooked() {
        return booked;
    }
}

