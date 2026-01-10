package mcp.backend.todo.spring_ai;

import mcp.backend.todo.spring_ai.client.model.CreateTodoRequest;
import mcp.backend.todo.spring_ai.client.model.Todo;
import mcp.backend.todo.spring_ai.client.model.UpdateTodoRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class TodoBackendTools {

    private static final Logger log = LoggerFactory.getLogger(TodoBackendTools.class);

    private final RestClient restClient;

    public TodoBackendTools() {
        this.restClient = RestClient.builder()
                .baseUrl("https://csharp-todo-backend.azurewebsites.net")
                .build();
    }

    @McpTool(name = "listTodos", description = "List all todo items")
    public List<Todo> listTodos() {
        return restClient.get()
                .uri("/api/v1/todo")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }

    @McpTool(name = "createTodo", description = "Create a new todo item")
    public Todo createTodo(@McpToolParam String title,
                           @McpToolParam(required = false) Integer order,
                           @McpToolParam(required = false) Boolean completed) {
        if (order == null) order = 0;
        if (completed == null) completed = false;
        return restClient.post()
                .uri("/api/v1/todo")
                .body(new CreateTodoRequest(title, order, completed))
                .retrieve()
                .body(Todo.class);
    }

    @McpTool(name = "updateTodo", description = "Update an existing todo item")
    public Todo updateTodo(@McpToolParam String id,
                           @McpToolParam(required = false) String title,
                           @McpToolParam(required = false) Integer order,
                           @McpToolParam(required = false) Boolean completed) {
        return restClient.patch()
                .uri("/api/v1/todo/{id}", id)
                .body(new UpdateTodoRequest(title, order, completed))
                .retrieve()
                .body(Todo.class);
    }

    @McpTool(name = "deleteTodo", description = "Delete a todo item by ID")
    public void deleteTodo(@McpToolParam String id) {
        restClient.delete()
                .uri("/api/v1/todo/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
