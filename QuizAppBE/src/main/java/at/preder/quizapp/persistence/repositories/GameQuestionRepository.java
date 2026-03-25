package at.preder.quizapp.persistence.repositories;

import at.preder.quizapp.persistence.entities.GameQuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface GameQuestionRepository extends JpaRepository<GameQuestionEntity, UUID> {

    @Query("SELECT gq FROM GameQuestionEntity gq WHERE gq.gameID = :gameId")
    List<GameQuestionEntity> getQuestionForGameID(UUID gameId);
}
