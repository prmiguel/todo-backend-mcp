package mcp.backend.todo.spring_ai.client;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Todo(
    String id,
    String title,
    Integer order,
    Boolean completed
) {}
