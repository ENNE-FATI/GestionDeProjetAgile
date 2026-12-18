package ma.gestion.gestiondeprojetagile.service;

import ma.gestion.gestiondeprojetagile.dto.requests.ProjetRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.ProjetResponse;

import java.util.List;

public interface ProjetService {
    ProjetResponse create(ProjetRequest request);
    List<ProjetResponse> findAll();
}