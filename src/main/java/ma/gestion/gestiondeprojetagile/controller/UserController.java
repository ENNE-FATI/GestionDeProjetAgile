package ma.gestion.gestiondeprojetagile.controller;

import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.responses.UserResponse;
import ma.gestion.gestiondeprojetagile.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Nécessaire pour connaître les userId à affecter (register ne renvoie pas d'id).
@RestController @RequestMapping("/api/users") @RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @GetMapping
    public List<UserResponse> findAll() {
        return userRepository.findAll().stream()
                .map(u -> new UserResponse(u.getId(), u.getUsername(), u.getNom(), u.getPrenom(), u.getEmail()))
                .toList();
    }
}