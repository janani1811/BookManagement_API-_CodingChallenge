package com.hexaware.codingchallenge.Controller;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.hexaware.codingchallenge.Response.ApiResponse;
import com.hexaware.codingchallenge.Security.JWTUtil;
import com.hexaware.codingchallenge.dto.LoginRequest;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JWTUtil jwtUtil;

    public AuthController(JWTUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ApiResponse<String> login(@RequestBody LoginRequest request) {

       
        if ("admin".equals(request.getUsername()) &&
            "admin".equals(request.getPassword())) {

            String token = jwtUtil.generateToken(request.getUsername());

            return new ApiResponse<>(
                    true,
                    "Login successful",
                    HttpStatus.OK.value(),
                    token
            );
        }

        return new ApiResponse<>(
                false,
                "Invalid username or password",
                HttpStatus.UNAUTHORIZED.value(),
                null
        );
    }
}