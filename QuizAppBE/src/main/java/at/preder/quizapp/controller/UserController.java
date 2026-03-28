package at.preder.quizapp.controller;

import at.preder.quizapp.api.UserApi;
import at.preder.quizapp.model.JwtResponseDto;
import at.preder.quizapp.model.ResponseDto;
import at.preder.quizapp.model.UserDto;
import at.preder.quizapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController implements UserApi {

    private final UserService userService;

    @Override
    public ResponseEntity<ResponseDto> createNewUser(UserDto user) {
        ResponseDto response;
        response = userService.createNewUser(user);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @Override
    public ResponseEntity<JwtResponseDto> loginUser(UserDto user) {
        JwtResponseDto response;
        response = userService.loginUser(user);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseDto> updateUser(UserDto userDto) {
        return null;
    }
}
