package mcp.backend.todo.spring_ai.client.model;

public record Todo(
    String id,
    String title,
    Integer order,
    Boolean completed
) {}
