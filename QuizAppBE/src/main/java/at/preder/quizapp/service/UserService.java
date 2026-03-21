package at.preder.quizapp.service;

import at.preder.quizapp.model.JwtResponseDto;
import at.preder.quizapp.model.ResponseDto;
import at.preder.quizapp.model.UserDto;

import java.util.UUID;

public interface UserService {
    ResponseDto createNewUser(UserDto user);
    JwtResponseDto loginUser(UserDto user);
    boolean userNameExists(String username);
    UUID getUserIdFromUsername(String username);
}
