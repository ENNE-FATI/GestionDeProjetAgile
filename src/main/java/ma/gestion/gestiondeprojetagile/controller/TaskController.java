package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.requests.AssignationRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.StatutRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.TaskRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.TaskResponse;
import ma.gestion.gestiondeprojetagile.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping("/tasks")
    public ResponseEntity<TaskResponse> create(
            @Valid @RequestBody TaskRequest req) {

        TaskResponse response = service.create(req);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/tasks/{id}")
    public ResponseEntity<TaskResponse> findById(
            @PathVariable Long id) {

        TaskResponse response = service.findById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @GetMapping("/user-stories/{userStoryId}/tasks")
    public ResponseEntity<List<TaskResponse>> findByUserStory(
            @PathVariable Long userStoryId) {

        List<TaskResponse> response =
                service.findByUserStory(userStoryId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @PatchMapping("/tasks/{id}/statut")
    public ResponseEntity<TaskResponse> changeStatut(
            @PathVariable Long id,
            @Valid @RequestBody StatutRequest req) {

        TaskResponse response = service.changeStatut(id, req.statut());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @PatchMapping("/tasks/{id}/assignation")
    public ResponseEntity<TaskResponse> assigner(
            @PathVariable Long id,
            @Valid @RequestBody AssignationRequest req) {

        TaskResponse response = service.assigner(id, req.userId());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}