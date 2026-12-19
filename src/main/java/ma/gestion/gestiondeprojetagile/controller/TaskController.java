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

@RestController @RequestMapping("/api") @RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping("/tasks")
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping("/tasks/{id}")
    public TaskResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/user-stories/{userStoryId}/tasks")
    public List<TaskResponse> findByUserStory(@PathVariable Long userStoryId) {
        return service.findByUserStory(userStoryId);
    }

    @PatchMapping("/tasks/{id}/statut")
    public TaskResponse changeStatut(@PathVariable Long id, @Valid @RequestBody StatutRequest req) {
        return service.changeStatut(id, req.statut());
    }

    @PatchMapping("/tasks/{id}/assignation")
    public TaskResponse assigner(@PathVariable Long id, @Valid @RequestBody AssignationRequest req) {
        return service.assigner(id, req.userId());
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}