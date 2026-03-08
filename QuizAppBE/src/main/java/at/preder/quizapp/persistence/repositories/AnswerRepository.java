package at.preder.quizapp.persistence.repositories;

import at.preder.quizapp.persistence.entities.AnswerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface AnswerRepository extends JpaRepository<AnswerEntity, UUID> {

    @Query("SELECT a FROM AnswerEntity a WHERE a.questionID = :questionID")
    List<AnswerEntity> findByQuestionID(UUID questionID);
}
