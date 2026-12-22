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

@RestController
@RequestMapping("/api/epics")
@RequiredArgsConstructor
public class EpicController {

    private final EpicService epicService;
    private final UserStoryService storyService;

    @PostMapping
    public ResponseEntity<EpicResponse> create(
            @Valid @RequestBody EpicRequest req) {

        EpicResponse response = epicService.create(req);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<EpicResponse>> find(
            @RequestParam Long productBacklogId) {

        List<EpicResponse> response = epicService.find(productBacklogId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EpicResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody EpicRequest req) {

        EpicResponse response = epicService.update(id, req);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @GetMapping("/{id}/user-stories")
    public ResponseEntity<List<UserStoryResponse>> userStories(
            @PathVariable Long id) {

        List<UserStoryResponse> response = storyService.findByEpic(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        epicService.delete(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}