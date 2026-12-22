package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import ma.gestion.gestiondeprojetagile.dto.requests.LoginRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.RegisterRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.AuthResponse;
import ma.gestion.gestiondeprojetagile.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(
            @Valid @RequestBody RegisterRequest request) {

        authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}