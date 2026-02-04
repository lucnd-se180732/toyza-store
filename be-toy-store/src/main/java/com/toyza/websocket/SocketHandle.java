package com.toyza.websocket;

import com.corundumstudio.socketio.SocketIOClient;
import com.corundumstudio.socketio.SocketIOServer;
import com.corundumstudio.socketio.annotation.OnConnect;
import com.corundumstudio.socketio.annotation.OnDisconnect;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Slf4j
@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SocketHandle {

    SocketIOServer server;
    SocketAuthService authService;

    @OnConnect
    public void onConnected(SocketIOClient client) {

        String token = client.getHandshakeData().getSingleUrlParam("token");

        UserContext user = authService.verify(token);
        client.set("user", user);


        log.info("Connected: {}, {}", client.getSessionId(), token);
    }

    @OnDisconnect
    public void onDisconnected(SocketIOClient client) {
        log.info("Disconnected: {}", client.getSessionId());
    }

    @PostConstruct
    public void startServer() {
        server.start();
        server.addListeners(this);
        log.info("SocketIO server started");
    }

    @PreDestroy
    public void stopServer() {
        server.stop();
        log.info("SocketIO server stopped");
    }


}
