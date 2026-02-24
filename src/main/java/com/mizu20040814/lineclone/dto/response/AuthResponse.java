package com.mizu20040814.lineclone.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String accessToken;
    private String tokenType;

    public static AuthResponse of(String token) {
        return new AuthResponse(token, "Bearer");
    }
}