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
@Table(name = "gamequestion", schema = "quizapp")
public class GameQuestionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="gamequestionid")
    private UUID gameQuestionID;

    @Column(name="gameid")
    private UUID gameID;
    @Column(name="questionid")
    private UUID questionID;
    @Column(name="orderindex")
    private int orderIndex;
    @Column(name="datecreated")
    private OffsetDateTime dateCreated;
    @Column(name="dateedited")
    private OffsetDateTime dateEdited;
}
