package ma.gestion.gestiondeprojetagile.service;

import ma.gestion.gestiondeprojetagile.dto.requests.TaskRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.TaskResponse;
import ma.gestion.gestiondeprojetagile.enums.Statut;

import java.util.List;

public interface TaskService {
    TaskResponse create(TaskRequest request);
    TaskResponse findById(Long id);
    List<TaskResponse> findByUserStory(Long userStoryId);
    TaskResponse changeStatut(Long id, Statut statut);
    TaskResponse assigner(Long id, Long userId);
    void delete(Long id);
}