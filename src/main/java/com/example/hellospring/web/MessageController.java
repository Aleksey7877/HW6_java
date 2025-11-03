package com.example.hellospring.web;

import com.example.hellospring.domain.Message;
import com.example.hellospring.service.MessageService;
import com.example.hellospring.web.dto.CreateMessageRequest;
import com.example.hellospring.web.dto.MessageResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    @GetMapping("/nplus1")
    public List<MessageResponse> nplus1() {
        return service.getLatestMessagesNPlus1()
                .stream().map(MessageResponse::from).toList();
    }

    @GetMapping("/optimized")
    public List<MessageResponse> optimized() {
        return service.getLatestMessagesOptimized()
                .stream().map(MessageResponse::from).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MessageResponse create(@RequestBody CreateMessageRequest req) {
        String username = (req.username() == null || req.username().isBlank()) ? "Anonymous" : req.username();
        Message saved = service.saveMessage(req.content(), username);
        return MessageResponse.from(saved);
    }

      @GetMapping("/fail/{id}")
    public ResponseEntity<?> fail(@PathVariable Long id) {
        try {
            Message m = service.getMessageToFail(id); 
            return ResponseEntity.ok(m); 
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Ожидаемая демонстрационная ошибка: " + e.getClass().getSimpleName());
        }
    }
}