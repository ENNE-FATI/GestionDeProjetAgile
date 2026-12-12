package ma.gestion.gestiondeprojetagile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.dto.requests.ProductBacklogRequest;
import ma.gestion.gestiondeprojetagile.dto.responces.ProductBacklogResponse;
import ma.gestion.gestiondeprojetagile.dto.responces.UserStoryResponse;
import ma.gestion.gestiondeprojetagile.enums.MoSCoW;
import ma.gestion.gestiondeprojetagile.service.ProductBacklogService;
import ma.gestion.gestiondeprojetagile.service.UserStoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/product-backlogs") @RequiredArgsConstructor
public class ProductBacklogController {

    private final ProductBacklogService service;
    private final UserStoryService storyService;

    @PostMapping
    public ResponseEntity<ProductBacklogResponse> create(@Valid @RequestBody ProductBacklogRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping
    public List<ProductBacklogResponse> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public ProductBacklogResponse findById(@PathVariable Long id) { return service.findById(id); }

    // /api/product-backlogs/1/user-stories?priorite=MUST_HAVE
    @GetMapping("/{id}/user-stories")
    public List<UserStoryResponse> userStories(@PathVariable Long id,
                                               @RequestParam(required = false) MoSCoW priorite) {
        return storyService.findByBacklog(id, priorite);
    }
}