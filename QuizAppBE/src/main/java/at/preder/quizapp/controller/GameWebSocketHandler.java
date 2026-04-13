package at.preder.quizapp.controller;

import at.preder.quizapp.model.AnswerDto;
import at.preder.quizapp.model.QuestionRequestBodyDto;
import at.preder.quizapp.service.GameService;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;

@Component
@Slf4j
@RequiredArgsConstructor
public class GameWebSocketHandler extends TextWebSocketHandler {
    private final GameService gameService;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final List<WebSocketSession> sessions = new CopyOnWriteArrayList<>();
    protected static final Map<String, WebSocketSession> currentActiveSessions = new ConcurrentHashMap<>();
    protected static final Map<String, List<WebSocketSession>> gameSessions = new ConcurrentHashMap<>();
    private static final Map<String, UUID> gameCodeToIdMap = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(@NonNull WebSocketSession session) throws Exception {
        sessions.add(session);
        //You can get the current users email id using this attributes static property
        Object userObj = session.getAttributes().get("user");
        String user = userObj != null ? userObj.toString() : "unknown";
        Object gameCodeObj = session.getAttributes().get("gameCode");
        String gameCode = gameCodeObj != null ? gameCodeObj.toString() : "unknown";

        session.getAttributes().put("currentQuestion", 0);

        log.info("New connection established: sessionID: {}, user: {}, gameCode: {}", session.getId(), user, gameCode);

        if (!user.equals("unknown")) {
            currentActiveSessions.put(user, session);
        }

        if (!gameCode.equals("unknown")) {
            gameSessions.computeIfAbsent(gameCode, k -> new CopyOnWriteArrayList<>()).add(session);
        }
        // you can write the logic if you want to perform any operation over here
    }

    @Override
    public void afterConnectionClosed(@NonNull WebSocketSession session, @NonNull CloseStatus status) {
        sessions.remove(session);
        // you can write the logic if you want to perform any cleaning operation over here
        Object userObj = session.getAttributes().get("user");
        String user = userObj != null ? userObj.toString() : "unknown";
        if (!"unknown".equals(user)) {
            currentActiveSessions.remove(user);
        }

        Object gameCodeObj = session.getAttributes().get("gameCode");
        if (gameCodeObj != null) {
            String gameCode = gameCodeObj.toString();
            List<WebSocketSession> group = gameSessions.get(gameCode);
            if (group != null) {
                group.remove(session);
                if (group.isEmpty()) {
                    gameSessions.remove(gameCode);
                    gameCodeToIdMap.remove(gameCode);
                }
            }
        }
    }

    @Override
    protected void handleTextMessage(@NonNull WebSocketSession session, @NonNull TextMessage message) throws Exception {
        String payload = message.getPayload();
        log.info("Received message: {}", payload);

        Object gameCodeObj = session.getAttributes().get("gameCode");
        if (gameCodeObj == null) return;
        String gameCode = gameCodeObj.toString();

        if ("START".equalsIgnoreCase(payload.split(";")[0])) {
            int currentQuestion = (int) session.getAttributes().getOrDefault("currentQuestion", 0);
            session.getAttributes().put("currentQuestion", currentQuestion + 1);

            UUID gameId = UUID.fromString(payload.split(";")[1]);
            gameCodeToIdMap.put(gameCode, gameId);
            List<QuestionRequestBodyDto> questions = gameService.getQuestionsForGame(gameId);
            if (currentQuestion < questions.size()) {
                // Broadcast the question
                QuestionRequestBodyDto question = questions.get(currentQuestion);
                List<AnswerDto> answers = new ArrayList<>();
                answers.add(question.getCorrectAnswer());
                answers.add(question.getWrongAnswer1());
                answers.add(question.getWrongAnswer2());
                answers.add(question.getWrongAnswer3());
                Collections.shuffle(answers);
                question.setCorrectAnswer(answers.get(0));
                question.setWrongAnswer1(answers.get(1));
                question.setWrongAnswer2(answers.get(2));
                question.setWrongAnswer3(answers.get(3));
                broadcastToGame(gameCode, question);
            } else {
                log.info("No more questions for gameCode: {}", gameCode);
                // Optionally send a "Game Over" message
            }
        } else {
            // Assume it's an answer assessment
            try {
                Map<String, Object> map = objectMapper.readValue(payload, Map.class);
                if (map.containsKey("answerID")) {
                    String answerId = map.get("answerID").toString();
                    UUID gameId = gameCodeToIdMap.get(gameCode);
                    if (gameId == null) {
                        log.warn("Answer received but gameId not found for gameCode: {}", gameCode);
                        return;
                    }
                    // In a real game we would have the question and check if answerId is correct
                    // For now, let's just find the answer in the DB to see if it's correct
                    List<QuestionRequestBodyDto> questions = gameService.getQuestionsForGame(gameId);
                    boolean isCorrect = false;
                    for (QuestionRequestBodyDto q : questions) {
                        if (q.getCorrectAnswer().getAnswerID().toString().equals(answerId)) {
                            isCorrect = true;
                            break;
                        }
                    }
                    session.sendMessage(new TextMessage(String.valueOf(isCorrect)));
                }
            } catch (Exception e) {
                log.error("Error processing message", e);
            }
        }
    }

    private void broadcastToGame(String gameCode, Object message) {
        List<WebSocketSession> group = gameSessions.get(gameCode);
        log.info("Broadcasting message to gameCode: {}. Group size: {}", gameCode, group != null ? group.size() : 0);
        if (group != null) {
            try {
                String json = objectMapper.writeValueAsString(message);
                TextMessage textMessage = new TextMessage(json);
                for (WebSocketSession s : group) {
                    if (s.isOpen()) {
                        try {
                            s.sendMessage(textMessage);
                            log.info("Message sent to session: {}", s.getId());
                        } catch (IOException e) {
                            log.error("Error sending message to session: {}", s.getId(), e);
                        }
                    } else {
                        log.warn("Session {} is closed, not sending message", s.getId());
                    }
                }
            } catch (Exception e) {
                log.error("Error broadcasting message to group: {}", gameCode, e);
            }
        } else {
            log.warn("No group found for gameCode: {} in gameSessions", gameCode);
        }
    }

    public void sendNotificationToSpecificClient(String email, QuestionRequestBodyDto notification) {
        // Retrieve the active session for the given user
        WebSocketSession session = currentActiveSessions.get(email);

        if (session != null && session.isOpen()) {
            try {
                TextMessage notificationText = new TextMessage(objectMapper.writeValueAsString(notification));
                session.sendMessage(notificationText);
            } catch (IOException e) {
                log.error("Error sending notification to client: {}", e.getMessage());
            }
        }
    }
}