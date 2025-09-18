package org.example.services;

import org.example.entity.Booking;
import org.example.entity.LiveShow;
import org.example.entity.ShowSlot;
import org.example.strategies.ShowRankingStrategy;

import org.example.strategies.StartTimeRankingStrategy;

import java.util.*;

public class ShowBookingService {
    private final Map<String, LiveShow> showMap = new HashMap<>();
    private final Map<Integer, Booking> bookings = new HashMap<>();
    private final Map<String, List<Booking>> userBookings = new HashMap<>();
    private final ShowRankingStrategy rankingStrategy = new StartTimeRankingStrategy();

    public void registerShow(String showName, String genre) {
        if (showMap.containsKey(showName)) {
            System.out.println("Show already registered.");
            return;
        }
        showMap.put(showName, new LiveShow(showName, genre));
        System.out.println(showName + " show is registered !!");
    }

    public void onboardSlots(String showName, Map<String, Integer> slotCapacities) {
        LiveShow show = showMap.get(showName);
        if (show == null) {
            System.out.println("Show not found.");
            return;
        }

        for (Map.Entry<String, Integer> entry : slotCapacities.entrySet()) {
            boolean valid = show.addSlot(entry.getKey(), entry.getValue());
            if (!valid) {
                System.out.println("Invalid slot: " + entry.getKey());
                return;
            }
        }
        System.out.println("Done!");
    }

    public void showAvailabilityByGenre(String genre) {
        for (LiveShow show : showMap.values()) {
            if (show.getGenre().equalsIgnoreCase(genre)) {
                List<Map.Entry<String, ShowSlot>> slots = rankingStrategy.rank(show.getSlots());
                for (Map.Entry<String, ShowSlot> entry : slots) {
                    ShowSlot slot = entry.getValue();
                    if (slot.isAvailable(1)) {
                        System.out.println(show.getName() + ": (" + slot.getTimeSlot() + ") " + (slot.getCapacity() - slot.getBooked()));
                    }
                }
            }
        }
    }

    public void bookTicket(String user, String showName, String time, int persons) {
        LiveShow show = showMap.get(showName);
        if (show == null) {
            System.out.println("Show not found.");
            return;
        }

        ShowSlot slot = show.getSlot(time);
        if (slot == null) {
            System.out.println("Slot not available.");
            return;
        }

        if (userBookings.containsKey(user)) {
            for (Booking b : userBookings.get(user)) {
                if (b.getTimeSlot().equals(time)) {
                    System.out.println("Cannot book multiple shows in the same time slot.");
                    return;
                }
            }
        }

        Booking booking = new Booking(user, showName, time, persons);

        if (slot.isAvailable(persons)) {
            slot.book(persons);
            show.incrementTickets(persons);
            bookings.put(booking.getId(), booking);
            userBookings.computeIfAbsent(user, k -> new ArrayList<>()).add(booking);
            System.out.println("Booked. Booking id: " + booking.getId());
        } else {
            slot.addToWaitlist(booking);
            System.out.println("Slot full. Added to waitlist.");
        }
    }

    public void cancelBooking(int bookingId) {
        Booking booking = bookings.remove(bookingId);
        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        LiveShow show = showMap.get(booking.getShowName());
        ShowSlot slot = show.getSlot(booking.getTimeSlot());

        slot.cancel(booking.getPersons());
        show.decrementTickets(booking.getPersons());

        userBookings.get(booking.getUser()).removeIf(b -> b.getId() == bookingId);


        Booking waitlisted = slot.getNextFromWaitlist();
        if (waitlisted != null && slot.isAvailable(waitlisted.getPersons())) {
            slot.book(waitlisted.getPersons());
            show.incrementTickets(waitlisted.getPersons());
            bookings.put(waitlisted.getId(), waitlisted);
            userBookings.computeIfAbsent(waitlisted.getUser(), k -> new ArrayList<>()).add(waitlisted);
            System.out.println("Booking moved from waitlist. Booking id: " + waitlisted.getId());
        }

        System.out.println("Booking Canceled");
    }

    public void showTrendingShow() {
        LiveShow trending = showMap.values().stream()
                .max(Comparator.comparing(LiveShow::getTicketsBooked)).orElse(null);

        if (trending != null) {
            System.out.println("Trending Show: " + trending.getName() + " with " + trending.getTicketsBooked() + " tickets.");
        } else {
            System.out.println("No trending show yet.");
        }
    }
}
