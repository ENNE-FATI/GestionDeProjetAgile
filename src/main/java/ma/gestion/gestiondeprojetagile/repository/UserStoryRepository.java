package ma.gestion.gestiondeprojetagile.repository;

import ma.gestion.gestiondeprojetagile.entity.UserStory;
import ma.gestion.gestiondeprojetagile.enums.MoSCoW;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserStoryRepository extends JpaRepository<UserStory, Long> {
    List<UserStory> findByEpicId(Long epicId);
    List<UserStory> findBySprintBacklogId(Long sprintBacklogId);
    List<UserStory> findByEpicProductBacklogId(Long productBacklogId);
    List<UserStory> findByEpicProductBacklogIdAndPriorite(Long productBacklogId, MoSCoW priorite);
}