# MCP Server Boot

这是一个基于Spring Boot的MCP（Model Connector Protocol）服务器示例项目，用于提供AI工具接口。

## 功能介绍

本项目演示了如何使用Spring AI MCP框架创建一个工具服务器，提供给AI客户端调用的工具服务。目前包含一个天气查询工具示例：

- **天气查询工具**: 提供获取指定城市当前温度的功能

## 技术特点

- 基于Spring Boot 3.3.5
- 使用Spring AI MCP框架
- Java 17开发
- 提供RESTful API接口供客户端调用

## 核心组件

- `WeatherTool`: 天气查询工具实现，使用`@McpTool`注解标记为可被AI调用的工具
- Spring Boot应用主类: 启动MCP服务器

## 工作原理

MCP服务器通过定义特定注解的工具方法，让AI客户端能够发现和调用这些工具。当AI需要查询某个城市温度时，会通过MCP协议调用服务器上对应的工具方法。

## 项目结构

```
src/main/java/com/llm/study/mcp/
├── McpServerBootApplication.java  // Spring Boot主启动类
└── services/tools/
    └── WeatherTool.java           // 工具实现类
```

## 如何使用

1. 启动服务器应用
2. 客户端可通过MCP协议发现和调用服务器上定义的工具
3. 当前提供`getTemperature`工具用于获取城市温度

## 扩展说明

可以根据需要添加更多工具类和服务，只需使用相应的MCP注解标记即可自动注册为AI可调用工具。