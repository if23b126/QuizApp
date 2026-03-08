package at.preder.quizapp.service.mapper;

import at.preder.quizapp.model.GameQuestionDto;
import at.preder.quizapp.persistence.entities.GameQuestionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GameQuestionMapper extends AbstractMapper<GameQuestionEntity, GameQuestionDto> {
    @Override
    public GameQuestionEntity toEntity(GameQuestionDto dto) {
        return GameQuestionEntity.builder()
                .gameQuestionID(dto.getGameQuestionID())
                .gameID(dto.getGameID())
                .questionID(dto.getQuestionID())
                .orderIndex(dto.getOrderIndex())
                .dateCreated(dto.getDateCreated())
                .dateEdited(dto.getDateEdited())
                .build();
    }

    @Override
    public GameQuestionDto toDto(GameQuestionEntity entity) {
        return GameQuestionDto.builder()
                .gameQuestionID(entity.getGameQuestionID())
                .gameID(entity.getGameID())
                .questionID(entity.getQuestionID())
                .orderIndex(entity.getOrderIndex())
                .dateCreated(entity.getDateCreated())
                .dateEdited(entity.getDateEdited())
                .build();
    }
}
