package at.preder.quizapp.service.mapper;

import at.preder.quizapp.model.AnswerDto;
import at.preder.quizapp.persistence.entities.AnswerEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AnswerMapper extends AbstractMapper<AnswerEntity, AnswerDto> {
    @Override
    public AnswerDto toDto(AnswerEntity entity) {
        return AnswerDto.builder()
                .answerID(entity.getAnswerID())
                .questionID(entity.getQuestionID())
                .answer(entity.getAnswer())
                .isCorrect(entity.isCorrect())
                .dateCreated(entity.getDateCreated())
                .dateEdited(entity.getDateEdited())
                .build();
    }

    @Override
    public AnswerEntity toEntity(AnswerDto dto) {
        return AnswerEntity.builder()
                .answerID(dto.getAnswerID())
                .questionID(dto.getQuestionID())
                .answer(dto.getAnswer())
                .isCorrect(dto.isCorrect())
                .dateCreated(dto.getDateCreated())
                .dateEdited(dto.getDateEdited())
                .build();
    }
}
