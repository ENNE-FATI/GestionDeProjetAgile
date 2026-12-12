package ma.gestion.gestiondeprojetagile.service;

import ma.gestion.gestiondeprojetagile.dto.*;
import java.util.List;

public interface ProjetService {
    ProjetResponse create(ProjetRequest request);
    List<ProjetResponse> findAll();
}