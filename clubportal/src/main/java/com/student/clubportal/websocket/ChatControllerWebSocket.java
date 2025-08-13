package com.student.clubportal.websocket;

import com.student.clubportal.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import org.springframework.stereotype.Controller;

@Controller
public class ChatControllerWebSocket {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private ChatService chatService;

    @MessageMapping("/chat.send")
    public void sendMessage(ChatMessage chatMessage) {
        // persist
        chatService.saveChatMessage(chatMessage);
        // broadcast to topic by club
        messagingTemplate.convertAndSend("/topic/club." + chatMessage.getClubId(), chatMessage);
    }
}
