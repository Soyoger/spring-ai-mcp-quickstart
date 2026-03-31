package com.llm.study.mcp.controller;

import com.llm.study.mcp.service.WeatherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/mcp")
public class ToolController {

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/weather")
    public String getWeather(@RequestParam String city) {
        log.info("Requesting weather for city: {}", city);
        return weatherService.getTemperature(city).block();
    }

    @GetMapping("/tools")
    public List<ToolCallback> getTools() {
        log.info("Requesting tool list");
        ToolCallbackProvider toolCallbackProvider = weatherService.getToolCallbackProvider();
        List<ToolCallback> toolCallbacks = List.of(toolCallbackProvider.getToolCallbacks());
        return toolCallbacks;
    }
}