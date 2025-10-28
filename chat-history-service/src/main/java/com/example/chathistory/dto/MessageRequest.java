package com.example.chathistory.dto;

import java.util.Map;

public class MessageRequest {
    private String sender;
    private String content;
    private Map<String, Object> context;

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Map<String, Object> getContext() { return context; }
    public void setContext(Map<String, Object> context) { this.context = context; }
}
