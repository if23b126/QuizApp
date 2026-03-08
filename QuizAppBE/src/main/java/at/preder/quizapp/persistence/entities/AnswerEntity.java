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
@Table(name = "answer", schema = "quizapp")
public class AnswerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="answerid")
    private UUID answerID;

    @Column(name="questionid")
    private UUID questionID;
    @Column(name="answer")
    private String answer;
    @Column(name="iscorrect")
    private boolean isCorrect;
    @Column(name="datecreated")
    private OffsetDateTime dateCreated;
    @Column(name="dateedited")
    private OffsetDateTime dateEdited;
}
