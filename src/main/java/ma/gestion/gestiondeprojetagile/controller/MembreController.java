package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.requests.MembreRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.RoleRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.MembreResponse;
import ma.gestion.gestiondeprojetagile.service.MembreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projets/{projetId}/membres")
@RequiredArgsConstructor
public class MembreController {

    private final MembreService service;

    @PostMapping
    public ResponseEntity<MembreResponse> affecter(
            @PathVariable Long projetId,
            @Valid @RequestBody MembreRequest req) {

        MembreResponse response = service.affecter(projetId, req);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<MembreResponse>> findByProjet(
            @PathVariable Long projetId) {

        List<MembreResponse> response = service.findByProjet(projetId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @PutMapping("/{userId}/role")
    public ResponseEntity<MembreResponse> changerRole(
            @PathVariable Long projetId,
            @PathVariable Long userId,
            @Valid @RequestBody RoleRequest req) {

        MembreResponse response =
                service.changerRole(projetId, userId, req.role());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> retirer(
            @PathVariable Long projetId,
            @PathVariable Long userId) {

        service.retirer(projetId, userId);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}