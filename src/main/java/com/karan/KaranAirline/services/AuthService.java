package com.karan.KaranAirline.services;

import com.karan.KaranAirline.dtos.LoginRequest;
import com.karan.KaranAirline.dtos.LoginResponse;
import com.karan.KaranAirline.dtos.RegistrationRequest;
import com.karan.KaranAirline.dtos.Response;

public interface AuthService {

    Response<?> register(RegistrationRequest registrationRequest);
    Response<LoginResponse> login(LoginRequest loginRequest);
}
