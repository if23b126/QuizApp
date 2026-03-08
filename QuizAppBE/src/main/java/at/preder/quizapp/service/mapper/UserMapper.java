package at.preder.quizapp.service.mapper;

import at.preder.quizapp.persistence.entities.UserEntity;
import at.preder.quizapp.model.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper extends AbstractMapper<UserEntity, UserDto> {
    @Override
    public UserDto toDto(UserEntity entity) {
        return UserDto.builder()
                .userID(entity.getUserID())
                .username(entity.getUsername())
                .password(entity.getPassword())
                .dateCreated(entity.getDateCreated())
                .dateEdited(entity.getDateEdited())
                .build();
    }

    @Override
    public UserEntity toEntity(UserDto dto) {
        return UserEntity.builder()
                .userID(dto.getUserID())
                .username(dto.getUsername())
                .password(dto.getPassword())
                .dateCreated(dto.getDateCreated())
                .dateEdited(dto.getDateEdited())
                .build();
    }
}
