package ma.gestion.gestiondeprojetagile.service;

import ma.gestion.gestiondeprojetagile.dto.requests.UserStoryRequest;
import ma.gestion.gestiondeprojetagile.dto.responces.UserStoryResponse;
import ma.gestion.gestiondeprojetagile.enums.MoSCoW;
import ma.gestion.gestiondeprojetagile.enums.Statut;
import java.util.List;

public interface UserStoryService {
    UserStoryResponse create(UserStoryRequest request);
    UserStoryResponse findById(Long id);
    List<UserStoryResponse> findByBacklog(Long productBacklogId, MoSCoW priorite);
    List<UserStoryResponse> findByEpic(Long epicId);
    UserStoryResponse update(Long id, UserStoryRequest request);
    UserStoryResponse changePriorite(Long id, MoSCoW priorite);
    UserStoryResponse changeStatut(Long id, Statut statut);
    UserStoryResponse linkToEpic(Long id, Long epicId);
    void delete(Long id);
}