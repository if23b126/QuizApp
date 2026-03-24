package at.preder.quizapp.persistence.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "game", schema = "quizapp")
public class GameEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="gameid")
    private UUID gameID;

    @Column(name="gamequestionid")
    private UUID gameQuestionID;
    @Column(name="userid")
    private UUID userID;
    @Column(name="title")
    private String title;
    @Column(name="publicgame")
    private boolean publicGame;
    @Column(name="datecreated")
    private OffsetDateTime dateCreated;
    @Column(name="dateedited")
    private OffsetDateTime dateEdited;
}
