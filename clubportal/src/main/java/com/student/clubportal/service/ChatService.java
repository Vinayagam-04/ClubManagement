package com.student.clubportal.service;

import com.student.clubportal.entity.ChatMessageEntity;
import com.student.clubportal.entity.Club;
import com.student.clubportal.repository.ChatMessageRepository;
import com.student.clubportal.repository.ClubRepository;
import com.student.clubportal.websocket.ChatMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.time.Instant;
import java.util.List;

@Service
@Transactional
public class ChatService {

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    @Autowired
    private ClubRepository clubRepository;

    public ChatMessageEntity saveChatMessage(ChatMessage dto) {
        Club club = clubRepository.findById(dto.getClubId()).orElseThrow();
        ChatMessageEntity e = new ChatMessageEntity();
        e.setSender(dto.getSender());
        e.setContent(dto.getContent());
        e.setTimestamp(Instant.now());
        e.setClub(club);
        return chatMessageRepository.save(e);
    }

    public List<ChatMessageEntity> fetchChatForClub(Long clubId) {
        return chatMessageRepository.findByClubIdOrderByTimestampAsc(clubId);
    }
}
