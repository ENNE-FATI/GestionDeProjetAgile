package ma.gestion.gestiondeprojetagile.repository;

import ma.gestion.gestiondeprojetagile.entity.Projet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetRepository extends JpaRepository<Projet, Long> {}