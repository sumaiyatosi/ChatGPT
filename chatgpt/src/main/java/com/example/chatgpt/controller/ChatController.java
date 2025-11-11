package com.example.chatgpt.controller;

import com.example.chatgpt.model.Message;
import com.example.chatgpt.service.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*") 
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/messages")
    public List<Message> getMessages() {
        return chatService.getAllMessages();
    }

    @PostMapping
    public Map<String, Object> chat(@RequestBody Map<String, String> payload) {
        String sender = payload.get("sender");
        String content = payload.get("content");

        Map<String, Object> response = new HashMap<>();

        if (sender == null || content == null) {
            response.put("error", "sender and content required");
            return response;
        }

        Message userMsg = chatService.saveMessage(sender, content);
        response.put("userMessage", userMsg);

        if ("user".equalsIgnoreCase(sender)) {
            String botResp = chatService.getBotResponse(content);
            Message botMsg = chatService.saveMessage("bot", botResp);
            response.put("botMessage", botMsg);
        }

        return response;
    }
}
