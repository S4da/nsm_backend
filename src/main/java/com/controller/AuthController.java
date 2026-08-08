package com.controller;

import com.dto.LoginRequest;
import com.model.Utilisateur;
import com.services.ConnexionService;
import com.services.JwtService;

import lombok.AllArgsConstructor;
import org.jboss.logging.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final ConnexionService connexionService;
    private JwtService jwtService;

    static final Logger LOGGER = Logger.getLogger(AuthController.class);

    public AuthController(ConnexionService connexionService, JwtService jwtService){
        this.connexionService = connexionService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        LOGGER.info("connexion");
        Utilisateur user = null;
        try {
            LOGGER.info("email= "+request.email());
            user = connexionService.login(request);
            LOGGER.info("oui " +user.getPassword());
        } catch (Exception e){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND).body("User not found");
        }
        String token = jwtService.generateToken(user);
        return ResponseEntity.ok(token);
    }
}
