package com.svplive.svp_live_backend.dto;

import com.svplive.svp_live_backend.entity.Role;
import lombok.Data;

@Data
public class CreateUserRequest {

    private String name;
    private String username;
    private String password;
    private Role role;
}
