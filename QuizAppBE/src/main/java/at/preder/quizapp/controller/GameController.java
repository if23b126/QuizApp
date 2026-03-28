package at.preder.quizapp.controller;

import at.preder.quizapp.api.GameApi;
import at.preder.quizapp.model.GameRequestBodyDto;
import at.preder.quizapp.model.ResponseDto;
import at.preder.quizapp.service.GameService;
import at.preder.quizapp.token.JwtAuthenticationFilter;
import at.preder.quizapp.utils.JwtTokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class GameController implements GameApi {

    private final GameService gameService;

    private final JwtTokenProvider jwtTokenProvider;

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Override
    public ResponseEntity<ResponseDto> createNewQuiz(GameRequestBodyDto gameRequestBody) {
        ResponseDto response;
        response = gameService.createQuiz(gameRequestBody, getCurrentUsername());
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @Override
    public ResponseEntity<List<GameRequestBodyDto>> getGames() {
        List<GameRequestBodyDto> games = gameService.getQuizzes(getCurrentUsername());
        return new ResponseEntity<>(games, HttpStatus.OK);
    }

    private String getCurrentUsername() {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        HttpServletRequest request = attrs.getRequest();
        String token = jwtAuthenticationFilter.getTokenFromRequest(request);
        return token == null ? null : jwtTokenProvider.getUsername(token);
    }
}
