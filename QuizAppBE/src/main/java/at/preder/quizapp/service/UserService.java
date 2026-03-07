package at.preder.quizapp.service;

import at.preder.quizapp.model.ResponseDto;
import at.preder.quizapp.model.UserDto;

public interface UserService {
    ResponseDto createNewUser(UserDto user);
    ResponseDto loginUser(UserDto user);
}
