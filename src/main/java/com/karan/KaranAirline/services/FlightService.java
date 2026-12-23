package com.karan.KaranAirline.services;

import com.karan.KaranAirline.dtos.CreateFlightRequest;
import com.karan.KaranAirline.dtos.FlightDTO;
import com.karan.KaranAirline.dtos.Response;
import com.karan.KaranAirline.enums.City;
import com.karan.KaranAirline.enums.Country;
import com.karan.KaranAirline.enums.FlightStatus;

import java.time.LocalDate;
import java.util.List;

public interface FlightService {

    Response<?> createFlight(CreateFlightRequest createFlightRequest);
    Response<FlightDTO> getFlightById(Long id);
    Response<List<FlightDTO>> getAllFlights();
    Response<?> updateFlight(CreateFlightRequest createFlightRequest);
    Response<List<FlightDTO>> searchFlight(String departurePortIata, String arrivalPortIata, FlightStatus status, LocalDate departureDate);
    Response<List<City>> getAllCities();
    Response<List<Country>> getAllCountries();

}
