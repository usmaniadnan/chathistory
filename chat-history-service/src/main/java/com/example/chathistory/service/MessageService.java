package com.example.chathistory.service;

import com.example.chathistory.entity.ChatSession;
import com.example.chathistory.entity.Message;
import com.example.chathistory.repository.ChatSessionRepository;
import com.example.chathistory.repository.MessageRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class MessageService {

    private final MessageRepository messageRepo;
    private final ChatSessionRepository sessionRepo;
    private final ObjectMapper mapper = new ObjectMapper();

    public MessageService(MessageRepository messageRepo, ChatSessionRepository sessionRepo) {
        this.messageRepo = messageRepo;
        this.sessionRepo = sessionRepo;
    }

    public Message addMessage(UUID sessionId, String sender, String content, Map<String,Object> context) {
        ChatSession s = sessionRepo.findById(sessionId).orElseThrow(() -> new RuntimeException("Session not found"));
        Message m = new Message();
        m.setSession(s);
        m.setSender(sender);
        m.setContent(content);
        try {
            if (context != null) m.setContextJson(mapper.writeValueAsString(context));
        } catch (Exception e) {
            m.setContextJson(null);
        }
        Message saved = messageRepo.save(m);
        s.getMessages().add(saved);
        sessionRepo.save(s);
        return saved;
    }
}
