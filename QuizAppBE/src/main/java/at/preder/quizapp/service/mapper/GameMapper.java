package at.preder.quizapp.service.mapper;

import at.preder.quizapp.model.GameDto;
import at.preder.quizapp.persistence.entities.GameEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GameMapper extends AbstractMapper<GameEntity, GameDto>{
    @Override
    public GameDto toDto(GameEntity entity) {
        return GameDto.builder()
                .gameID(entity.getGameID())
                .gameQuestionID(entity.getGameQuestionID())
                .userID(entity.getUserID())
                .title(entity.getTitle())
                .publicGame(entity.isPublicGame())
                .dateCreated(entity.getDateCreated())
                .dateEdited(entity.getDateEdited())
                .build();
    }

    @Override
    public GameEntity toEntity(GameDto dto) {
        return GameEntity.builder()
                .gameID(dto.getGameID())
                .gameQuestionID(dto.getGameQuestionID())
                .userID(dto.getUserID())
                .title(dto.getTitle())
                .publicGame(dto.isPublicGame())
                .dateCreated(dto.getDateCreated())
                .dateEdited(dto.getDateEdited())
                .build();
    }
}
