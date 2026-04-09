package at.preder.quizapp.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import javax.management.Notification;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
@Slf4j
public class GameWebSocketHandler extends TextWebSocketHandler {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final List<WebSocketSession> sessions = new CopyOnWriteArrayList<>();
    public static final Map<String, WebSocketSession> currentActiveSessions = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(@NonNull WebSocketSession session) throws Exception {
        sessions.add(session);
        //You can get the current users email id using this attributes static property
        String user = session.getAttributes().get("user").toString();
        currentActiveSessions.put(user, session);
        // you can write the logic if you want to perform any operation over here
    }

    @Override
    public void afterConnectionClosed(@NonNull WebSocketSession session, @NonNull CloseStatus status) {
        sessions.remove(session);
        // you can write the logic if you want to perform any cleaning operation over here
        String user = session.getAttributes().get("user").toString();
        currentActiveSessions.remove(user);
    }

    public void sendNotificationToSpecificClient(String email, Notification notification) throws JsonProcessingException {
        // Retrieve the active session for the given user
        WebSocketSession session = currentActiveSessions.get(email);

        if (session != null && session.isOpen()) {
            try {
                TextMessage notificationText = new TextMessage(objectMapper.writeValueAsString(notification));
                session.sendMessage(notificationText);
            } catch (IOException e) {
                e.printStackTrace(); // Consider logging this properly
            }
        }
    }
}