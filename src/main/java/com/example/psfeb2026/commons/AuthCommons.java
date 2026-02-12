package com.example.psfeb2026.commons;

import com.example.psfeb2026.dtos.UserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AuthCommons {
    private static RestTemplate restTemplate;

    public AuthCommons(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public static boolean validateToken(String tokenValue) {
        System.out.println("Validating token");
        try{
            UserDTO userDTO = restTemplate.getForObject("http://localhost:8080/users/validate/" + tokenValue,
                    UserDTO.class);
            if(userDTO == null) {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }
}
