package at.preder.quizapp.persistence.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "user", schema = "quizapp")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="userid")
    private UUID userID;

    @Column(name="username")
    private String username;
    @Column(name="password")
    private String password;
    @Column(name="datecreated")
    private OffsetDateTime dateCreated;
    @Column(name="dateedited")
    private OffsetDateTime dateEdited;

}