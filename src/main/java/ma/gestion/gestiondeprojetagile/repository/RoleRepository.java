package ma.gestion.gestiondeprojetagile.repository;

import ma.gestion.gestiondeprojetagile.entity.Role;
import ma.gestion.gestiondeprojetagile.enums.TypeRole;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    List<Role> findByProjetId(Long projetId);
    List<Role> findByUserId(Long userId);
    Optional<Role> findByUserIdAndProjetId(Long userId, Long projetId);
    boolean existsByUserIdAndProjetId(Long userId, Long projetId);
    boolean existsByUserIdAndProjetIdAndType(Long userId, Long projetId, TypeRole type);
    long countByProjetIdAndType(Long projetId, TypeRole type);
}