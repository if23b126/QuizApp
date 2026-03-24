package at.preder.quizapp.persistence.repositories;

import at.preder.quizapp.persistence.entities.GameEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface GameRepository extends JpaRepository<GameEntity, UUID> {

    @Query("SELECT g FROM GameEntity g WHERE g.userID = :userId or g.publicGame = true")
    List<GameEntity> getAllGamesForUser(UUID userId);
}
