package com.karan.KaranAirline.services;

import com.karan.KaranAirline.dtos.Response;
import com.karan.KaranAirline.dtos.UserDTO;
import com.karan.KaranAirline.entities.User;

import java.util.List;

public interface UserService {

    User currentUser();

    Response<?> updateMyAccount(UserDTO userDTO);

    Response<List<UserDTO>> getAllPilots();

    Response<UserDTO> getAccountDetails();
}
