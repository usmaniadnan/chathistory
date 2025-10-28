package com.example.chathistory.controller;

import com.example.chathistory.dto.MessageRequest;
import com.example.chathistory.entity.Message;
import com.example.chathistory.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/sessions/{sessionId}/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity<Message> add(@PathVariable UUID sessionId, @RequestBody MessageRequest req) {
        Message m = messageService.addMessage(sessionId, req.getSender(), req.getContent(), req.getContext());
        return ResponseEntity.ok(m);
    }
}
