package com.store.Store.controller;

import com.store.Store.account.accounts;
import com.store.Store.repository.AccountsRepository;
import com.store.Store.token.TokenGenerator;
import com.store.Store.token.ValidateToken;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private TokenGenerator tokenGenerator;

    @Autowired
    private AccountsRepository accountsRepository;

    @Autowired
    private ValidateToken validateToken;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    public AuthController(BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }


    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Map<String, String> payload, HttpServletRequest request) {
        String name = payload.get("name");
        String password = payload.get("password");

        // Check for an existing valid JWT
        String tokenAlreadyLogged = validateToken.resolveToken(request);
        if (tokenAlreadyLogged != null && validateToken.validateToken(tokenAlreadyLogged)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Benutzer schon angemeldet");
        }

        // Check, if user already exists
        if (accountsRepository.findByName(name).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Benutzername bereits vergeben");
        }

        // Password hashing
        String hashedPassword = bCryptPasswordEncoder.encode(password);

        // Create new user
        accounts newAccount = new accounts();
        newAccount.setName(name);
        newAccount.setPassword(hashedPassword);

        // Save
        accountsRepository.save(newAccount);

        return ResponseEntity.status(HttpStatus.CREATED).body("Registrierung erfolgreich");
    }


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> payload, HttpServletResponse response, HttpServletRequest request) {
        String name = payload.get("name");
        String password = payload.get("password");

        // Check for an existing valid JWT
        String tokenAlreadyLogged = validateToken.resolveToken(request);
        if (tokenAlreadyLogged != null && validateToken.validateToken(tokenAlreadyLogged)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Benutzer schon angemeldet");
        }

        Optional<accounts> accountOptional = accountsRepository.findByName(name);
        if (accountOptional.isEmpty() || !bCryptPasswordEncoder.matches(password, accountOptional.get().getPassword())) {
            return ResponseEntity.status(401).body("Falscher Benutzername oder Passwort");
        }

        accounts account = accountOptional.get();
        String token = tokenGenerator.generateToken(account.getName(), account.getId());
        response.addCookie(createCookie("JWT", token));

        return ResponseEntity.ok("Erfolgreich angemeldet");
    }


    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletResponse response) {
        Cookie cookie = new Cookie("JWT", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(true); // Only if using HTTPS
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);

        return ResponseEntity.ok("Erfolgreich abgemeldet");
    }


    private Cookie createCookie(String name, String value) {
        Cookie cookie = new Cookie(name, value);
        cookie.setHttpOnly(true);
        cookie.setSecure(true); // only if using HTTPS
        cookie.setPath("/");
        cookie.setMaxAge(3600); //logged in time in sec (60 min)
        cookie.setAttribute("SameSite", "None"); // Explicitly set SameSite attribute crossite allowed
        return cookie;
    }
}
