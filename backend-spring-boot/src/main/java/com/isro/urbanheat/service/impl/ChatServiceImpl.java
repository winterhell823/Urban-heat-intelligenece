package com.isro.urbanheat.service.impl;

import com.isro.urbanheat.client.PythonAIServiceClient;
import com.isro.urbanheat.dto.request.ChatRequest;
import com.isro.urbanheat.dto.response.ChatResponse;
import com.isro.urbanheat.entity.ChatMessage;
import com.isro.urbanheat.entity.ChatSession;
import com.isro.urbanheat.entity.City;
import com.isro.urbanheat.entity.User;
import com.isro.urbanheat.exception.ResourceNotFoundException;
import com.isro.urbanheat.mapper.ChatMapper;
import com.isro.urbanheat.repository.ChatMessageRepository;
import com.isro.urbanheat.repository.ChatSessionRepository;
import com.isro.urbanheat.repository.CityRepository;
import com.isro.urbanheat.repository.UserRepository;
import com.isro.urbanheat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final ChatSessionRepository chatSessionRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;
    private final CityRepository cityRepository;
    private final PythonAIServiceClient pythonAIServiceClient;
    private final ChatMapper chatMapper;

    @Override
    public ChatResponse sendMessage(Long userId, ChatRequest request) {
        ChatSession session = resolveSession(userId, request);

        ChatMessage userMessage = ChatMessage.builder()
                .session(session)
                .sender("USER")
                .content(request.getMessage())
                .build();
        chatMessageRepository.save(userMessage);

        Map<String, Object> result = pythonAIServiceClient.askChatbot(
                request.getCityId(), request.getMessage(), session.getId());

        String reply = (String) result.getOrDefault("reply",
                "I could not generate an explanation right now. Please try again.");

        ChatMessage botMessage = ChatMessage.builder()
                .session(session)
                .sender("BOT")
                .content(reply)
                .build();
        chatMessageRepository.save(botMessage);

        return chatMapper.toResponse(session.getId(), reply);
    }

    private ChatSession resolveSession(Long userId, ChatRequest request) {
        if (request.getSessionId() != null) {
            return chatSessionRepository.findById(request.getSessionId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Chat session not found with id: " + request.getSessionId()));
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        City city = null;
        if (request.getCityId() != null) {
            city = cityRepository.findById(request.getCityId()).orElse(null);
        }

        ChatSession newSession = ChatSession.builder()
                .user(user)
                .city(city)
                .title(request.getMessage().length() > 50
                        ? request.getMessage().substring(0, 50) + "..."
                        : request.getMessage())
                .build();

        return chatSessionRepository.save(newSession);
    }
}