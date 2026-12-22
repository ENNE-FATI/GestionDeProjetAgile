package ma.gestion.gestiondeprojetagile.controller;

import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.responses.UserResponse;
import ma.gestion.gestiondeprojetagile.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Nécessaire pour connaître les userId à affecter (register ne renvoie pas d'id).
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<UserResponse>> findAll() {

        List<UserResponse> response = userRepository.findAll()
                .stream()
                .map(u -> new UserResponse(
                        u.getId(),
                        u.getUsername(),
                        u.getNom(),
                        u.getPrenom(),
                        u.getEmail()
                ))
                .toList();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}