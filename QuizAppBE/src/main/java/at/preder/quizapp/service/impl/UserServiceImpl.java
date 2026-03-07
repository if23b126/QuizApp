package at.preder.quizapp.service.impl;

import at.preder.quizapp.persistence.UserRepository;
import at.preder.quizapp.service.UserService;
import at.preder.quizapp.model.ResponseDto;
import at.preder.quizapp.model.UserDto;
import at.preder.quizapp.service.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;


    @Override
    public ResponseDto createNewUser(UserDto user) {
        userRepository.save(userMapper.toEntity(user));
        return ResponseDto.builder()
                .status(200)
                .message("User created successful")
                .build();
    }

    @Override
    public ResponseDto loginUser(UserDto user) {
        return null;
    }
}
