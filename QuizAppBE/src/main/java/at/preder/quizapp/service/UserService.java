package at.preder.quizapp.service;

import at.preder.quizapp.model.JwtResponseDto;
import at.preder.quizapp.model.ResponseDto;
import at.preder.quizapp.model.UserDto;

public interface UserService {
    ResponseDto createNewUser(UserDto user);
    JwtResponseDto loginUser(UserDto user);
}
