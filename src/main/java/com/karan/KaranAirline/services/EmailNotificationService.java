package com.karan.KaranAirline.services;

import com.karan.KaranAirline.entities.Booking;
import com.karan.KaranAirline.entities.User;

public interface EmailNotificationService {

    void sendBookingTickerEmail(Booking booking);
    void sendWelcomeEmail(User user);

}
