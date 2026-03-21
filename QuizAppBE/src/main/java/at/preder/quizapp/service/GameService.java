package at.preder.quizapp.service;

import at.preder.quizapp.model.GameRequestBodyDto;
import at.preder.quizapp.model.ResponseDto;

import java.util.List;
import java.util.UUID;

public interface GameService {
    List<GameRequestBodyDto> getQuizzes(UUID uid);

    ResponseDto createQuiz(List<GameRequestBodyDto> games, String username);
}
