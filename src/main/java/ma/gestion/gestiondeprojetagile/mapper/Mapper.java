package ma.gestion.gestiondeprojetagile.mapper;

import ma.gestion.gestiondeprojetagile.dto.requests.EpicRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.ProductBacklogRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.ProjetRequest;
import ma.gestion.gestiondeprojetagile.dto.requests.UserStoryRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.EpicResponse;
import ma.gestion.gestiondeprojetagile.dto.responses.ProductBacklogResponse;
import ma.gestion.gestiondeprojetagile.dto.responses.ProjetResponse;
import ma.gestion.gestiondeprojetagile.dto.responses.UserStoryResponse;
import ma.gestion.gestiondeprojetagile.entity.*;
import org.springframework.stereotype.Component;

// Le mapper convertit seulement : aucune règle métier, aucun accès base.
@Component
public class Mapper {

    public Projet toEntity(ProjetRequest r) {
        return Projet.builder().nom(r.nom()).description(r.description()).dateDebut(r.dateDebut()).build();
    }
    public ProjetResponse toResponse(Projet p) {
        return new ProjetResponse(p.getId(), p.getNom(), p.getDescription(), p.getDateDebut());
    }

    public ProductBacklog toEntity(ProductBacklogRequest r, Projet projet) {
        return ProductBacklog.builder().nom(r.nom()).projet(projet).build();
    }
    public ProductBacklogResponse toResponse(ProductBacklog b) {
        return new ProductBacklogResponse(b.getId(), b.getNom(), b.getProjet().getId());
    }

    public Epic toEntity(EpicRequest r, ProductBacklog backlog) {
        return Epic.builder().titre(r.titre()).description(r.description())
                .parDefaut(false).productBacklog(backlog).build();
    }
    public EpicResponse toResponse(Epic e) {
        return new EpicResponse(e.getId(), e.getTitre(), e.getDescription(),
                e.isParDefaut(), e.getProductBacklog().getId());
    }

    public UserStory toEntity(UserStoryRequest r, Epic epic) {
        UserStory.UserStoryBuilder b = UserStory.builder()
                .titre(r.titre()).description(r.description())
                .criteresAcceptation(r.criteresAcceptation())
                .storyPoints(r.storyPoints()).priorite(r.priorite()).epic(epic);
        // Si le statut n'est pas fourni, on garde le défaut du Builder (TO_DO)
        if (r.statut() != null) b.statut(r.statut());
        return b.build();
    }
    public UserStoryResponse toResponse(UserStory s) {
        return new UserStoryResponse(s.getId(), s.getTitre(), s.getDescription(),
                s.getCriteresAcceptation(), s.getStoryPoints(), s.getPriorite(), s.getStatut(),
                s.getEpic().getProductBacklog().getId(), s.getEpic().getId(), s.getEpic().getTitre());
    }
}