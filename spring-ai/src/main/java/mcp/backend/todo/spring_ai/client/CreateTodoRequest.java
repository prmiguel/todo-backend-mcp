package mcp.backend.todo.spring_ai.client;

public record CreateTodoRequest(
        String title,
        Integer order,
        Boolean completed) {
}
