package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.requests.ProjetRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.ProjetResponse;
import ma.gestion.gestiondeprojetagile.service.ProjetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projets")
@RequiredArgsConstructor
public class ProjetController {

    private final ProjetService service;

    @PostMapping
    public ResponseEntity<ProjetResponse> create(
            @Valid @RequestBody ProjetRequest req) {

        ProjetResponse response = service.create(req);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProjetResponse>> findAll() {

        List<ProjetResponse> response = service.findAll();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}