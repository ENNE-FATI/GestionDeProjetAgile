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

@RestController @RequestMapping("/api/projets/{projetId}/membres") @RequiredArgsConstructor
public class MembreController {

    private final MembreService service;

    @PostMapping
    public ResponseEntity<MembreResponse> affecter(@PathVariable Long projetId,
                                                   @Valid @RequestBody MembreRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.affecter(projetId, req));
    }

    @GetMapping
    public List<MembreResponse> findByProjet(@PathVariable Long projetId) {
        return service.findByProjet(projetId);
    }

    @PutMapping("/{userId}/role")
    public MembreResponse changerRole(@PathVariable Long projetId, @PathVariable Long userId,
                                      @Valid @RequestBody RoleRequest req) {
        return service.changerRole(projetId, userId, req.role());
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> retirer(@PathVariable Long projetId, @PathVariable Long userId) {
        service.retirer(projetId, userId);
        return ResponseEntity.noContent().build();
    }
}