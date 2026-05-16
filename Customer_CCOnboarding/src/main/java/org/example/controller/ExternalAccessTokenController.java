package org.example.controller;

import org.example.dto.AccessTokenRequestDTO;
import org.example.dto.AccessTokenResponseDTO;
import org.example.service.AccessTokenService;
import org.springframework.web.bind.annotation.*;

// For OAuth Token request from OAuth token server
@RestController
@RequestMapping("/external/accessToken")
public class ExternalAccessTokenController {

    private final AccessTokenService accessTokenService;

    public ExternalAccessTokenController(AccessTokenService accessTokenService) {
        this.accessTokenService = accessTokenService;
    }

    @PostMapping
    public AccessTokenResponseDTO getAccessToken(@RequestBody AccessTokenRequestDTO request) {
        return accessTokenService.getAccessToken(request);
    }
}
