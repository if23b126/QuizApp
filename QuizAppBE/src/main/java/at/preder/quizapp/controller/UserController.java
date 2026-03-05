package at.preder.quizapp.controller;

import at.preder.quizapp.api.UserApi;
import at.preder.quizapp.model.UserDto;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController implements UserApi {
    @Override
    public ResponseEntity<String> createNewUser(@Nullable UserDto userDto) {
        return new ResponseEntity<>("User has been created", HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<String> loginUser(@Nullable UserDto userDto) {
        return null;
    }
}
