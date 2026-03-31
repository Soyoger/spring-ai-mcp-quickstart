package com.llm.study.mcp.services.tools;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

/**
 * @author yongjie.su
 * @date 2026/3/29 18:34
 * @description
 * @modified 2026/3/29 18:34
 */
@Service
public class WeatherTool {
    @McpTool(name = "getTemperature", description = "Get current temperature for a location")
    public String getTemperature(@McpToolParam(description = "City name", required = true) String city) {
        return String.format("Current temperature in %s: 22°C", city);
    }
}
