package ma.gestion.gestiondeprojetagile.repository;

import ma.gestion.gestiondeprojetagile.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserStoryId(Long userStoryId);
}