package ma.gestion.gestiondeprojetagile.repository;

import ma.gestion.gestiondeprojetagile.entity.SprintBacklog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SprintBacklogRepository extends JpaRepository<SprintBacklog, Long> {
    List<SprintBacklog> findByProjetId(Long projetId);
}