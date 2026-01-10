package mcp.backend.todo.spring_ai.client;

public record UpdateTodoRequest(
        String title,
        Integer order,
        Boolean completed) {
}
