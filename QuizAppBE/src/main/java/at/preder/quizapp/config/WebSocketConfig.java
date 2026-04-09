package at.preder.quizapp.config;

import at.preder.quizapp.controller.GameWebSocketHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import org.springframework.web.socket.server.support.HttpSessionHandshakeInterceptor;

import java.util.Map;

@Configuration
@EnableWebSocket
@Slf4j
@RequiredArgsConstructor()
public class WebSocketConfig implements WebSocketConfigurer {

    private final GameWebSocketHandler gameWebSocketHandler;

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(gameWebSocketHandler, "/websocket/{gameCode}/{user}").addInterceptors(new HttpSessionHandshakeInterceptor() {

            @Override
            public boolean beforeHandshake(@NonNull ServerHttpRequest request,
                                           @NonNull ServerHttpResponse response,
                                           @NonNull WebSocketHandler webSocketHandler,
                                           @NonNull Map<String, Object> attributes) throws Exception {
                boolean b = super.beforeHandshake(request, response, webSocketHandler, attributes);
                // Extract the game code from the websocket URL: /websocket/{gameCode}
                String path = request.getURI().getPath();
                String[] pathSegments = path.split("/");
                String gameCode = "unknown";
                String user = "unknown";
                if (pathSegments.length >= 4) {
                    gameCode = pathSegments[2];
                    user = pathSegments[3];
                }
                log.info("Handshake request for path: {}. Extracted gameCode: {}", path, gameCode);
                attributes.put("gameCode", gameCode);
                attributes.put("user", user);
                return b;
            }
        }).setAllowedOrigins("*");
    }
}
