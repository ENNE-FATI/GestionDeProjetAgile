package ma.gestion.gestiondeprojetagile.service;

import ma.gestion.gestiondeprojetagile.dto.requests.EpicRequest;
import ma.gestion.gestiondeprojetagile.dto.responces.EpicResponse;

import java.util.List;

public interface EpicService {
    EpicResponse create(EpicRequest request);
    List<EpicResponse> find(Long productBacklogId);
    EpicResponse update(Long id, EpicRequest request);
    void delete(Long id);
}