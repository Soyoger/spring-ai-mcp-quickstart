# MCP Client Boot

这是一个 Spring Boot 客户端应用程序，用于演示如何使用 Spring AI MCP (Model Calling Protocol) 框架调用远程工具。

## 功能特性

- 连接到 MCP 服务器
- 调用远程 WeatherTool 获取天气信息
- 列出可用的工具

## 如何运行

1. 确保 MCP 服务器 (mcp-server-boot) 在端口 8080 上运行
2. 运行客户端应用程序
3. 使用以下端点测试功能:
   - `http://localhost:8081/mcp/weather?city=Beijing` - 获取指定城市的天气
   - `http://localhost:8081/mcp/tools` - 列出可用工具

## 配置

在 `application.properties` 文件中配置:

- `spring.ai.mcp.client.streamable-http.connections.weather-server.url` - MCP 服务器地址
- `server.port` - 客户端端口 (默认 8081)

## 主要组件

- `McpClientBootApplication.java` - 主应用程序入口
- `controller/ToolController.java` - 工具调用控制器，提供 REST API 端点
- `service/WeatherService.java` - 天气服务，封装工具调用逻辑