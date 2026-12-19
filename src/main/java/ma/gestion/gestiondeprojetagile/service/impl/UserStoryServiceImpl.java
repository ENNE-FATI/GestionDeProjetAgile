package ma.gestion.gestiondeprojetagile.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.gestion.gestiondeprojetagile.dto.requests.UserStoryRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.UserStoryResponse;
import ma.gestion.gestiondeprojetagile.entity.*;
import ma.gestion.gestiondeprojetagile.enums.MoSCoW;
import ma.gestion.gestiondeprojetagile.enums.Statut;
import ma.gestion.gestiondeprojetagile.exception.BusinessRuleException;
import ma.gestion.gestiondeprojetagile.exception.ResourceNotFoundException;
import ma.gestion.gestiondeprojetagile.mapper.Mapper;
import ma.gestion.gestiondeprojetagile.repository.*;
import ma.gestion.gestiondeprojetagile.service.UserStoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @RequiredArgsConstructor @Slf4j
public class UserStoryServiceImpl implements UserStoryService {

    private final UserStoryRepository storyRepository;
    private final EpicRepository epicRepository;
    private final ProductBacklogRepository backlogRepository;
    private final TaskRepository taskRepository;
    private final Mapper mapper;

    // Règles métier : Epic par défaut si aucun Epic choisi ; statut TO_DO par défaut (Builder)
    @Override @Transactional
    public UserStoryResponse create(UserStoryRequest request) {
        ProductBacklog backlog = backlogRepository.findById(request.productBacklogId())
                .orElseThrow(() -> new ResourceNotFoundException("ProductBacklog", request.productBacklogId()));
        Epic epic = resolveEpic(backlog.getId(), request.epicId());
        UserStory saved = storyRepository.save(mapper.toEntity(request, epic));
        log.info("User Story créée : id={}, epic={}", saved.getId(), epic.getId());
        return mapper.toResponse(saved);
    }

    @Override @Transactional(readOnly = true)
    public UserStoryResponse findById(Long id) {
        return mapper.toResponse(findEntity(id));
    }

    @Override @Transactional(readOnly = true)
    public List<UserStoryResponse> findByBacklog(Long productBacklogId, MoSCoW priorite) {
        if (!backlogRepository.existsById(productBacklogId)) {
            throw new ResourceNotFoundException("ProductBacklog", productBacklogId);
        }
        List<UserStory> stories = (priorite == null)
                ? storyRepository.findByEpicProductBacklogId(productBacklogId)
                : storyRepository.findByEpicProductBacklogIdAndPriorite(productBacklogId, priorite);
        return stories.stream().map(mapper::toResponse).toList();
    }

    @Override @Transactional(readOnly = true)
    public List<UserStoryResponse> findByEpic(Long epicId) {
        if (!epicRepository.existsById(epicId)) {
            throw new ResourceNotFoundException("Epic", epicId);
        }
        return storyRepository.findByEpicId(epicId).stream().map(mapper::toResponse).toList();
    }

    @Override @Transactional
    public UserStoryResponse update(Long id, UserStoryRequest request) {
        UserStory story = findEntity(id);
        story.setTitre(request.titre());
        story.setDescription(request.description());
        story.setCriteresAcceptation(request.criteresAcceptation());
        story.setStoryPoints(request.storyPoints());
        story.setPriorite(request.priorite());
        if (request.epicId() != null) {
            story.setEpic(resolveEpic(story.getEpic().getProductBacklog().getId(), request.epicId()));
        }
        log.info("User Story modifiée : id={}", id);
        return mapper.toResponse(storyRepository.save(story));
    }

    @Override @Transactional
    public UserStoryResponse changePriorite(Long id, MoSCoW priorite) {
        UserStory story = findEntity(id);
        story.setPriorite(priorite);
        log.info("Priorité de la story {} → {}", id, priorite);
        return mapper.toResponse(storyRepository.save(story));
    }

    @Override @Transactional
    public UserStoryResponse changeStatut(Long id, Statut statut) {
        UserStory story = findEntity(id);
        if (!story.getStatut().peutPasserA(statut)) {
            throw new BusinessRuleException("Transition interdite : " + story.getStatut() + " → " + statut);
        }
        story.setStatut(statut);
        log.info("Statut de la story {} → {}", id, statut);
        return mapper.toResponse(storyRepository.save(story));
    }

    @Override @Transactional
    public UserStoryResponse linkToEpic(Long id, Long epicId) {
        UserStory story = findEntity(id);
        story.setEpic(resolveEpic(story.getEpic().getProductBacklog().getId(), epicId));
        log.info("Story {} rattachée à l'Epic {}", id, epicId);
        return mapper.toResponse(storyRepository.save(story));
    }

    @Override @Transactional
    public void delete(Long id) {
        UserStory story = findEntity(id);
        // Les tâches d'une story supprimée sont supprimées avec elle
        taskRepository.deleteAll(taskRepository.findByUserStoryId(id));
        storyRepository.delete(story);
        log.info("User Story supprimée : id={}", id);
    }

    private UserStory findEntity(Long id) {
        return storyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("UserStory", id));
    }

    // Epic choisi (qui doit appartenir au même backlog), sinon Epic par défaut
    private Epic resolveEpic(Long backlogId, Long epicId) {
        if (epicId == null) {
            return epicRepository.findByProductBacklogIdAndParDefautTrue(backlogId)
                    .orElseThrow(() -> new BusinessRuleException("Epic par défaut introuvable pour ce backlog"));
        }
        Epic epic = epicRepository.findById(epicId)
                .orElseThrow(() -> new ResourceNotFoundException("Epic", epicId));
        if (!epic.getProductBacklog().getId().equals(backlogId)) {
            throw new BusinessRuleException("Cet Epic n'appartient pas au même Product Backlog");
        }
        return epic;
    }
}