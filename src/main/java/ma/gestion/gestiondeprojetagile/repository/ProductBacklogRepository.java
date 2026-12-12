package ma.gestion.gestiondeprojetagile.repository;

import ma.gestion.gestiondeprojetagile.entity.ProductBacklog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProductBacklogRepository extends JpaRepository<ProductBacklog, Long> {
    Optional<ProductBacklog> findByProjetId(Long projetId);
}