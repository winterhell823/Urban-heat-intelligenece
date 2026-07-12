package com.isro.urbanheat.service;

import com.isro.urbanheat.dto.request.ChatRequest;
import com.isro.urbanheat.dto.response.ChatResponse;

public interface ChatService {

    ChatResponse sendMessage(Long userId, ChatRequest request);
}