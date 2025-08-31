package com.store.Store.token;

import com.auth0.jwt.exceptions.JWTVerificationException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidateToken {
    private final TokenGenerator tokenGenerator;

    @Autowired
    public ValidateToken(TokenGenerator tokenGenerator) {
        this.tokenGenerator = tokenGenerator;
    }

    public String resolveToken(HttpServletRequest request) {
        // Check first Authorization header
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }

        // if no Token in Authorization Header, try to read out of Cookie
        if (request.getCookies() != null) {
            for (jakarta.servlet.http.Cookie cookie : request.getCookies()) {
                if ("JWT".equals(cookie.getName())) {
                    //System.out.println("Token from cookie: " + cookie.getValue()); // for debugging
                    return cookie.getValue();
                }
            }
        }

        return null;
    }

    public boolean validateToken(String token) {
        try {
            tokenGenerator.verifyToken(token);
            return true;
        } catch (JWTVerificationException e) {
            return false;
        }
    }
}
