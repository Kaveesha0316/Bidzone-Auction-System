package com.example.ee.web.websocket;

import com.example.ee.core.model.Product;
import com.example.ee.core.remote.RemoteDataStorage;
import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@ServerEndpoint(value = "/bid/{productId}")
public class BidSocket {

    private static final CopyOnWriteArraySet<Session> sessions = new CopyOnWriteArraySet<>();

    @OnOpen
    public void onOpen(Session session, @PathParam("productId") int productId) {
        sessions.add(session);
        System.out.println("Connected: " + session.getId());
        System.out.println("Product: " + productId);
    }

    @OnMessage
    public void onMessage(String message, Session session) throws IOException {
        System.out.println("Received: " + message);
        // Broadcast to all sessions
        for (Session s : sessions) {
            if (s.isOpen()) {
                s.getBasicRemote().sendText("User " + session.getId() + ": " + message);
            }
        }
    }

    @OnClose
    public void onClose(Session session) {
        sessions.remove(session);
        System.out.println("Disconnected: " + session.getId());
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        System.err.println("WebSocket Error: " + throwable.getMessage());
    }
}
