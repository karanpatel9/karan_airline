package com.karan.KaranAirline.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.karan.KaranAirline.enums.AuthMethod;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    private Long id;

    private String name;

    private String email;

    private String phoneNumber;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    private boolean emailVerified;

    private AuthMethod provider;

    private String providerId;

    private List<RoleDTO> roles;

    private boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updateAt;
}
