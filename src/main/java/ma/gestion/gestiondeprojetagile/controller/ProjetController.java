package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.requests.ProjetRequest;
import ma.gestion.gestiondeprojetagile.dto.responces.ProjetResponse;
import ma.gestion.gestiondeprojetagile.service.ProjetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/projets") @RequiredArgsConstructor
public class ProjetController {

    private final ProjetService service;

    @PostMapping
    public ResponseEntity<ProjetResponse> create(@Valid @RequestBody ProjetRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping
    public List<ProjetResponse> findAll() { return service.findAll(); }
}