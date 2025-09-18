package org.example;


import org.example.services.ShowBookingService;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ShowBookingService service = new ShowBookingService();

        service.registerShow("CID", "Comedy");
        Map<String, Integer> slots1 = new HashMap<>();
        slots1.put("09:00-10:00", 3);
        slots1.put("12:00-13:00", 2);
        slots1.put("15:00-16:00", 5);
        service.onboardSlots("CID", slots1);

        service.registerShow("IPL", "Sports");
        Map<String, Integer> slots2 = new HashMap<>();
        slots2.put("10:00-11:00", 3);
        slots2.put("13:00-14:00", 2);
        slots2.put("17:00-18:00", 1);

        service.onboardSlots("IPL", slots2);

        service.showAvailabilityByGenre("Comedy");

        service.bookTicket("UserA", "CID", "12:00-13:00", 2);
        service.bookTicket("UserB", "CID", "12:00-13:00", 1);
        service.cancelBooking(1000);

        service.showTrendingShow();
    }
}
