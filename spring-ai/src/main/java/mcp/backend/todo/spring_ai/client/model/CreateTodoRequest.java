package mcp.backend.todo.spring_ai.client.model;

public record CreateTodoRequest(
        String title,
        Integer order,
        Boolean completed) {
}
