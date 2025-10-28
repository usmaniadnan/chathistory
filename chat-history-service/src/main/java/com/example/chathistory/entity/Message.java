package com.example.chathistory.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "messages")
public class Message {
    @Id
    @Column(columnDefinition = "uuid")
    private UUID id = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private ChatSession session;

    @Column(nullable = false)
    private String sender; // USER, ASSISTANT, SYSTEM

    @Lob
    @Column(nullable = false)
    private String content;

    @Column(columnDefinition = "jsonb")
    private String contextJson;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Message() {}

    // getters and setters
    public UUID getId() { return id; }
    public ChatSession getSession() { return session; }
    public void setSession(ChatSession session) { this.session = session; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getContextJson() { return contextJson; }
    public void setContextJson(String contextJson) { this.contextJson = contextJson; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
