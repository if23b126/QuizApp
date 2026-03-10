package at.preder.quizapp.persistence.repositories;

import at.preder.quizapp.persistence.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {

    @Query(value = "SELECT u FROM UserEntity u WHERE u.username=:username")
    Optional<UserEntity> findByUsername(String username);
}
