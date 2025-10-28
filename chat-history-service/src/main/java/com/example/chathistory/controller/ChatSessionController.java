package com.example.chathistory.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.chathistory.dto.CreateSessionRequest;
import com.example.chathistory.entity.ChatSession;
import com.example.chathistory.service.ChatSessionService;

@RestController
@RequestMapping("api/sessions")
public class ChatSessionController {

  private final ChatSessionService service;

  public ChatSessionController(ChatSessionService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<ChatSession> create(@RequestBody CreateSessionRequest req) {
    ChatSession s = service.createSession(req.getUserId(), req.getTitle());
    return ResponseEntity.ok(s);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ChatSession> get(@PathVariable UUID id) {
    return service.getSession(id).map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/messages")
  public ResponseEntity<?> getMessages(@PathVariable UUID id,
      @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "50") int size) {
    return ResponseEntity.ok(service.getMessages(id, page, size));
  }

  @PatchMapping("/{id}/rename")
  public ResponseEntity<ChatSession> rename(@PathVariable UUID id, @RequestParam String title) {
    return ResponseEntity.ok(service.rename(id, title));
  }

  @PatchMapping("/{id}/favorite")
  public ResponseEntity<Void> favorite(@PathVariable UUID id, @RequestParam boolean favorite) {
    service.setFavorite(id, favorite);
    return ResponseEntity.noContent().build();
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
