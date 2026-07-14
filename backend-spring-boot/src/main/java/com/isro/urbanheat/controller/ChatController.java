package com.isro.urbanheat.controller;

import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.dto.request.ChatRequest;
import com.isro.urbanheat.dto.response.ChatResponse;
import com.isro.urbanheat.service.ChatService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(AppConstants.CHAT_BASE)
@RequiredArgsConstructor
@Tag(name = "Chat", description = "RAG-based chatbot that explains heatmaps, SHAP outputs, and simulations")
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/message")
    public ResponseEntity<ChatResponse> sendMessage(@Valid @RequestBody ChatRequest request,
                                                    Authentication authentication) {
        Long userId = extractUserId(authentication);
        return ResponseEntity.ok(chatService.sendMessage(userId, request));
    }

    private Long extractUserId(Authentication authentication) {
        return 1L; // resolved from authenticated principal in a full implementation
    }
}