package com.student.clubportal.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "chat_messages")
public class ChatMessageEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sender;

    @Column(length = 2000)
    private String content;

    private Instant timestamp;

    @ManyToOne
    @JoinColumn(name = "club_id")
    private Club club;

    public ChatMessageEntity() {}

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
    public Club getClub() { return club; }
    public void setClub(Club club) { 
        this.club = club; 
        if (club != null && !club.getChatMessages().contains(this)) {
            club.getChatMessages().add(this);
        }
    }
}
