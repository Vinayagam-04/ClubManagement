package com.student.clubportal.controller;

import com.student.clubportal.entity.ChatMessageEntity;
import com.student.clubportal.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping("/club/{clubId}")
    public ResponseEntity<List<ChatMessageEntity>> getChatForClub(@PathVariable Long clubId) {
        return ResponseEntity.ok(chatService.fetchChatForClub(clubId));
    }
}
