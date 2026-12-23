package com.karan.KaranAirline.services;

import com.karan.KaranAirline.dtos.Response;
import com.karan.KaranAirline.dtos.RoleDTO;

import java.util.List;

public interface RoleService {
    Response<?> createRole(RoleDTO roleDTO);
    Response<?> updateRole(RoleDTO roleDTO);
    Response<List<RoleDTO>> getAllRoles();
}
