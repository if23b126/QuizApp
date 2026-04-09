package at.preder.quizapp.service;

import at.preder.quizapp.model.GameRequestBodyDto;
import at.preder.quizapp.model.QuestionRequestBodyDto;
import at.preder.quizapp.model.ResponseDto;

import java.util.List;

public interface GameService {
    List<GameRequestBodyDto> getQuizzes(String username);

    ResponseDto createQuiz(GameRequestBodyDto game, String username);
    List<QuestionRequestBodyDto> getQuestionsForGame(java.util.UUID gameId);
}
