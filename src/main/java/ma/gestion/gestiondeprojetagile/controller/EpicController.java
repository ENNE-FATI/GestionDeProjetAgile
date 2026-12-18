package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.requests.EpicRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.EpicResponse;
import ma.gestion.gestiondeprojetagile.dto.responses.UserStoryResponse;
import ma.gestion.gestiondeprojetagile.service.EpicService;
import ma.gestion.gestiondeprojetagile.service.UserStoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/epics") @RequiredArgsConstructor
public class EpicController {

    private final EpicService epicService;
    private final UserStoryService storyService;

    @PostMapping
    public ResponseEntity<EpicResponse> create(@Valid @RequestBody EpicRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(epicService.create(req));
    }

    @GetMapping
    public List<EpicResponse> find(@RequestParam Long productBacklogId) {
        return epicService.find(productBacklogId);
    }

    @PutMapping("/{id}")
    public EpicResponse update(@PathVariable Long id, @Valid @RequestBody EpicRequest req) {
        return epicService.update(id, req);
    }

    @GetMapping("/{id}/user-stories")
    public List<UserStoryResponse> userStories(@PathVariable Long id) {
        return storyService.findByEpic(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        epicService.delete(id);
        return ResponseEntity.noContent().build();
    }
}