package com.mizu20040814.lineclone.dto.request;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}