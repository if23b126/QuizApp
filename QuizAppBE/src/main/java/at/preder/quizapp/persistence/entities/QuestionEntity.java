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
@Table(name = "question", schema = "quizapp")
public class QuestionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="questionid")
    private UUID questionID;
    @Column(name="questiontext")
    private String questionText;
    @Column(name="filelocation")
    private String fileLocation;
    @Column(name="filetype")
    private String fileType;
    @Column(name="datecreated")
    private OffsetDateTime dateCreated;
    @Column(name="dateedited")
    private OffsetDateTime dateEdited;
}
