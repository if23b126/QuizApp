package at.preder.quizapp.persistence.repositories;

import at.preder.quizapp.persistence.entities.QuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuestionRepository extends JpaRepository<QuestionEntity, UUID> {

}
