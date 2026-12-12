package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.requests.PrioriteRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.StatutRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.UserStoryRequest;
import ma.gestion.gestiondeprojetagile.dto.responces.UserStoryResponse;
import ma.gestion.gestiondeprojetagile.service.UserStoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/user-stories") @RequiredArgsConstructor
public class UserStoryController {

    private final UserStoryService service;

    @PostMapping
    public ResponseEntity<UserStoryResponse> create(@Valid @RequestBody UserStoryRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping("/{id}")
    public UserStoryResponse findById(@PathVariable Long id) { return service.findById(id); }

    @PutMapping("/{id}")
    public UserStoryResponse update(@PathVariable Long id, @Valid @RequestBody UserStoryRequest req) {
        return service.update(id, req);
    }

    @PatchMapping("/{id}/priorite")
    public UserStoryResponse changePriorite(@PathVariable Long id, @Valid @RequestBody PrioriteRequest req) {
        return service.changePriorite(id, req.priorite());
    }

    @PatchMapping("/{id}/statut")
    public UserStoryResponse changeStatut(@PathVariable Long id, @Valid @RequestBody StatutRequest req) {
        return service.changeStatut(id, req.statut());
    }

    @PatchMapping("/{id}/epic/{epicId}")
    public UserStoryResponse linkToEpic(@PathVariable Long id, @PathVariable Long epicId) {
        return service.linkToEpic(id, epicId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}