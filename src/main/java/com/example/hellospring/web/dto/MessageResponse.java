package com.example.hellospring.web.dto;

import com.example.hellospring.domain.Message;
import java.time.LocalDateTime;

public record MessageResponse(Long id, String content, String authorUsername, LocalDateTime createdAt) {
    public static MessageResponse from(Message m) {
        return new MessageResponse(
                m.getId(),
                m.getContent(),
                m.getAuthor().getUsername(),
                m.getCreatedAt()
        );
    }
}
