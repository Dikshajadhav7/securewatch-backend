package com.securewatch.websocket;

import com.securewatch.model.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class WebSocketService {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public void sendLog(Log log) {

        messagingTemplate.convertAndSend("/topic/logs", log);

    }
}