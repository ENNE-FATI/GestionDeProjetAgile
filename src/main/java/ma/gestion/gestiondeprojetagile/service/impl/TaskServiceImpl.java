package ma.gestion.gestiondeprojetagile.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.gestion.gestiondeprojetagile.dto.requests.TaskRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.TaskResponse;
import ma.gestion.gestiondeprojetagile.entity.Task;
import ma.gestion.gestiondeprojetagile.entity.User;
import ma.gestion.gestiondeprojetagile.entity.UserStory;
import ma.gestion.gestiondeprojetagile.enums.Statut;
import ma.gestion.gestiondeprojetagile.exception.BusinessRuleException;
import ma.gestion.gestiondeprojetagile.exception.ResourceNotFoundException;
import ma.gestion.gestiondeprojetagile.repository.TaskRepository;
import ma.gestion.gestiondeprojetagile.repository.UserRepository;
import ma.gestion.gestiondeprojetagile.repository.UserStoryRepository;
import ma.gestion.gestiondeprojetagile.service.TaskService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor @Slf4j
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserStoryRepository storyRepository;
    private final UserRepository userRepository;

    // Règle métier : une tâche naît toujours en TO_DO, rattachée à une User Story, non assignée
    @Override @Transactional
    public TaskResponse create(TaskRequest request) {
        UserStory story = storyRepository.findById(request.userStoryId())
                .orElseThrow(() -> new ResourceNotFoundException("UserStory", request.userStoryId()));
        Task saved = taskRepository.save(Task.builder()
                .titre(request.titre())
                .description(request.description())
                .userStory(story)
                .build());
        log.info("Tâche créée : id={}, story={}", saved.getId(), story.getId());
        return toResponse(saved);
    }

    @Override @Transactional(readOnly = true)
    public TaskResponse findById(Long id) {
        return toResponse(findEntity(id));
    }

    @Override @Transactional(readOnly = true)
    public List<TaskResponse> findByUserStory(Long userStoryId) {
        if (!storyRepository.existsById(userStoryId)) {
            throw new ResourceNotFoundException("UserStory", userStoryId);
        }
        return taskRepository.findByUserStoryId(userStoryId).stream().map(this::toResponse).toList();
    }

    // Mêmes transitions que pour les User Stories (Statut.peutPasserA)
    @Override @Transactional
    public TaskResponse changeStatut(Long id, Statut statut) {
        Task task = findEntity(id);
        if (!task.getStatut().peutPasserA(statut)) {
            throw new BusinessRuleException("Transition interdite : " + task.getStatut() + " → " + statut);
        }
        task.setStatut(statut);
        log.info("Statut de la tâche {} → {}", id, statut);
        return toResponse(taskRepository.save(task));
    }

    // Assignation (ou réassignation) à un utilisateur existant
    @Override @Transactional
    public TaskResponse assigner(Long id, Long userId) {
        Task task = findEntity(id);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));
        task.setAssigneA(user);
        log.info("Tâche {} assignée à l'utilisateur {}", id, userId);
        return toResponse(taskRepository.save(task));
    }

    @Override @Transactional
    public void delete(Long id) {
        taskRepository.delete(findEntity(id));
        log.info("Tâche supprimée : id={}", id);
    }

    private Task findEntity(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task", id));
    }

    private TaskResponse toResponse(Task t) {
        return new TaskResponse(t.getId(), t.getTitre(), t.getDescription(), t.getStatut(),
                t.getUserStory().getId(), t.getAssigneA() == null ? null : t.getAssigneA().getId());
    }
}