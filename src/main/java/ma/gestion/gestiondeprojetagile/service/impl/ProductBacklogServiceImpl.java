package ma.gestion.gestiondeprojetagile.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.gestion.gestiondeprojetagile.dto.requests.ProductBacklogRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.ProductBacklogResponse;
import ma.gestion.gestiondeprojetagile.entity.ProductBacklog;
import ma.gestion.gestiondeprojetagile.entity.Projet;
import ma.gestion.gestiondeprojetagile.exception.BusinessRuleException;
import ma.gestion.gestiondeprojetagile.exception.ResourceNotFoundException;
import ma.gestion.gestiondeprojetagile.factory.EpicFactory;
import ma.gestion.gestiondeprojetagile.mapper.Mapper;
import ma.gestion.gestiondeprojetagile.repository.*;
import ma.gestion.gestiondeprojetagile.service.ProductBacklogService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @RequiredArgsConstructor @Slf4j
public class ProductBacklogServiceImpl implements ProductBacklogService {

    private final ProductBacklogRepository backlogRepository;
    private final EpicRepository epicRepository;
    private final ProjetRepository projetRepository;
    private final EpicFactory epicFactory;
    private final Mapper mapper;

    // Règles métier : un seul backlog par projet ; tout backlog naît avec son Epic par défaut
    @Override @Transactional
    public ProductBacklogResponse create(ProductBacklogRequest request) {
        Projet projet = projetRepository.findById(request.projetId())
                .orElseThrow(() -> new ResourceNotFoundException("Projet", request.projetId()));

        if (backlogRepository.findByProjetId(projet.getId()).isPresent()) {
            throw new BusinessRuleException("Ce projet possède déjà un Product Backlog");
        }

        ProductBacklog backlog = backlogRepository.save(mapper.toEntity(request, projet));
        epicRepository.save(epicFactory.creerParDefaut(backlog));
        log.info("Product Backlog créé : id={} (projet {}), Epic par défaut ajouté", backlog.getId(), projet.getId());
        return mapper.toResponse(backlog);
    }

    @Override @Transactional(readOnly = true)
    public List<ProductBacklogResponse> findAll() {
        return backlogRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override @Transactional(readOnly = true)
    public ProductBacklogResponse findById(Long id) {
        return backlogRepository.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("ProductBacklog", id));
    }
}