package ma.gestion.gestiondeprojetagile.dto.requests;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record SelectionStoriesRequest(
        @NotEmpty(message = "Au moins une User Story est requise") List<Long> userStoryIds) {}