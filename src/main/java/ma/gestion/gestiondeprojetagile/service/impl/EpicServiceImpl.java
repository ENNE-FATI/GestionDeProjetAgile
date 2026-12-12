package ma.gestion.gestiondeprojetagile.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.gestion.gestiondeprojetagile.dto.requests.EpicRequest;
import ma.gestion.gestiondeprojetagile.dto.responces.EpicResponse;
import ma.gestion.gestiondeprojetagile.entity.*;
import ma.gestion.gestiondeprojetagile.exception.BusinessRuleException;
import ma.gestion.gestiondeprojetagile.exception.ResourceNotFoundException;
import ma.gestion.gestiondeprojetagile.mapper.Mapper;
import ma.gestion.gestiondeprojetagile.repository.*;
import ma.gestion.gestiondeprojetagile.service.EpicService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @RequiredArgsConstructor @Slf4j
public class EpicServiceImpl implements EpicService {

    private final EpicRepository epicRepository;
    private final ProductBacklogRepository backlogRepository;
    private final UserStoryRepository storyRepository;
    private final Mapper mapper;

    @Override @Transactional
    public EpicResponse create(EpicRequest request) {
        ProductBacklog backlog = backlogRepository.findById(request.productBacklogId())
                .orElseThrow(() -> new ResourceNotFoundException("ProductBacklog", request.productBacklogId()));
        Epic saved = epicRepository.save(mapper.toEntity(request, backlog));
        log.info("Epic créé : id={}, titre={}", saved.getId(), saved.getTitre());
        return mapper.toResponse(saved);
    }

    @Override @Transactional(readOnly = true)
    public List<EpicResponse> find(Long productBacklogId) {
        return epicRepository.findByProductBacklogId(productBacklogId).stream().map(mapper::toResponse).toList();
    }

    @Override @Transactional
    public EpicResponse update(Long id, EpicRequest request) {
        Epic epic = findEntity(id);
        epic.setTitre(request.titre());
        epic.setDescription(request.description());
        log.info("Epic modifié : id={}", id);
        return mapper.toResponse(epicRepository.save(epic));
    }

    // Règles métier : l'Epic par défaut ne se supprime pas ;
    // les User Stories d'un Epic supprimé passent dans l'Epic par défaut.
    @Override @Transactional
    public void delete(Long id) {
        Epic epic = findEntity(id);
        if (epic.isParDefaut()) {
            throw new BusinessRuleException("L'Epic par défaut ne peut pas être supprimé");
        }
        Epic epicParDefaut = epicRepository
                .findByProductBacklogIdAndParDefautTrue(epic.getProductBacklog().getId())
                .orElseThrow(() -> new BusinessRuleException("Epic par défaut introuvable pour ce backlog"));

        List<UserStory> stories = storyRepository.findByEpicId(id);
        stories.forEach(s -> s.setEpic(epicParDefaut));
        storyRepository.saveAll(stories);
        epicRepository.delete(epic);
        log.info("Epic supprimé : id={}, {} story(ies) déplacée(s) vers l'Epic par défaut", id, stories.size());
    }

    private Epic findEntity(Long id) {
        return epicRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Epic", id));
    }
}