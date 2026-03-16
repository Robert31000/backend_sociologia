package com.example.DTO;

import java.util.List;

public record AuthResponse(
        String token,
        String registro,
        String email,
        List<String> roles
        ) {

}
