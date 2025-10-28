package com.example.chathistory.service;

import com.example.chathistory.entity.ChatSession;
import com.example.chathistory.entity.Message;
import com.example.chathistory.repository.ChatSessionRepository;
import com.example.chathistory.repository.MessageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ChatSessionService {

    private final ChatSessionRepository sessionRepo;
    private final MessageRepository messageRepo;

    public ChatSessionService(ChatSessionRepository sessionRepo, MessageRepository messageRepo) {
        this.sessionRepo = sessionRepo;
        this.messageRepo = messageRepo;
    }

    public ChatSession createSession(String userId, String title) {
        ChatSession s = new ChatSession(userId, title);
        return sessionRepo.save(s);
    }

    public Optional<ChatSession> getSession(UUID id) {
        return sessionRepo.findById(id);
    }

    public List<Message> getMessages(UUID sessionId, int page, int size) {
        Page<Message> p = messageRepo.findBySessionId(sessionId, PageRequest.of(page, size, Sort.by("createdAt").ascending()));
        return p.getContent();
    }

    @Transactional
    public ChatSession rename(UUID id, String title) {
        ChatSession s = sessionRepo.findById(id).orElseThrow(() -> new RuntimeException("Session not found"));
        s.setTitle(title);
        return sessionRepo.save(s);
    }

    @Transactional
    public void setFavorite(UUID id, boolean fav) {
        ChatSession s = sessionRepo.findById(id).orElseThrow(() -> new RuntimeException("Session not found"));
        s.setFavorite(fav);
        sessionRepo.save(s);
    }

    public void delete(UUID id) {
        sessionRepo.deleteById(id);
    }
}
