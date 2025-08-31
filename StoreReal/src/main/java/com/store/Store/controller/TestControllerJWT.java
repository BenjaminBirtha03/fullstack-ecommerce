package com.store.Store.controller;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.store.Store.token.JwtAuthorizationFilter;
import com.store.Store.token.TokenGenerator;
import com.store.Store.token.ValidateToken;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/test")
public class TestControllerJWT {

    @Autowired
    private TokenGenerator tokenGenerator;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ValidateToken validateToken;

    @GetMapping("/verify-token")
    public ResponseEntity<String> verifyToken(@RequestParam Optional<String> token) {
        // Extract Token out of Header or request-parameter
        String extractedToken = token.orElseGet(() -> validateToken.resolveToken(request));

        // Check token
        if (extractedToken != null && validateToken.validateToken(extractedToken)) {
            DecodedJWT decodedJWT = tokenGenerator.verifyToken(extractedToken);
            return ResponseEntity.ok("Token valid. User: " + decodedJWT.getClaim("username").asString());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token.");
        }
    }

}
