package at.preder.quizapp.service.mapper;

import at.preder.quizapp.model.QuestionDto;
import at.preder.quizapp.persistence.entities.QuestionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class QuestionMapper extends AbstractMapper<QuestionEntity, QuestionDto> {
    @Override
    public QuestionEntity toEntity(QuestionDto dto) {
        return QuestionEntity.builder()
                .questionID(dto.getQuestionID())
                .questionText(dto.getQuestionText())
                .fileLocation(dto.getFileLocation())
                .fileType(dto.getFileType())
                .dateCreated(dto.getDateCreated())
                .dateEdited(dto.getDateEdited())
                .build();
    }

    @Override
    public QuestionDto toDto(QuestionEntity entity) {
        return QuestionDto.builder()
                .questionID(entity.getQuestionID())
                .questionText(entity.getQuestionText())
                .fileLocation(entity.getFileLocation())
                .fileType(entity.getFileType())
                .dateCreated(entity.getDateCreated())
                .dateEdited(entity.getDateEdited())
                .build();
    }
}
