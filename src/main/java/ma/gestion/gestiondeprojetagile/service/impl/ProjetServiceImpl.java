package ma.gestion.gestiondeprojetagile.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.gestion.gestiondeprojetagile.dto.requests.ProjetRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.ProjetResponse;
import ma.gestion.gestiondeprojetagile.entity.Projet;
import ma.gestion.gestiondeprojetagile.mapper.Mapper;
import ma.gestion.gestiondeprojetagile.repository.ProjetRepository;
import ma.gestion.gestiondeprojetagile.service.ProjetService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @RequiredArgsConstructor @Slf4j
public class ProjetServiceImpl implements ProjetService {

    private final ProjetRepository projetRepository;
    private final Mapper mapper;

    @Override @Transactional
    public ProjetResponse create(ProjetRequest request) {
        Projet saved = projetRepository.save(mapper.toEntity(request));
        log.info("Projet créé : id={}, nom={}", saved.getId(), saved.getNom());
        return mapper.toResponse(saved);
    }

    @Override @Transactional(readOnly = true)
    public List<ProjetResponse> findAll() {
        return projetRepository.findAll().stream().map(mapper::toResponse).toList();
    }
}