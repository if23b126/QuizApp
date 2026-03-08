package at.preder.quizapp.controller;

import at.preder.quizapp.api.GameApi;
import at.preder.quizapp.model.GameRequestBodyDto;
import at.preder.quizapp.model.ResponseDto;
import at.preder.quizapp.service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class GameController implements GameApi {

    private final GameService gameService;

    @Override
    public ResponseEntity<ResponseDto> createNewQuiz(List<GameRequestBodyDto> gameRequestBody) {
        ResponseDto response;
        response = gameService.createQuiz(gameRequestBody);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @Override
    public ResponseEntity<List<GameRequestBodyDto>> getGames(UUID userid) {
        List<GameRequestBodyDto> games = gameService.getQuizzes(userid);
        return new ResponseEntity<>(games, HttpStatus.OK);
    }
}
