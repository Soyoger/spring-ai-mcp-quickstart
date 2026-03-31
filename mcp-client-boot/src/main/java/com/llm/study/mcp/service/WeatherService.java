package com.llm.study.mcp.service;

/**
 * @author yongjie.su
 * @date 2026/3/30 13:16
 * @description
 * @modified 2026/3/30 13:16
 */

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class WeatherService {
    private final ChatClient chatClient;
    private final ToolCallbackProvider toolCallbackProvider;

    public WeatherService(ChatClient.Builder chatClientBuilder, ToolCallbackProvider toolCallbackProvider) {
        this.chatClient = chatClientBuilder.defaultToolCallbacks(toolCallbackProvider.getToolCallbacks()).build();
        this.toolCallbackProvider = toolCallbackProvider;
    }

    public Mono<String> getTemperature(String city) {
        return Mono.fromCallable(() -> {
            return this.chatClient.prompt("你是AI助手，把结果润色跟人性化，中文30字以内回复。").user(String.format("Get the current temperature for %s", city)).call().content();
        });
    }

    public ToolCallbackProvider getToolCallbackProvider() {
        return this.toolCallbackProvider;
    }
}
