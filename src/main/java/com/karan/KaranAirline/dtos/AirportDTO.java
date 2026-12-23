package com.karan.KaranAirline.dtos;

import com.karan.KaranAirline.enums.City;
import com.karan.KaranAirline.enums.Country;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AirportDTO {

    private Long id;

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "city is required")
    private City city;

    @NotBlank(message = "country is required")
    private Country country;

    @NotBlank(message = "iatacode is required")
    private String iataCode;
}
