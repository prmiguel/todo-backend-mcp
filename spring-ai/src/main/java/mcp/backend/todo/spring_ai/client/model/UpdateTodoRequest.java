package mcp.backend.todo.spring_ai.client.model;

public record UpdateTodoRequest(
        String title,
        Integer order,
        Boolean completed) {
}
