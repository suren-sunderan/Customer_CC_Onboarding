package org.example.service;

import org.example.dto.AccessTokenRequestDTO;
import org.example.dto.AccessTokenResponseDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AccessTokenService {

    private final RestTemplate restTemplate;

    public AccessTokenService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public AccessTokenResponseDTO getAccessToken(AccessTokenRequestDTO request) {
        String apiUrl = "http://localhost:8080/sim-RestfulWS/api/accessToken";
        return restTemplate.postForObject(apiUrl, request, AccessTokenResponseDTO.class);

    }
}
