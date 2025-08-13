package com.student.clubportal.repository;

import com.student.clubportal.entity.ChatMessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import com.student.clubportal.entity.Club;

public interface ChatMessageRepository extends JpaRepository<ChatMessageEntity, Long> {
    List<ChatMessageEntity> findByClubIdOrderByTimestampAsc(Long clubId);
    void deleteByClub(Club club);
}
