package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.requests.PrioriteRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.StatutRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.UserStoryRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.UserStoryResponse;
import ma.gestion.gestiondeprojetagile.service.UserStoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user-stories")
@RequiredArgsConstructor
public class UserStoryController {

    private final UserStoryService service;

    @PostMapping
    public ResponseEntity<UserStoryResponse> create(
            @Valid @RequestBody UserStoryRequest req) {

        UserStoryResponse response = service.create(req);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserStoryResponse> findById(
            @PathVariable Long id) {

        UserStoryResponse response = service.findById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserStoryResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UserStoryRequest req) {

        UserStoryResponse response = service.update(id, req);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @PatchMapping("/{id}/priorite")
    public ResponseEntity<UserStoryResponse> changePriorite(
            @PathVariable Long id,
            @Valid @RequestBody PrioriteRequest req) {

        UserStoryResponse response =
                service.changePriorite(id, req.priorite());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<UserStoryResponse> changeStatut(
            @PathVariable Long id,
            @Valid @RequestBody StatutRequest req) {

        UserStoryResponse response =
                service.changeStatut(id, req.statut());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @PatchMapping("/{id}/epic/{epicId}")
    public ResponseEntity<UserStoryResponse> linkToEpic(
            @PathVariable Long id,
            @PathVariable Long epicId) {

        UserStoryResponse response = service.linkToEpic(id, epicId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}