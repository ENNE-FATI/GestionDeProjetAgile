package ma.gestion.gestiondeprojetagile.service;

import ma.gestion.gestiondeprojetagile.dto.requests.MembreRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.MembreResponse;
import ma.gestion.gestiondeprojetagile.enums.TypeRole;

import java.util.List;

public interface MembreService {
    MembreResponse affecter(Long projetId, MembreRequest request);
    List<MembreResponse> findByProjet(Long projetId);
    MembreResponse changerRole(Long projetId, Long userId, TypeRole role);
    void retirer(Long projetId, Long userId);
}