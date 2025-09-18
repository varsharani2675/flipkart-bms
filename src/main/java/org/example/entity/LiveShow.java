package org.example.entity;

import java.util.HashMap;
import java.util.Map;

public class LiveShow {
    private final String name;
    private final String genre;
    private final Map<String, ShowSlot> slots = new HashMap<>();
    private int ticketsBooked = 0;

    public LiveShow(String name, String genre) {
        this.name = name;
        this.genre = genre;
    }

    public boolean addSlot(String time, int capacity) {
        if (!time.matches("\\d{2}:\\d{2}-\\d{2}:\\d{2}")) return false;
        if (slots.containsKey(time)) return false;
        slots.put(time, new ShowSlot(time, capacity));
        return true;
    }

    public ShowSlot getSlot(String time) {
        return slots.get(time);
    }

    public Map<String, ShowSlot> getSlots() {
        return slots;
    }

    public void incrementTickets(int count) {
        ticketsBooked += count;
    }

    public void decrementTickets(int count) {
        ticketsBooked -= count;
    }

    public int getTicketsBooked() {
        return ticketsBooked;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }
}

