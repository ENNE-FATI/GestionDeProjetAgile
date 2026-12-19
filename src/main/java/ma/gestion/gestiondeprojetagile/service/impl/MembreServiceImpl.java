package ma.gestion.gestiondeprojetagile.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.gestion.gestiondeprojetagile.dto.requests.MembreRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.MembreResponse;
import ma.gestion.gestiondeprojetagile.entity.Role;
import ma.gestion.gestiondeprojetagile.entity.User;
import ma.gestion.gestiondeprojetagile.enums.TypeRole;
import ma.gestion.gestiondeprojetagile.exception.BusinessRuleException;
import ma.gestion.gestiondeprojetagile.exception.ResourceNotFoundException;
import ma.gestion.gestiondeprojetagile.factory.RoleFactory;
import ma.gestion.gestiondeprojetagile.repository.ProjetRepository;
import ma.gestion.gestiondeprojetagile.repository.RoleRepository;
import ma.gestion.gestiondeprojetagile.repository.UserRepository;
import ma.gestion.gestiondeprojetagile.service.MembreService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor @Slf4j
public class MembreServiceImpl implements MembreService {

    private final RoleRepository roleRepository;
    private final ProjetRepository projetRepository;
    private final UserRepository userRepository;
    private final RoleFactory roleFactory;

    // Règles métier : un seul rôle par utilisateur et par projet ; un seul Product Owner par projet
    @Override @Transactional
    public MembreResponse affecter(Long projetId, MembreRequest request) {
        var projet = projetRepository.findById(projetId)
                .orElseThrow(() -> new ResourceNotFoundException("Projet", projetId));
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User", request.userId()));
        if (roleRepository.existsByUserIdAndProjetId(user.getId(), projetId)) {
            throw new BusinessRuleException("Cet utilisateur est déjà membre de ce projet");
        }
        verifierProductOwnerUnique(projetId, request.role());
        Role saved = roleRepository.save(roleFactory.creer(user, projet, request.role()));
        log.info("Utilisateur {} affecté au projet {} avec le rôle {}", user.getId(), projetId, request.role());
        return toResponse(saved);
    }

    @Override @Transactional(readOnly = true)
    public List<MembreResponse> findByProjet(Long projetId) {
        if (!projetRepository.existsById(projetId)) {
            throw new ResourceNotFoundException("Projet", projetId);
        }
        return roleRepository.findByProjetId(projetId).stream().map(this::toResponse).toList();
    }

    @Override @Transactional
    public MembreResponse changerRole(Long projetId, Long userId, TypeRole nouveauRole) {
        Role role = findMembre(projetId, userId);
        if (role.getType() != nouveauRole) {
            verifierProductOwnerUnique(projetId, nouveauRole);
            role.setType(nouveauRole);
        }
        log.info("Rôle de l'utilisateur {} dans le projet {} → {}", userId, projetId, nouveauRole);
        return toResponse(roleRepository.save(role));
    }

    @Override @Transactional
    public void retirer(Long projetId, Long userId) {
        roleRepository.delete(findMembre(projetId, userId));
        log.info("Utilisateur {} retiré du projet {}", userId, projetId);
    }

    private Role findMembre(Long projetId, Long userId) {
        return roleRepository.findByUserIdAndProjetId(userId, projetId)
                .orElseThrow(() -> new ResourceNotFoundException("Membre (utilisateur " + userId + " / projet)", projetId));
    }

    private void verifierProductOwnerUnique(Long projetId, TypeRole role) {
        if (role == TypeRole.PRODUCT_OWNER && roleRepository.countByProjetIdAndType(projetId, TypeRole.PRODUCT_OWNER) > 0) {
            throw new BusinessRuleException("Ce projet possède déjà un Product Owner");
        }
    }

    private MembreResponse toResponse(Role r) {
        User u = r.getUser();
        return new MembreResponse(u.getId(), u.getUsername(), u.getNom(), u.getPrenom(), r.getType());
    }
}