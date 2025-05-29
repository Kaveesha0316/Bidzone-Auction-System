package com.example.ee.web.websocket;

import com.example.ee.core.model.BidPlacedEvent;
import com.example.ee.core.model.Product;
import com.example.ee.core.remote.RemoteDataStorage;
import com.example.ee.core.websocket.BidBroadcaster;
import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@ServerEndpoint(value = "/bid-updates")
public class BidSocket {

    @OnOpen
    public void onOpen(Session session) {
        BidBroadcaster.register(session);
    }

    @OnClose
    public void onClose(Session session) {
        BidBroadcaster.unregister(session);
    }
}
