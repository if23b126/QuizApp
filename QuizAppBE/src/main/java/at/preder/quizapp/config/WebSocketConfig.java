package at.preder.quizapp.config;

import at.preder.quizapp.controller.GameWebSocketHandler;
import at.preder.quizapp.utils.JwtTokenProvider;
import io.micrometer.common.util.StringUtils;
import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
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
public class WebSocketConfig implements WebSocketConfigurer {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    @Autowired
    private GameWebSocketHandler gameWebSocketHandler;

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(gameWebSocketHandler, "/websocket/{token}").addInterceptors(new HttpSessionHandshakeInterceptor() {
            @Override
            public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response, WebSocketHandler webSocketHandler, @Nullable Exception ex) {
                super.afterHandshake(request, response, webSocketHandler, ex);
            }

            @Override
            public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response, WebSocketHandler webSocketHandler, Map<String, Object> attributes) throws Exception {
                boolean b = super.beforeHandshake(request, response, webSocketHandler, attributes);
                // Extract the bearer token from the websocket URL
                String bearerToken = request.getURI().getPath().split("/")[2];
                String email = jwtTokenProvider.getUsername(bearerToken);
                if (StringUtils.isNotEmpty(email)) {
                    // adding a new attribute email as the reference for the current users session associated with the users email id
                    attributes.put("user", email);
                    return b;
                } else {
                    log.info("Invalid token for the websocket connection");
                    return false;
                }
            }
        }).setAllowedOrigins("*");
    }
}
