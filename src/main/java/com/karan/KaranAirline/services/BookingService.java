package com.karan.KaranAirline.services;

import com.karan.KaranAirline.dtos.BookingDTO;
import com.karan.KaranAirline.dtos.CreateBookingRequest;
import com.karan.KaranAirline.dtos.Response;
import com.karan.KaranAirline.enums.BookingStatus;

import java.util.List;

public interface BookingService {

    Response<?> createBooking(CreateBookingRequest createBookingRequest);
    Response<BookingDTO> getBookingById(Long id);
    Response<List<BookingDTO>> getAllBookings();
    Response<List<BookingDTO>> getMyBookings();
    Response<?> updateBookingStatus(Long id, BookingStatus status);
}
