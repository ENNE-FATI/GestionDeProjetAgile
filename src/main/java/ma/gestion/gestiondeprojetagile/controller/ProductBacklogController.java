package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.requests.ProductBacklogRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.ProductBacklogResponse;
import ma.gestion.gestiondeprojetagile.dto.responses.UserStoryResponse;
import ma.gestion.gestiondeprojetagile.enums.MoSCoW;
import ma.gestion.gestiondeprojetagile.service.ProductBacklogService;
import ma.gestion.gestiondeprojetagile.service.UserStoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-backlogs")
@RequiredArgsConstructor
public class ProductBacklogController {

    private final ProductBacklogService service;
    private final UserStoryService storyService;

    @PostMapping
    public ResponseEntity<ProductBacklogResponse> create(
            @Valid @RequestBody ProductBacklogRequest req) {

        ProductBacklogResponse response = service.create(req);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProductBacklogResponse>> findAll() {

        List<ProductBacklogResponse> response = service.findAll();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductBacklogResponse> findById(
            @PathVariable Long id) {

        ProductBacklogResponse response = service.findById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    // Exemple : /api/product-backlogs/1/user-stories?priorite=MUST_HAVE
    @GetMapping("/{id}/user-stories")
    public ResponseEntity<List<UserStoryResponse>> userStories(
            @PathVariable Long id,
            @RequestParam(required = false) MoSCoW priorite) {

        List<UserStoryResponse> response =
                storyService.findByBacklog(id, priorite);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}