package at.preder.quizapp.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import at.preder.quizapp.model.*;
import at.preder.quizapp.persistence.entities.AnswerEntity;
import at.preder.quizapp.persistence.entities.GameEntity;
import at.preder.quizapp.persistence.entities.GameQuestionEntity;
import at.preder.quizapp.persistence.entities.QuestionEntity;
import at.preder.quizapp.persistence.repositories.*;
import at.preder.quizapp.service.GameService;
import at.preder.quizapp.service.UserService;
import at.preder.quizapp.service.mapper.AnswerMapper;
import at.preder.quizapp.service.mapper.GameMapper;
import at.preder.quizapp.service.mapper.GameQuestionMapper;
import at.preder.quizapp.service.mapper.QuestionMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.OffsetDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class GameServiceImpl implements GameService {

    private final AnswerRepository answerRepository;
    private final GameQuestionRepository gameQuestionRepository;
    private final GameRepository gameRepository;
    private final QuestionRepository questionRepository;

    private final GameMapper gameMapper;
    private final GameQuestionMapper gameQuestionMapper;
    private final QuestionMapper questionMapper;
    private final AnswerMapper answerMapper;

    private final UserService userService;

    @Override
    public List<GameRequestBodyDto> getQuizzes(String username) {
        List<GameRequestBodyDto> response = new ArrayList<>();

        List<GameDto> games = gameMapper.toDto(gameRepository.getAllGamesForUser(getUserIdFromUsername(username)));

        for (GameDto game: games) {
            List<QuestionRequestBodyDto> questions = new ArrayList<>();
            GameRequestBodyDto gameRequestBodyDto = new GameRequestBodyDto();
            List<GameQuestionDto> gameQuestions = gameQuestionMapper.toDto(gameQuestionRepository.getQuestionForGameID(game.getGameID()));

            gameRequestBodyDto.setTitle(game.getTitle());
            gameRequestBodyDto.setPublicGame(game.isPublicGame());
            gameRequestBodyDto.setGameId(game.getGameID());

            for (GameQuestionDto gameQuestion: gameQuestions) {
                QuestionDto question = questionMapper.toDto(Objects.requireNonNull(questionRepository.findById(gameQuestion.getQuestionID()).orElse(null)));
                if (question == null) {
                    return Collections.emptyList();
                }

                List<AnswerDto> answers = answerMapper.toDto(answerRepository.findByQuestionID(question.getQuestionID()));

                AnswerDto correctAnswer = null;
                List<AnswerDto> wrongAnswers = new ArrayList<>();

                for (AnswerDto answer : answers) {
                    if (answer.isCorrect()) {
                        correctAnswer = answer;
                    } else {
                        wrongAnswers.add(answer);
                    }
                }

                byte[] imageBytes = question.getFileLocation().isEmpty() ? new byte[0] : getFileBytes(question.getFileLocation());

                questions.add(QuestionRequestBodyDto.builder()
                        .question(question.getQuestionText())
                        .correctAnswer(correctAnswer)
                        .wrongAnswer1(wrongAnswers.get(0))
                        .wrongAnswer2(wrongAnswers.get(1))
                        .wrongAnswer3(wrongAnswers.get(2))
                        .image(question.getFileType() + "," + Base64.getEncoder().encodeToString(imageBytes))
                        .fileExtension(question.getFileLocation().split("\\.")[question.getFileLocation().split("\\.").length - 1])
                        .build());
            }
            gameRequestBodyDto.setQuestion(questions);
            response.add(gameRequestBodyDto);
        }

        return response;
    }

    @Override
    public ResponseDto createQuiz(GameRequestBodyDto gameRequest, String username) {
        if (!userService.userNameExists(username)) {
            return ResponseDto.builder()
                    .status(404)
                    .message("Username not found")
                    .build();
        }

        GameEntity game = GameEntity.builder()
                .userID(userService.getUserIdFromUsername(username))
                .title(gameRequest.getTitle())
                .publicGame(gameRequest.isPublicGame())
                .dateCreated(OffsetDateTime.now())
                .dateEdited(OffsetDateTime.now())
                .build();
        game = gameRepository.save(game);

        int counter = 0;
        for (QuestionRequestBodyDto requestBody : gameRequest.getQuestion()) {
            GameQuestionEntity gameQuestion = GameQuestionEntity.builder()
                    .gameID(game.getGameID())
                    .orderIndex(counter++)
                    .dateCreated(OffsetDateTime.now())
                    .dateEdited(OffsetDateTime.now())
                    .build();
            gameQuestion = gameQuestionRepository.save(gameQuestion);

            game.setGameQuestionID(gameQuestion.getGameQuestionID());
            game = gameRepository.save(game);

            QuestionEntity question = QuestionEntity.builder()
                    .questionText(requestBody.getQuestion())
                    .dateCreated(OffsetDateTime.now())
                    .dateEdited(OffsetDateTime.now())
                    .build();
            question = questionRepository.save(question);

            String destinationFile = "";
            if (!requestBody.getImage().isEmpty()) {
                destinationFile = saveFile(question, requestBody);
            }

            question.setFileLocation(destinationFile);
            question.setFileType(requestBody.getImage().split(",")[0]);
            question = questionRepository.save(question);

            gameQuestion.setQuestionID(question.getQuestionID());
            gameQuestionRepository.save(gameQuestion);

            AnswerEntity correctAnswer = answerMapper.toEntity(requestBody.getCorrectAnswer());
            correctAnswer.setQuestionID(question.getQuestionID());
            correctAnswer.setDateCreated(OffsetDateTime.now());
            correctAnswer.setDateEdited(OffsetDateTime.now());
            answerRepository.save(correctAnswer);

            AnswerEntity wrongAnswer1 = answerMapper.toEntity(requestBody.getWrongAnswer1());
            wrongAnswer1.setQuestionID(question.getQuestionID());
            wrongAnswer1.setDateCreated(OffsetDateTime.now());
            wrongAnswer1.setDateEdited(OffsetDateTime.now());
            answerRepository.save(wrongAnswer1);

            AnswerEntity wrongAnswer2 = answerMapper.toEntity(requestBody.getWrongAnswer2());
            wrongAnswer2.setQuestionID(question.getQuestionID());
            wrongAnswer2.setDateCreated(OffsetDateTime.now());
            wrongAnswer2.setDateEdited(OffsetDateTime.now());
            answerRepository.save(wrongAnswer2);

            AnswerEntity wrongAnswer3 = answerMapper.toEntity(requestBody.getWrongAnswer3());
            wrongAnswer3.setQuestionID(question.getQuestionID());
            wrongAnswer3.setDateCreated(OffsetDateTime.now());
            wrongAnswer3.setDateEdited(OffsetDateTime.now());
            answerRepository.save(wrongAnswer3);
        }


        return ResponseDto.builder()
                .status(200)
                .message("Quiz created successful")
                .build();
    }

    @Override
    public List<QuestionRequestBodyDto> getQuestionsForGame(UUID gameId) {
        List<QuestionRequestBodyDto> questions = new ArrayList<>();
        List<GameQuestionDto> gameQuestions = gameQuestionMapper.toDto(gameQuestionRepository.getQuestionForGameID(gameId));

        for (GameQuestionDto gameQuestion : gameQuestions) {
            QuestionDto question = questionMapper.toDto(questionRepository.findById(gameQuestion.getQuestionID()).orElse(null));
            if (question == null) continue;

            List<AnswerDto> answers = answerMapper.toDto(answerRepository.findByQuestionID(question.getQuestionID()));

            AnswerDto correctAnswer = null;
            List<AnswerDto> wrongAnswers = new ArrayList<>();

            for (AnswerDto answer : answers) {
                if (answer.isCorrect()) {
                    correctAnswer = answer;
                } else {
                    wrongAnswers.add(answer);
                }
            }

            byte[] imageBytes = question.getFileLocation().isEmpty() ? new byte[0] : getFileBytes(question.getFileLocation());

            questions.add(QuestionRequestBodyDto.builder()
                    .question(question.getQuestionText())
                    .correctAnswer(correctAnswer)
                    .wrongAnswer1(!wrongAnswers.isEmpty() ? wrongAnswers.get(0) : null)
                    .wrongAnswer2(wrongAnswers.size() > 1 ? wrongAnswers.get(1) : null)
                    .wrongAnswer3(wrongAnswers.size() > 2 ? wrongAnswers.get(2) : null)
                    .image(question.getFileType() + "," + Base64.getEncoder().encodeToString(imageBytes))
                    .fileExtension(question.getFileLocation() != null && question.getFileLocation().contains(".") ?
                            question.getFileLocation().split("\\.")[question.getFileLocation().split("\\.").length - 1] : "")
                    .build());
        }
        return questions;
    }

    private UUID getUserIdFromUsername(String username) {
        return userService.getUserIdFromUsername(username);
    }

    private byte[] getFileBytes(String filePath) {
        try {
            return Files.readAllBytes(Paths.get(filePath));
        } catch(IOException e) {
            log.error("Error reading file", e);
            return new byte[0];
        }
    }

    private String saveFile(QuestionEntity question, QuestionRequestBodyDto requestBody) {
        Path destinationFile = Path.of(System.getProperty("user.home"), "images", question.getQuestionID().toString() + "." + requestBody.getFileExtension());

        try {
            byte[] imageBytes = Base64.getDecoder().decode(requestBody.getImage().split(",")[1]);
            Files.write(destinationFile, imageBytes);
        } catch (IOException e) {
            log.error("Error creating file", e);
            return "Error creating file: " + e.getMessage();
        }

        return destinationFile.toString();
    }
}
