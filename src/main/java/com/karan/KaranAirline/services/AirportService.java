package com.karan.KaranAirline.services;

import com.karan.KaranAirline.dtos.AirportDTO;
import com.karan.KaranAirline.dtos.Response;

import java.util.List;

public interface AirportService {

    Response<?> createAirport(AirportDTO airportDTO);

    Response<?> updateAirport(AirportDTO airportDTO);

    Response<List<AirportDTO>> getAllAirports();

    Response<AirportDTO> getAirportById(Long id);

}
